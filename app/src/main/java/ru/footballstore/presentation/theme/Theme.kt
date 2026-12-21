package ru.footballstore.presentation.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Colors = lightColorScheme(
    primary = Color(0xFF176B45),
    secondary = Color(0xFFDAA520),
    background = Color(0xFFF7F8F5),
    surface = Color.White
)

@Composable
fun FootballStoreTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = Colors, content = content)
}
