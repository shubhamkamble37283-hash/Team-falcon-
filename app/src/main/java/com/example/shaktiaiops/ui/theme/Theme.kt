package com.example.shaktiaiops.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = Blue,
    onPrimary = Paper,
    secondary = Orange,
    onSecondary = Paper,
    background = Cream,
    surface = Paper,
    onSurface = Ink,
    onBackground = Ink
)

@Composable
fun ShaktiAIOpsTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}
