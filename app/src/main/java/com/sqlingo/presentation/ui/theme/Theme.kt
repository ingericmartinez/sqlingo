package com.sqlingo.presentation.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = BluePrimaryLight,
    onPrimary = Color.White,
    primaryContainer = BlueContainerDark,
    secondary = AmberWarning,
    secondaryContainer = AmberContainerDark,
    tertiary = GreenSuccess,
    tertiaryContainer = GreenContainerDark,
    background = Dark0,
    surface = Dark1,
    surfaceVariant = Dark2,
    outline = DarkBorder,
    error = RedDanger,
    errorContainer = Color(0xFF7F1D1D)
)

private val LightColorScheme = lightColorScheme(
    primary = BluePrimary,
    onPrimary = Color.White,
    primaryContainer = BlueContainer,
    secondary = AmberWarning,
    secondaryContainer = AmberContainer,
    tertiary = GreenSuccess,
    tertiaryContainer = GreenContainer,
    background = Light1,
    surface = Light0,
    surfaceVariant = Light2,
    outline = LightBorder,
    error = RedDanger,
    errorContainer = RedContainer
)

@Composable
fun SqlingoTheme(
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    content: @Composable () -> Unit
) {
    val isDark = when (themeMode) {
        ThemeMode.DARK -> true
        ThemeMode.LIGHT -> false
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
    }

    MaterialTheme(
        colorScheme = if (isDark) DarkColorScheme else LightColorScheme,
        typography = Typography,
        content = content
    )
}
