package pro.cslauncher.core

import pro.cslauncher.core.settings.*
import pro.cslauncher.core.util.CsJson
import kotlin.test.*

class VoiceGuideSettingTest {
    @Test fun voiceGuideDefaultsToOffForClownClient() {
        // Build 71 wrote every default ("voiceGuide": "EVERY_TAP") into settings.json; that old key is ignored now.
        val old = CsJson.decodeFromString(LauncherSettings.serializer(), """{"voiceGuide":"EVERY_TAP"}""")
        assertEquals(VoiceGuideMode.OFF, old.voiceGuide)
        val chosen = LauncherSettings()
        val text = CsJson.encodeToString(LauncherSettings.serializer(), chosen)
        assertTrue("\"voiceGuideMode\"" in text)
        assertEquals(VoiceGuideMode.OFF, CsJson.decodeFromString(LauncherSettings.serializer(), text).voiceGuide)
    }
}
