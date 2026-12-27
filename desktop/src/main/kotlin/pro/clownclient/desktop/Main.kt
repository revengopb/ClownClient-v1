package pro.clownclient.desktop

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "ClownClient"
    ) {
        MaterialTheme(colorScheme = darkColorScheme()) {
            Surface(modifier = Modifier.fillMaxSize()) {
                DesktopHome()
            }
        }
    }
}

@Composable
private fun DesktopHome() {
    Column(
        modifier = Modifier.fillMaxSize().padding(28.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Text("ClownClient", style = MaterialTheme.typography.headlineLarge)
        Text("Windows Edition • Development Preview", style = MaterialTheme.typography.titleMedium)
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text("Windows desktop foundation", style = MaterialTheme.typography.titleLarge)
                Text(
                    "The Windows app shell is connected to the shared launcher core. " +
                        "Feature integration is still in development; this preview does not yet launch Minecraft."
                )
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Button(onClick = {}) { Text("Instances — coming soon") }
                    Button(onClick = {}) { Text("Settings — coming soon") }
                }
            }
        }
        Text("Planned integration: accounts, versions, Vanilla/Fabric/Forge/NeoForge, mods, resource packs, skins and desktop input.")
    }
}
