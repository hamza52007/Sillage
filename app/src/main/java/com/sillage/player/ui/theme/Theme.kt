package com.sillage.player.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Brand palette (mirrors res/values/colors.xml).
private val Ink = Color(0xFF0E0D12)
private val Bone = Color(0xFFF4EFE6)
private val Ember = Color(0xFFFF6B3D)
private val Dusk = Color(0xFF5B4B8A)

// Derived from the palette so text and icons stay readable.
private val EmberDeep = Color(0xFFA63410)
private val DuskLight = Color(0xFFA89DB8)

// Dark neutrals
private val DarkContainerLow = Color(0xFF131119)
private val DarkContainer = Color(0xFF16131E)
private val DarkContainerHigh = Color(0xFF191623)
private val DarkContainerHighest = Color(0xFF1C1828)
private val DarkSurfaceBright = Color(0xFF221D31)
private val DarkOnSurfaceVariant = Color(0xFFAFABA6)
private val DarkOutline = Color(0xFF817E7C)
private val DarkOutlineVariant = Color(0xFF3C3A3C)

// Light neutrals
private val LightContainerLowest = Color(0xFFFAF7F2)
private val LightContainerLow = Color(0xFFEEE9E1)
private val LightContainer = Color(0xFFE9E4DB)
private val LightContainerHigh = Color(0xFFE2DDD5)
private val LightContainerHighest = Color(0xFFDBD6CF)
private val LightSurfaceDim = Color(0xFFD6D2CA)
private val LightOnSurfaceVariant = Color(0xFF535152)
private val LightOutline = Color(0xFF767371)
private val LightOutlineVariant = Color(0xFFC6C2BC)
private val LightDuskContainer = Color(0xFFDCD5D7)

private val SillageLightColorScheme = lightColorScheme(
    primary = EmberDeep,
    onPrimary = Bone,
    primaryContainer = Ember,
    onPrimaryContainer = Ink,
    inversePrimary = Ember,
    secondary = Dusk,
    onSecondary = Bone,
    secondaryContainer = LightDuskContainer,
    onSecondaryContainer = Ink,
    tertiary = Dusk,
    onTertiary = Bone,
    tertiaryContainer = LightDuskContainer,
    onTertiaryContainer = Ink,
    background = Bone,
    onBackground = Ink,
    surface = Bone,
    onSurface = Ink,
    surfaceVariant = LightContainerHighest,
    onSurfaceVariant = LightOnSurfaceVariant,
    surfaceTint = Dusk,
    inverseSurface = Ink,
    inverseOnSurface = Bone,
    outline = LightOutline,
    outlineVariant = LightOutlineVariant,
    surfaceBright = Bone,
    surfaceDim = LightSurfaceDim,
    surfaceContainerLowest = LightContainerLowest,
    surfaceContainerLow = LightContainerLow,
    surfaceContainer = LightContainer,
    surfaceContainerHigh = LightContainerHigh,
    surfaceContainerHighest = LightContainerHighest,
)

private val SillageDarkColorScheme = darkColorScheme(
    primary = Ember,
    onPrimary = Ink,
    primaryContainer = Ember,
    onPrimaryContainer = Ink,
    inversePrimary = EmberDeep,
    secondary = DuskLight,
    onSecondary = Ink,
    secondaryContainer = Dusk,
    onSecondaryContainer = Bone,
    tertiary = DuskLight,
    onTertiary = Ink,
    tertiaryContainer = Dusk,
    onTertiaryContainer = Bone,
    background = Ink,
    onBackground = Bone,
    surface = Ink,
    onSurface = Bone,
    surfaceVariant = DarkContainerHighest,
    onSurfaceVariant = DarkOnSurfaceVariant,
    surfaceTint = Dusk,
    inverseSurface = Bone,
    inverseOnSurface = Ink,
    outline = DarkOutline,
    outlineVariant = DarkOutlineVariant,
    surfaceBright = DarkSurfaceBright,
    surfaceDim = Ink,
    surfaceContainerLowest = Ink,
    surfaceContainerLow = DarkContainerLow,
    surfaceContainer = DarkContainer,
    surfaceContainerHigh = DarkContainerHigh,
    surfaceContainerHighest = DarkContainerHighest,
)

/**
 * Sillage's Material 3 theme. Follows the system light/dark setting by default;
 * [darkTheme] can be overridden later (previews, an in-app theme choice).
 * Typography and shapes are Material defaults for now. Dynamic (wallpaper) color
 * is intentionally not used, to keep the brand palette.
 */
@Composable
fun SillageTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (darkTheme) SillageDarkColorScheme else SillageLightColorScheme,
        content = content,
    )
}
