package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val PediaLightColorScheme = lightColorScheme(
    primary = EmeraldPrimary,
    onPrimary = PureWhite,
    primaryContainer = SoftMintContainer,
    onPrimaryContainer = DeepForestGreen,
    secondary = OliveTealSecondary,
    onSecondary = PureWhite,
    secondaryContainer = SageSurfaceHigh,
    onSecondaryContainer = DeepForestGreen,
    tertiary = MintTertiary,
    onTertiary = PureWhite,
    tertiaryContainer = Color(0xFFCCFBF1),
    onTertiaryContainer = Color(0xFF134E4A),
    background = PureWhite,
    onBackground = InkDarkGreen,
    surface = PureWhite,
    onSurface = InkDarkGreen,
    surfaceVariant = SoftMintContainer,
    onSurfaceVariant = MutedForestText,
    surfaceContainerLowest = PureWhite,
    surfaceContainerLow = SoftWhiteGreenTint,
    surfaceContainer = SoftMintContainer,
    surfaceContainerHigh = SageSurfaceHigh,
    outline = JadeBorder,
    outlineVariant = Color(0xFFD7EBE1),
    error = SeverityCriticalBorder,
    onError = PureWhite,
    errorContainer = SeverityCriticalBg,
    onErrorContainer = SeverityCriticalText
)

private val PediaDarkColorScheme = darkColorScheme(
    primary = DarkMintPrimary,
    onPrimary = DeepForestGreen,
    primaryContainer = Color(0xFF0F4433),
    onPrimaryContainer = DarkMintSecondary,
    secondary = DarkMintSecondary,
    onSecondary = DeepForestGreen,
    secondaryContainer = Color(0xFF154938),
    onSecondaryContainer = DarkMintText,
    tertiary = SoftSageGreen,
    onTertiary = DeepForestGreen,
    background = DarkForestBackground,
    onBackground = DarkMintText,
    surface = DarkForestSurface,
    onSurface = DarkMintText,
    surfaceVariant = DarkForestSurfaceHigh,
    onSurfaceVariant = DarkMutedText,
    surfaceContainerLowest = DarkForestBackground,
    surfaceContainerLow = DarkForestSurface,
    surfaceContainer = DarkForestSurfaceHigh,
    surfaceContainerHigh = Color(0xFF204738),
    outline = Color(0xFF2A5E4B),
    outlineVariant = Color(0xFF1F4A3A),
    error = Color(0xFFF87171),
    onError = Color(0xFF450A0A),
    errorContainer = Color(0xFF7F1D1D),
    onErrorContainer = Color(0xFFFEE2E2)
)

val PediaShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun PediaNormTheme(
    darkTheme: Boolean = false,
    isArabic: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) PediaDarkColorScheme else PediaLightColorScheme
    MaterialTheme(
        colorScheme = colorScheme,
        typography = buildPediaTypography(isArabic = isArabic),
        shapes = PediaShapes,
        content = content
    )
}
