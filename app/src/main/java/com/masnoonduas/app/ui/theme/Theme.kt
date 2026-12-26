package com.masnoonduas.app.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColorScheme = lightColorScheme(
    primary = LightPrimaryGreen,
    onPrimary = LightOnPrimary,
    primaryContainer = LightGreenTint,
    onPrimaryContainer = LightPrimaryGreen,
    secondary = LightSoftGold,
    onSecondary = Color.White,
    secondaryContainer = LightGoldTint,
    onSecondaryContainer = LightTextPrimary,
    background = LightBackground,
    onBackground = LightTextPrimary,
    surface = LightSurface,
    onSurface = LightTextPrimary,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightTextSecondary,
    outline = LightBorder,
    outlineVariant = LightBorder
)

private val DarkColorScheme = darkColorScheme(
    primary = DarkPrimaryGreen,
    onPrimary = DarkOnPrimary,
    primaryContainer = DarkGreenTint,
    onPrimaryContainer = DarkPrimaryGreen,
    secondary = DarkSoftGold,
    onSecondary = DarkOnPrimary,
    secondaryContainer = DarkGoldTint,
    onSecondaryContainer = DarkTextPrimary,
    background = DarkBackground,
    onBackground = DarkTextPrimary,
    surface = DarkSurface,
    onSurface = DarkTextPrimary,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkTextSecondary,
    outline = DarkBorder,
    outlineVariant = DarkBorder
)

data class MasnoonExtraColors(
    val gold: Color,
    val goldTint: Color,
    val greenTint: Color,
    val border: Color,
    val textSecondary: Color,
    val isDark: Boolean
)

private val LocalMasnoonColors = staticCompositionLocalOf {
    MasnoonExtraColors(
        gold = LightSoftGold,
        goldTint = LightGoldTint,
        greenTint = LightGreenTint,
        border = LightBorder,
        textSecondary = LightTextSecondary,
        isDark = false
    )
}

object MasnoonTheme {
    val colors: MasnoonExtraColors
        @Composable
        @ReadOnlyComposable
        get() = LocalMasnoonColors.current
}

@Composable
fun MasnoonDuasTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val extraColors = if (darkTheme) {
        MasnoonExtraColors(
            gold = DarkSoftGold,
            goldTint = DarkGoldTint,
            greenTint = DarkGreenTint,
            border = DarkBorder,
            textSecondary = DarkTextSecondary,
            isDark = true
        )
    } else {
        MasnoonExtraColors(
            gold = LightSoftGold,
            goldTint = LightGoldTint,
            greenTint = LightGreenTint,
            border = LightBorder,
            textSecondary = LightTextSecondary,
            isDark = false
        )
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                window.statusBarColor = colorScheme.background.toArgb()
                window.navigationBarColor = colorScheme.background.toArgb()
                val controller = WindowCompat.getInsetsController(window, view)
                controller.isAppearanceLightStatusBars = !darkTheme
                controller.isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    CompositionLocalProvider(LocalMasnoonColors provides extraColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = MasnoonTypography,
            content = content
        )
    }
}
