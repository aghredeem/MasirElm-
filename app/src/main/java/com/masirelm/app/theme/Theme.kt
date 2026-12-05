package com.masirelm.app.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

val MasirElmColors = lightColorScheme(
    primary          = Teal500,
    onPrimary        = White,
    secondary        = Teal700,
    onSecondary      = White,
    background       = White,
    onBackground     = NavyDark,
    surface          = White,
    onSurface        = NavyDark,
    onSurfaceVariant = SlateGray
)

@Composable
fun MasirElmTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = MasirElmColors,
        content     = content
    )
}
