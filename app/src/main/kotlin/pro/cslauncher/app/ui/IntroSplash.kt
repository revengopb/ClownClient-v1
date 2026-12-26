package pro.cslauncher.app.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import pro.cslauncher.app.R
import pro.cslauncher.app.ui.theme.pressable

@Composable
fun IntroSplash(reduceMotion: Boolean, onReveal: (Float) -> Unit, onFinished: () -> Unit) {
    var ended by remember { mutableStateOf(false) }
    val reveal by rememberUpdatedState(onReveal)
    val finish by rememberUpdatedState(onFinished)
    fun complete() { ended = true }
    LaunchedEffect(ended) { if (ended) { reveal(1f); finish() } }
    LaunchedEffect(Unit) { delay(if (reduceMotion) 150L else 4000L); complete() }

    Box(Modifier.fillMaxSize().background(Color.Black)) {
        Image(
            painter = painterResource(R.drawable.clown_splash),
            contentDescription = "Clown Client Intro",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Text(
            "Skip intro",
            color = Color.White,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(20.dp)
                .pressable { complete() }
                .padding(12.dp)
        )
    }
}
