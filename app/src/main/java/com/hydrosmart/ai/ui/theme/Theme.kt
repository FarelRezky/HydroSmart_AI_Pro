package com.hydrosmart.ai.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = SoftPurple,
    secondary = SoftBlue,
    background = PureWhite,
    surface = SoftSurface,
    onPrimary = PureWhite,
    onSecondary = PureWhite,
    onBackground = DarkText,
    onSurface = DarkText,
    error = DangerRed
)

@Composable
fun HydroSmartAITheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        content = content
    )
}