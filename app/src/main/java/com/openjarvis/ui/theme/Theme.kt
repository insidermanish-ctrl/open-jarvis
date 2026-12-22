package com.openjarvis.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

object VoidColor {
    val Void950 = Color(0xFF07070B)
    val Void900 = Color(0xFF0E0F16)
    val Void800 = Color(0xFF161822)
    val Void700 = Color(0xFF212433)
    val Void600 = Color(0xFF2E3247)

    val Violet = Color(0xFF8B5CF6)
    val VioletDim = Color(0xFF6D28D9)
    val Cyan = Color(0xFF22D3EE)
    val Green = Color(0xFF22C55E)
    val Amber = Color(0xFFF59E0B)
    val Red = Color(0xFFEF4444)

    val TextPrimary = Color(0xFFF4F4F8)
    val TextSecondary = Color(0xFFA1A1B5)
    val TextDisabled = Color(0xFF64647A)

    val BorderSubtle = Color(0x1FFFFFFF)
    val BorderGlow = Color(0x558B5CF6)
}

private val VoidDarkColorScheme = darkColorScheme(
    primary = VoidColor.Violet,
    onPrimary = VoidColor.TextPrimary,
    secondary = VoidColor.Cyan,
    onSecondary = VoidColor.Void950,
    background = VoidColor.Void950,
    onBackground = VoidColor.TextPrimary,
    surface = VoidColor.Void900,
    onSurface = VoidColor.TextPrimary,
    surfaceVariant = VoidColor.Void800,
    onSurfaceVariant = VoidColor.TextSecondary,
    error = VoidColor.Red,
    onError = VoidColor.TextPrimary,
    outline = VoidColor.BorderSubtle
)

@Composable
fun OpenJarvisTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = VoidDarkColorScheme,
        content = content
    )
}
