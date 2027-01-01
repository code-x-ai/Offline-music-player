package com.example.offlinemusic.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val DarkColors = darkColorScheme(
    primary = PrimaryViolet,
    secondary = SecondaryGreen,
    tertiary = TertiaryAmber,
    background = DeepMidnight,
    surface = DeepSurface,
    onBackground = OnBackground,
    onSurface = OnBackground,
    onPrimary = Color.White,
    onSecondary = Color.Black
)

@Composable
fun OfflineMusicTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColors,
        content = content
    )
}

/** Liquid-glass card surface: translucent white + soft border. */
fun Modifier.glassSurface(): Modifier {
    val shape = RoundedCornerShape(20.dp)
    return this
        .clip(shape)
        .background(Color.White.copy(alpha = 0.08f))
        .border(1.dp, Color.White.copy(alpha = 0.18f), shape)
}
