package com.example.finalproyect.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorPalette = darkColorScheme(
    primary = SoftGreen,
    onPrimary = DarkBackground,
    secondary = EarthyBrown,
    onSecondary = OnDarkText,
    background = DarkBackground,
    onBackground = OnDarkText,
    surface = DarkSurface,
    onSurface = OnDarkText,
    surfaceVariant = DarkSurface,
    onSurfaceVariant = OnDarkText,
    primaryContainer = DarkGreen,
    onPrimaryContainer = WhiteCream,
    error = Color(0xFFFAB4B4),
    onError = Color(0xFF5E1313)
)

private val LightColorPalette = lightColorScheme(
    primary = DarkGreen,
    onPrimary = WhiteCream,
    secondary = SoftGreen,
    onSecondary = DarkBackground,
    background = Beige,
    onBackground = EarthyBrown,
    surface = WhiteCream,
    onSurface = EarthyBrown,
    surfaceVariant = Beige,
    onSurfaceVariant = EarthyBrown,
    primaryContainer = SoftGreen,
    onPrimaryContainer = DarkGreen,
    error = Color(0xFFB00020),
    onError = Color.White
)

@Composable
fun FinalProyectTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    val colors = if (darkTheme) {
        DarkColorPalette
    } else {
        LightColorPalette
    }

    MaterialTheme(
        colorScheme = colors,
        typography = Typography,
        shapes = Shapes,
        content = content
    )
}