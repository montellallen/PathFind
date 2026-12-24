package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

private val PathFindDarkColorScheme = darkColorScheme(
    primary = PathFindDarkPrimary,
    onPrimary = PathFindDarkOnPrimary,
    primaryContainer = PathFindDarkPrimaryContainer,
    onPrimaryContainer = PathFindDarkOnPrimaryContainer,
    secondary = PathFindDarkSecondary,
    onSecondary = PathFindDarkOnSecondary,
    secondaryContainer = PathFindDarkSecondaryContainer,
    onSecondaryContainer = PathFindDarkOnSecondaryContainer,
    tertiary = PathFindDarkTertiary,
    onTertiary = PathFindDarkOnTertiary,
    tertiaryContainer = PathFindDarkTertiaryContainer,
    onTertiaryContainer = PathFindDarkOnTertiaryContainer,
    error = PathFindDarkError,
    onError = PathFindDarkOnError,
    errorContainer = PathFindDarkErrorContainer,
    onErrorContainer = PathFindDarkOnErrorContainer,
    background = PathFindDarkBackground,
    onBackground = PathFindDarkOnBackground,
    surface = PathFindDarkSurface,
    onSurface = PathFindDarkOnSurface,
    surfaceVariant = PathFindDarkSurfaceVariant,
    onSurfaceVariant = PathFindDarkOnSurfaceVariant,
    outline = PathFindDarkOutline,
    outlineVariant = PathFindDarkOutlineVariant,
    surfaceContainerLowest = PathFindDarkSurfaceContainerLowest,
    surfaceContainerLow = PathFindDarkSurfaceContainerLow,
    surfaceContainer = PathFindDarkSurfaceContainer,
    surfaceContainerHigh = PathFindDarkSurfaceContainerHigh,
    surfaceContainerHighest = PathFindDarkSurfaceContainerHighest,
)

private val PathFindLightColorScheme = lightColorScheme(
    primary = PathFindLightPrimary,
    onPrimary = PathFindLightOnPrimary,
    primaryContainer = PathFindLightPrimaryContainer,
    onPrimaryContainer = PathFindLightOnPrimaryContainer,
    secondary = PathFindLightSecondary,
    onSecondary = PathFindLightOnSecondary,
    secondaryContainer = PathFindLightSecondaryContainer,
    onSecondaryContainer = PathFindLightOnSecondaryContainer,
    tertiary = PathFindLightTertiary,
    onTertiary = PathFindLightOnTertiary,
    tertiaryContainer = PathFindLightTertiaryContainer,
    onTertiaryContainer = PathFindLightOnTertiaryContainer,
    error = PathFindLightError,
    onError = PathFindLightOnError,
    errorContainer = PathFindLightErrorContainer,
    onErrorContainer = PathFindLightOnErrorContainer,
    background = PathFindLightBackground,
    onBackground = PathFindLightOnBackground,
    surface = PathFindLightSurface,
    onSurface = PathFindLightOnSurface,
    surfaceVariant = PathFindLightSurfaceVariant,
    onSurfaceVariant = PathFindLightOnSurfaceVariant,
    outline = PathFindLightOutline,
    outlineVariant = PathFindLightOutlineVariant,
    surfaceContainerLowest = PathFindLightSurfaceContainerLowest,
    surfaceContainerLow = PathFindLightSurfaceContainerLow,
    surfaceContainer = PathFindLightSurfaceContainer,
    surfaceContainerHigh = PathFindLightSurfaceContainerHigh,
    surfaceContainerHighest = PathFindLightSurfaceContainerHighest,
)

val PathFindShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp),
)

@Composable
fun PathFindTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit,
) {
    val context = LocalContext.current
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> PathFindDarkColorScheme
        else -> PathFindLightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = PathFindTypography,
        shapes = PathFindShapes,
        content = content,
    )
}
