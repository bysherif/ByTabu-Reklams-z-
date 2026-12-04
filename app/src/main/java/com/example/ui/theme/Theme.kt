package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val ByTabuDarkColorScheme = darkColorScheme(
    primary = NeonCyan,
    onPrimary = DarkInkText,
    primaryContainer = NeonCyanContainer,
    onPrimaryContainer = NeonCyan,
    secondary = NeonMagenta,
    onSecondary = PureIceText,
    secondaryContainer = NeonMagentaContainer,
    onSecondaryContainer = NeonMagenta,
    tertiary = NeonAmber,
    onTertiary = DarkInkText,
    tertiaryContainer = NeonAmberContainer,
    onTertiaryContainer = NeonAmber,
    background = ObsidianBg,
    onBackground = PureIceText,
    surface = MidnightSurface,
    onSurface = PureIceText,
    surfaceVariant = ElevatedCardSurface,
    onSurfaceVariant = SecondaryIceText,
    surfaceContainerLowest = ObsidianBg,
    surfaceContainerLow = MidnightSurface,
    surfaceContainer = ElevatedCardSurface,
    surfaceContainerHigh = HighCardSurface,
    surfaceContainerHighest = HighCardSurface,
    outline = NeonOutline,
    outlineVariant = SubtleOutline,
    error = NeonCrimson,
    onError = PureIceText,
    errorContainer = NeonCrimsonContainer,
    onErrorContainer = NeonCrimson
)

val ByTabuShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun ByTabuTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = ByTabuDarkColorScheme,
        typography = ByTabuTypography,
        shapes = ByTabuShapes,
        content = content
    )
}
