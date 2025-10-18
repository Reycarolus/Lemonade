package com.example.lemonade.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Color scheme for the light theme.
private val LightColorScheme = lightColorScheme(
    primary = Gold,
    primaryContainer = Yellow,
    onPrimaryContainer = Color.Black,
    secondary = PurpleGrey40,
    tertiary = Pink40
)

@Composable
fun LemonadeTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}
