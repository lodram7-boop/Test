package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val ForestJournalColorScheme = darkColorScheme(
    primary = AmberBright,
    onPrimary = Color(0xFF1C1405),
    primaryContainer = Color(0xFF33290F),
    onPrimaryContainer = AmberLight,
    secondary = ForestEmerald,
    onSecondary = Color(0xFF071A0E),
    secondaryContainer = Color(0xFF183824),
    onSecondaryContainer = ForestEmeraldSoft,
    tertiary = Color(0xFF38BDF8),
    onTertiary = Color(0xFF071B26),
    background = ForestBg,
    onBackground = InkMain,
    surface = ForestSurface,
    onSurface = InkMain,
    surfaceVariant = ForestSurfaceElevated,
    onSurfaceVariant = InkMuted,
    outline = AmberWarmBorder,
    outlineVariant = Color(0x28FFFFFF),
    error = Color(0xFFF87171),
    onError = Color(0xFF2B0606),
    errorContainer = ErrorRedBg,
    onErrorContainer = ErrorRedText
)

private val JournalShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun RokNaZnackachTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = ForestJournalColorScheme,
        typography = AppTypography,
        shapes = JournalShapes,
        content = content
    )
}
