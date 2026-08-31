package org.unizd.rma.blajic.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = NbaBlue,
    onPrimary = Color.White,
    secondary = NbaRed
)

private val DarkColors = darkColorScheme(
    primary = NbaBlue,
    onPrimary = Color.White,
    secondary = NbaRed
)

@Composable
fun NbaPlayersTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = Typography,
        content = content
    )
}
