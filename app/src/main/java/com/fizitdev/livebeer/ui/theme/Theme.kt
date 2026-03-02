package com.fizitdev.livebeer.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LiveBeerLightColorScheme = lightColorScheme(
    primary = AppPrimary,
    onPrimary = AppOnPrimary,
    inversePrimary = AppAccentBlue,
    inverseSurface = AppLabelGray,
    background = AppBackground,
    onBackground = AppOnBackground,
    surface = AppSurface,
    onSurface = AppOnSurface,
    surfaceVariant = AppSurfaceVariant,
    onSurfaceVariant = AppOnSurfaceVariant,
    outline = AppOutline,
    secondary = AppPrimary,
    onSecondary = AppOnPrimary,
    tertiary = AppPrimary,
    onTertiary = AppOnPrimary
)

@Composable
fun LiveBeerTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LiveBeerLightColorScheme,
        typography = Typography,
        content = content
    )
}