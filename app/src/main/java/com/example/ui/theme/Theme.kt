package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val AcademyLightColorScheme = lightColorScheme(
    primary = ObsidianBlack,
    onPrimary = Color.White,
    primaryContainer = ParchmentSurface,
    onPrimaryContainer = ObsidianBlack,
    secondary = AcademicCrimson,
    onSecondary = Color.White,
    secondaryContainer = CrimsonSoft,
    onSecondaryContainer = CrimsonOnSoft,
    tertiary = WarmGoldAccent,
    onTertiary = ObsidianBlack,
    tertiaryContainer = GoldContainer,
    onTertiaryContainer = OnGoldContainer,
    background = IvoryCanvas,
    onBackground = ObsidianBlack,
    surface = PaperSurface,
    onSurface = ObsidianBlack,
    surfaceVariant = ParchmentSurface,
    onSurfaceVariant = SlateMuted,
    outline = WarmBorder,
    outlineVariant = Color(0xFFD5CEC0),
    error = AcademicCrimson,
    onError = Color.White,
    errorContainer = CrimsonSoft,
    onErrorContainer = CrimsonOnSoft
)

private val AcademyDarkColorScheme = darkColorScheme(
    primary = BrushedGold,
    onPrimary = ObsidianBlack,
    primaryContainer = Color(0xFF2C2618),
    onPrimaryContainer = GoldContainer,
    secondary = ChalkCrimson,
    onSecondary = ObsidianBlack,
    secondaryContainer = Color(0xFF4C1D1D),
    onSecondaryContainer = CrimsonSoft,
    tertiary = BrushedGold,
    onTertiary = ObsidianBlack,
    background = Color(0xFF111214),
    onBackground = ChalkWhite,
    surface = Color(0xFF191B1F),
    onSurface = ChalkWhite,
    surfaceVariant = Color(0xFF23262C),
    onSurfaceVariant = Color(0xFFB8B8C2),
    outline = Color(0xFF343842)
)

val AcademyShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun AlemanTutorTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) AcademyDarkColorScheme else AcademyLightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AlemanTypography,
        shapes = AcademyShapes,
        content = content
    )
}
