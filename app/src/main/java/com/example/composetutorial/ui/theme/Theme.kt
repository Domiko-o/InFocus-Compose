package com.example.composetutorial.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

/** Тёмная тема — основная тема сайта InFocus. */
private val DarkColorScheme = darkColorScheme(
    primary = Yellow,
    secondary = Yellow,
    tertiary = NavyLight,
    background = Navy,
    surface = NavySurface,
    onPrimary = Navy,
    onSecondary = Navy,
    onBackground = White,
    onSurface = White,
)

/** Светлая тема — альтернативный вариант оформления. */
private val LightColorScheme = lightColorScheme(
    primary = YellowDark,
    secondary = YellowDark,
    tertiary = NavyLight,
    background = White,
    surface = Color(0xFFF5F5FA),
    onPrimary = Navy,
    onSecondary = Navy,
    onBackground = Navy,
    onSurface = Navy,
)

@Composable
fun ComposeTutorialTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
