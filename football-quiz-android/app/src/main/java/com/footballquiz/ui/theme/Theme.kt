package com.footballquiz.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val ObsidianBlack = Color(0xFF050807)
val DeepPitch = Color(0xFF081C14)
val CardSurface = Color(0xFF0B1410)
val NeonGreen = Color(0xFF22F575)
val TextPrimary = Color(0xFFF1F5F2)
val TextMuted = Color(0xFF93A89D)

private val FootballDarkScheme = darkColorScheme(
    primary = NeonGreen,
    onPrimary = Color(0xFF04140B),
    secondary = Color(0xFF10B981),
    background = ObsidianBlack,
    surface = CardSurface,
    onBackground = TextPrimary,
    onSurface = TextPrimary,
    surfaceVariant = DeepPitch,
    onSurfaceVariant = TextMuted
)

@Composable
fun FootballQuizTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = FootballDarkScheme,
        content = content
    )
}
