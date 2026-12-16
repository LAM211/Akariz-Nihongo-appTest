package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val DarkColorScheme = darkColorScheme(
    primary = NightPrimary,
    onPrimary = NightOnPrimary,
    primaryContainer = NightPrimaryContainer,
    onPrimaryContainer = Color(0xFFD6E4F7),
    secondary = NightSecondary,
    onSecondary = Color(0xFF420E0B),
    secondaryContainer = NightSecondaryContainer,
    onSecondaryContainer = Color(0xFFFCE2E0),
    tertiary = NightTertiary,
    onTertiary = Color(0xFF0A3317),
    tertiaryContainer = NightTertiaryContainer,
    onTertiaryContainer = Color(0xFFD7EFE0),
    background = NightBackground,
    onBackground = NightTextPrimary,
    surface = NightSurface,
    onSurface = NightTextPrimary,
    surfaceVariant = NightSurfaceVariant,
    onSurfaceVariant = NightTextSecondary,
    outline = NightOutline,
    outlineVariant = Color(0xFF283241)
)

private val LightColorScheme = lightColorScheme(
    primary = IndigoInk,
    onPrimary = Color.White,
    primaryContainer = IndigoInkContainer,
    onPrimaryContainer = OnIndigoInkContainer,
    secondary = VermilionSeal,
    onSecondary = Color.White,
    secondaryContainer = VermilionContainer,
    onSecondaryContainer = OnVermilionContainer,
    tertiary = MatchaSuccess,
    onTertiary = Color.White,
    tertiaryContainer = MatchaContainer,
    onTertiaryContainer = OnMatchaContainer,
    background = WashiBackground,
    onBackground = InkPrimary,
    surface = WashiSurface,
    onSurface = InkPrimary,
    surfaceVariant = WashiSurfaceVariant,
    onSurfaceVariant = InkSecondary,
    outline = WashiOutline,
    outlineVariant = Color(0xFFE7DFD3)
)

val MinnaShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun MinnaStudyTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = MinnaShapes,
        content = content
    )
}
