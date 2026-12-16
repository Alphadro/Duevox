package com.appeks.duevox.core.design.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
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
 * @param themeMode defaults to [ThemeMode.Light] because the Dark palette is provisional
 * (see [DarkAppColors]). Dark can be selected explicitly (previews, showcase screens).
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
            colorScheme = appColorScheme(colors, darkTheme),
            content = content,
        )
    }
}

/**
 * Wraps a standard Material 3 dropdown menu so that its surface (and tonal-elevation tint) uses
 * the page background, as the design asks. The installed Material 3 version has no
 * `containerColor` on `DropdownMenu`, so the mapping goes through the color scheme here, the one
 * place allowed to configure Material components (PROJECT_GUIDELINES §4.1).
 *
 * Wrap only the `DropdownMenu`; the rest of the content keeps the normal scheme.
 */
@Composable
fun AppMenuTheme(content: @Composable () -> Unit) {
    val colors = MaterialTheme.appColors
    MaterialTheme(
        colorScheme = MaterialTheme.colorScheme.copy(
            surface = colors.backgroundPrimary,
            surfaceTint = colors.backgroundPrimary,
        ),
        content = content,
    )
}

/** Access to DueVox semantic colors: `MaterialTheme.appColors.contentPrimary`. */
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
 * `background`, `primary`, `error`. All other slots keep Material defaults of the matching
 * Light or Dark scheme, so standard Material components stay readable in both themes.
 *
 * Both schemes are fed by the same [AppColors] choice made in [AppTheme].
 *
 * TODO(designer): map remaining slots (surface, on-* colors, ...) once approved roles and
 *  values exist.
 */
private fun appColorScheme(colors: AppColors, darkTheme: Boolean): ColorScheme =
    if (darkTheme) {
        darkColorScheme(
            primary = colors.brandPrimary,
            background = colors.backgroundPrimary,
            error = colors.error,
        )
    } else {
        lightColorScheme(
            primary = colors.brandPrimary,
            background = colors.backgroundPrimary,
            error = colors.error,
        )
    }
