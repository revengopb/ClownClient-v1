package pro.cslauncher.app.update

import pro.cslauncher.app.BuildConfig
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.Settings
import android.widget.Toast
import androidx.core.content.FileProvider
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject
import java.io.File
import java.util.concurrent.TimeUnit

/**
 * Checks the public GitHub release manifest, downloads a newer APK in the background,
 * then hands it to Android's package installer. Android still requires user confirmation.
 */
object ClownClientUpdater {
    private const val API = "https://api.github.com/repos/revengopb/ClownClient-v1/releases/latest"
    private const val PREFS = "clownclient_updater"
    private const val CHECK_INTERVAL_MS = 6L * 60L * 60L * 1000L
    private val http by lazy {
        OkHttpClient.Builder()
            .connectTimeout(15, TimeUnit.SECONDS)
            .readTimeout(90, TimeUnit.SECONDS)
            .callTimeout(2, TimeUnit.MINUTES)
            .build()
    }

    suspend fun checkAndInstall(context: Context) {
        val app = context.applicationContext
        val prefs = app.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val pending = File(prefs.getString("pending_apk", "").orEmpty())
        val pendingVersion = prefs.getInt("pending_version", 0)

        // Android keeps app data across an in-place update. Once the new version is running,
        // discard the downloaded APK so it can never trigger the installer again.
        if (pendingVersion > 0 && pendingVersion <= BuildConfig.VERSION_CODE) {
            pending.delete()
            prefs.edit()
                .remove("pending_apk")
                .remove("pending_version")
                .putBoolean("awaiting_install_permission", false)
                .remove("last_install_prompt")
                .apply()
        }

        if (pending.isFile && pending.length() > 1_000_000L && pendingVersion > BuildConfig.VERSION_CODE) {
            val awaiting = prefs.getBoolean("awaiting_install_permission", false)
            if (android.os.Build.VERSION.SDK_INT >= 26 && !app.packageManager.canRequestPackageInstalls()) {
                if (!awaiting) {
                    prefs.edit().putBoolean("awaiting_install_permission", true).apply()
                    installOrRequestPermission(context, pending)
                }
                return
            }
            // If the user has just granted "install unknown apps", continue immediately.
            // The 12-hour prompt throttle applies only to repeated launches, not permission return.
            prefs.edit().putBoolean("awaiting_install_permission", false).apply()
            if (!awaiting && System.currentTimeMillis() - prefs.getLong("last_install_prompt", 0L) < 12L * 60L * 60L * 1000L) return
            prefs.edit().putLong("last_install_prompt", System.currentTimeMillis()).apply()
            installOrRequestPermission(context, pending)
            return
        }

        val now = System.currentTimeMillis()
        if (now - prefs.getLong("last_check", 0L) < CHECK_INTERVAL_MS) return
        prefs.edit().putLong("last_check", now).apply()

        val downloaded = withContext(Dispatchers.IO) {
            runCatching {
                val releaseText = http.newCall(
                    Request.Builder().url(API).header("Accept", "application/vnd.github+json").build()
                ).execute().use { response ->
                    if (!response.isSuccessful) return@runCatching null
                    response.body?.string() ?: return@runCatching null
                } ?: return@runCatching null
                val assets = JSONObject(releaseText).optJSONArray("assets") ?: return@runCatching null
                var manifestUrl: String? = null
                for (i in 0 until assets.length()) {
                    val asset = assets.optJSONObject(i) ?: continue
                    if (asset.optString("name") == "clownclient-update.json") {
                        manifestUrl = asset.optString("browser_download_url")
                    }
                }
                val url = manifestUrl ?: return@runCatching null
                val manifestText = http.newCall(Request.Builder().url(url).build()).execute().use { response ->
                    if (!response.isSuccessful) return@runCatching null
                    response.body?.string() ?: return@runCatching null
                } ?: return@runCatching null
                val manifest = JSONObject(manifestText)
                val remoteCode = manifest.optInt("versionCode", 0)
                if (remoteCode <= BuildConfig.VERSION_CODE) return@runCatching null
                val apkUrl = manifest.optString("apkUrl").takeIf { it.startsWith("https://") }
                    ?: return@runCatching null
                val response = http.newCall(Request.Builder().url(apkUrl).build()).execute()
                response.use {
                    if (!it.isSuccessful) return@runCatching null
                    val body = it.body ?: return@runCatching null
                    val dir = File(app.cacheDir, "updates").apply { mkdirs() }
                    val apk = File(dir, "ClownClient-update.apk")
                    body.byteStream().use { input -> apk.outputStream().use { output -> input.copyTo(output) } }
                    if (apk.length() < 1_000_000L) { apk.delete(); return@runCatching null }
                    prefs.edit().putString("pending_apk", apk.absolutePath).putInt("pending_version", remoteCode).apply()
                    apk
                }
            }.getOrNull()
        }

        if (downloaded != null) {
            withContext(Dispatchers.Main) {
                Toast.makeText(context, "ClownClient update downloaded. Preparing installation…", Toast.LENGTH_LONG).show()
                val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                if (android.os.Build.VERSION.SDK_INT >= 26 && !context.packageManager.canRequestPackageInstalls()) {
                    prefs.edit().putBoolean("awaiting_install_permission", true).apply()
                } else {
                    prefs.edit().putLong("last_install_prompt", System.currentTimeMillis()).apply()
                }
                installOrRequestPermission(context, downloaded)
            }
        }
    }

    private fun installOrRequestPermission(context: Context, apk: File) {
        if (android.os.Build.VERSION.SDK_INT >= 26 && !context.packageManager.canRequestPackageInstalls()) {
            val permissionIntent = Intent(
                Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,
                Uri.parse("package:${context.packageName}")
            ).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            runCatching { context.startActivity(permissionIntent) }
            return
        }
        runCatching {
            val uri = FileProvider.getUriForFile(context, "${context.packageName}.files", apk)
            val intent = Intent(Intent.ACTION_VIEW).apply {
                setDataAndType(uri, "application/vnd.android.package-archive")
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
        }.onFailure {
            Toast.makeText(context, "Update downloaded, but Android could not open the installer.", Toast.LENGTH_LONG).show()
        }
    }
}
