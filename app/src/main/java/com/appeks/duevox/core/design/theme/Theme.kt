package com.appeks.duevox.core.design.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable

/**
 * Central DueVox theme. Provides [AppColors] (read with `MaterialTheme.appColors`),
 * [AppTypography] (read with `MaterialTheme.appTypography`) and a minimal Material 3
 * color scheme.
 *
 * Dynamic color is intentionally not used: the approved palette must not be replaced by
 * system colors.
 *
 * @param themeMode defaults to [ThemeMode.Light] because the Dark palette is incomplete
 * (see [DarkAppColors]).
 */
@Composable
fun AppTheme(
    themeMode: ThemeMode = ThemeMode.Light,
    content: @Composable () -> Unit,
) {
    val darkTheme = themeMode.isDark(systemInDarkTheme = isSystemInDarkTheme())
    val colors = if (darkTheme) DarkAppColors else LightAppColors

    CompositionLocalProvider(
        LocalAppColors provides colors,
        LocalAppTypography provides DueVoxTypography,
    ) {
        MaterialTheme(
            colorScheme = appColorScheme(colors),
            content = content,
        )
    }
}

/** Access to DueVox semantic colors: `MaterialTheme.appColors.textPrimary`. */
val MaterialTheme.appColors: AppColors
    @Composable
    @ReadOnlyComposable
    get() = LocalAppColors.current

/** Access to DueVox text styles: `MaterialTheme.appTypography.screenTitle`. */
val MaterialTheme.appTypography: AppTypography
    @Composable
    @ReadOnlyComposable
    get() = LocalAppTypography.current

/**
 * Minimal mapping to Material 3, limited to slots whose approved token is unambiguous:
 * `background`, `primary`, `error`. All other slots keep Material defaults.
 *
 * TODO(designer): map remaining slots (surface, on-* colors, …) once approved roles and
 *  values exist. Based on the light scheme for both themes until the Dark palette is
 *  complete, since [DarkAppColors] currently equals [LightAppColors].
 */
private fun appColorScheme(colors: AppColors): ColorScheme = lightColorScheme(
    primary = colors.brandPrimary,
    background = colors.background,
    error = colors.error,
)
