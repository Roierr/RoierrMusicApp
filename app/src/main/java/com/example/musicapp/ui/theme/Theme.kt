package com.example.musicapp.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.ui.graphics.Color

private val Purple8 = Color(0xFFD0BCFF)
private val PurpleGrey8 = Color(0xFFCCC2DC)
private val Pink8 = Color(0xFFEFB8C8)

private val Purple4 = Color(0xFF6650a4)
private val PurpleGrey4 = Color(0xFF625b71)
private val Pink4 = Color(0xFF7D5260)

private val DarkColorScheme = darkColorScheme(
    primary = Purple8,
    secondary = PurpleGrey8,
    tertiary = Pink8
)

private val LightColorScheme = lightColorScheme(
    primary = Purple4,
    secondary = PurpleGrey4,
    tertiary = Pink4,
    background = Color(0xFFF5F5F5),
    surface = Color.White,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
)

@Composable
fun MusicAppTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography(),
        content = content
    )
}