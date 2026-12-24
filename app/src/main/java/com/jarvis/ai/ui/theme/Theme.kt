package com.jarvis.ai.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val JarvisDarkColors = darkColorScheme(
    primary = Accent,
    onPrimary = Color(0xFF111526),
    secondary = Color(0xFF6ED9C0),
    background = Background,
    onBackground = TextPrimary,
    surface = Card,
    onSurface = TextPrimary,
)

@Composable
fun JarvisTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = JarvisDarkColors,
        content = content,
    )
}
