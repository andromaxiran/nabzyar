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
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp

private val DarkColorScheme = darkColorScheme(
    primary = DarkSagePrimary,
    onPrimary = DarkSageOnPrimary,
    primaryContainer = DarkSagePrimaryContainer,
    onPrimaryContainer = DarkSageOnPrimaryContainer,
    secondary = DarkEucalyptusSecondary,
    onSecondary = DarkEucalyptusOnSecondary,
    secondaryContainer = DarkEucalyptusSecondaryContainer,
    onSecondaryContainer = DarkEucalyptusOnSecondaryContainer,
    tertiary = DarkTerracottaTertiary,
    onTertiary = DarkTerracottaOnTertiary,
    tertiaryContainer = DarkTerracottaTertiaryContainer,
    onTertiaryContainer = DarkTerracottaOnTerracottaContainer,
    background = ForestBackground,
    onBackground = ForestOnBackground,
    surface = ForestSurface,
    onSurface = ForestOnBackground,
    surfaceVariant = ForestSurfaceVariant,
    onSurfaceVariant = ForestOnSurfaceVariant,
    outline = ForestOutline,
    outlineVariant = ForestOutlineVariant,
    error = DarkTerracottaTertiary,
    onError = DarkTerracottaOnTertiary,
    errorContainer = DarkTerracottaTertiaryContainer,
    onErrorContainer = DarkTerracottaOnTerracottaContainer
)

private val LightColorScheme = lightColorScheme(
    primary = SagePrimary,
    onPrimary = SageOnPrimary,
    primaryContainer = SagePrimaryContainer,
    onPrimaryContainer = SageOnPrimaryContainer,
    secondary = EucalyptusSecondary,
    onSecondary = EucalyptusOnSecondary,
    secondaryContainer = EucalyptusSecondaryContainer,
    onSecondaryContainer = EucalyptusOnSecondaryContainer,
    tertiary = TerracottaTertiary,
    onTertiary = TerracottaOnTertiary,
    tertiaryContainer = TerracottaTertiaryContainer,
    onTertiaryContainer = TerracottaOnTertiaryContainer,
    background = CreamBackground,
    onBackground = CreamOnBackground,
    surface = IvorySurface,
    onSurface = CreamOnBackground,
    surfaceVariant = LinenSurfaceVariant,
    onSurfaceVariant = LinenOnSurfaceVariant,
    outline = SageOutline,
    outlineVariant = SageOutlineVariant,
    error = TerracottaTertiary,
    onError = TerracottaOnTertiary,
    errorContainer = TerracottaTertiaryContainer,
    onErrorContainer = TerracottaOnTertiaryContainer
)

val NabzYarShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun NabzYarTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = AppTypography,
            shapes = NabzYarShapes,
            content = content
        )
    }
}

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    NabzYarTheme(darkTheme = darkTheme, dynamicColor = dynamicColor, content = content)
}
