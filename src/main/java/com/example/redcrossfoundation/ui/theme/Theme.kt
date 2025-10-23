package com.example.redcrossfoundation.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Official Red Cross Brand Color Palette
val RedCrossRed = Color(0xFFE30613) // Official Red Cross Red
val RedCrossDark = Color(0xFFB30510) // Dark Red Cross Red
val RedCrossLight = Color(0xFFFF4757) // Light Red for accents
val RedCrossAccent = Color(0xFFE30613) // Accent matches primary for consistency
val WhitePrimary = Color(0xFFFFFFFF) // Pure White - Hope & Care
val WhiteSecondary = Color(0xFFFAFAFA) // Off White - Clean & Professional
val GrayLight = Color(0xFFF5F5F5) // Light Gray - Subtle backgrounds
val GrayMedium = Color(0xFFE0E0E0) // Medium Gray - Borders
val GrayDark = Color(0xFF757575) // Dark Gray - Secondary text
val TextPrimary = Color(0xFF1A1A1A) // Almost Black - Primary text
val TextSecondary = Color(0xFF666666) // Gray Text - Supporting info
val SuccessGreen = Color(0xFF27AE60) // Progress indicators
val WarningOrange = Color(0xFFF39C12) // Urgent alerts

private val LightColorScheme = lightColorScheme(
    primary = RedCrossRed,
    secondary = RedCrossAccent,
    tertiary = RedCrossLight,
    background = WhitePrimary,
    surface = WhitePrimary,
    onPrimary = WhitePrimary,
    onSecondary = WhitePrimary,
    onTertiary = WhitePrimary,
    onBackground = TextPrimary,
    onSurface = TextPrimary,
    error = RedCrossDark,
    onError = WhitePrimary,
    outline = GrayMedium,
    surfaceVariant = GrayLight
)

@Composable
fun RedCrossFoundationTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}

