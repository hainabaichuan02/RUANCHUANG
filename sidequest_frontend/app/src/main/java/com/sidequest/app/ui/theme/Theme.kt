package com.sidequest.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val SideQuestColors = lightColorScheme(
    primary = Forest,
    onPrimary = Color.White,
    secondary = WarmOrange,
    onSecondary = Ink,
    background = AppBackground,
    onBackground = Ink,
    surface = SurfaceWhite,
    onSurface = Ink,
    surfaceVariant = Mint,
    onSurfaceVariant = MutedInk,
    outline = BorderSoft,
)

@Composable
fun SideQuestTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = SideQuestColors,
        content = content,
    )
}
