package com.scalemate.cpilab.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val DarkColors = darkColorScheme(
    primary = PurplePrimary,
    onPrimary = TextPrimary,

    secondary = PurpleSecondary,
    onSecondary = TextPrimary,

    tertiary = PurpleAccent,

    background = DarkBackground,
    onBackground = TextPrimary,

    surface = DarkSurface,
    onSurface = TextPrimary,

    surfaceVariant = CardSurface,
    onSurfaceVariant = TextSecondary,

    error = Negative,
    onError = TextPrimary
)

@Composable
fun CpiLabTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DarkColors,
        typography = CpiLabTypography,
        content = content
    )
}