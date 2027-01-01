package com.rain.browser.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val RainColorScheme = darkColorScheme(
    primary = Color(0xFFFF4FA3),
    onPrimary = Color(0xFF1A0610),
    secondary = Color(0xFF43E5FF),
    onSecondary = Color(0xFF001419),
    background = Color(0xFF090B14),
    onBackground = Color(0xFFF4F6FF),
    surface = Color(0xFF131827),
    onSurface = Color(0xFFF4F6FF)
)

@Composable
fun RainTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = RainColorScheme,
        content = content
    )
}
