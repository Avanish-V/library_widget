package com.example.librarywidget.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val ShelfDarkColorScheme = darkColorScheme(
    primary = ShelfPrimary,
    onPrimary = ShelfOnPrimary,
    primaryContainer = ShelfPrimaryContainer,
    onPrimaryContainer = ShelfOnPrimaryContainer,
    secondary = ShelfSecondary,
    onSecondary = ShelfOnSecondary,
    secondaryContainer = ShelfSecondaryContainer,
    onSecondaryContainer = ShelfOnSecondaryContainer,
    tertiary = ShelfTertiary,
    onTertiary = ShelfOnTertiary,
    tertiaryContainer = ShelfTertiaryContainer,
    onTertiaryContainer = ShelfOnTertiaryContainer,
    error = ShelfError,
    onError = ShelfOnError,
    errorContainer = ShelfErrorContainer,
    onErrorContainer = ShelfOnErrorContainer,
    background = ShelfBackground,
    onBackground = ShelfOnBackground,
    surface = ShelfSurface,
    onSurface = ShelfOnSurface,
    onSurfaceVariant = ShelfOnSurfaceVariant,
    surfaceContainerLowest = ShelfSurfaceContainerLowest,
    surfaceContainerLow = ShelfSurfaceContainerLow,
    surfaceContainer = ShelfSurfaceContainer,
    surfaceContainerHigh = ShelfSurfaceContainerHigh,
    surfaceContainerHighest = ShelfSurfaceContainerHighest,
    outline = ShelfOutline,
    outlineVariant = ShelfOutlineVariant,
    inverseSurface = ShelfInverseSurface,
    inverseOnSurface = ShelfInverseOnSurface,
    scrim = ShelfScrim
)

@Composable
fun LibraryWidgetTheme(
    content: @Composable () -> Unit
) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = ShelfBackground.toArgb()
            window.navigationBarColor = ShelfSurfaceContainerLowest.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
            WindowCompat.getInsetsController(window, view).isAppearanceLightNavigationBars = false
        }
    }

    MaterialTheme(
        colorScheme = ShelfDarkColorScheme,
        typography = Typography,
        content = content
    )
}
