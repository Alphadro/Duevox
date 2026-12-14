package com.appeks.duevox.core.design.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

/**
 * DueVox semantic color tokens.
 *
 * Token names follow PROJECT_GUIDELINES §4.2 and §4.3. Components read colors through
 * `MaterialTheme.appColors`, never by HEX value and never from [LightAppColors] or
 * [DarkAppColors] directly.
 *
 * Both palettes define the same tokens; only the values differ.
 *
 * Removed color: #FB7A3E must not be used or recreated.
 */
@Immutable
class AppColors(
    // Content
    /** Primary content: important text, amounts, category titles, some icons, strokes, shadows. */
    val contentPrimary: Color,

    // Brand
    val brandPrimary: Color,
    /** Soft violet: button surfaces and selected-state backgrounds. */
    val brandSecondary: Color,
    /** Lighter brand accent: gradient stop, selected states, slider fills. */
    val brandAccent: Color,

    // Background and surfaces
    val backgroundPrimary: Color,

    /** White card fill (white icon chip). */
    val surface: Color,

    // Blue
    /** Info status (Free Trial text, icons and their low-opacity backgrounds; analytics). */
    val info: Color,
    /** Blue accent: accent buttons, end stop of blue gradients (Bills icon background). */
    val accent: Color,
    /** Light blue accent: start stop of blue gradients, informational highlights, chart accents. */
    val accentLight: Color,

    // Chart
    // Kept flat for now; may be grouped into a dedicated chart palette when the Analytics
    // references arrive (PROJECT_GUIDELINES §4.2).
    val chartPink: Color,

    // Success
    val success: Color,
    val successLight: Color,

    // Warning
    val warning: Color,
    val warningLight: Color,

    // Error and destructive
    val error: Color,

    /** Text and icons on filled (brand, accent, error, gradient) surfaces. */
    val onBrand: Color,

    /**
     * Thin outline of light surfaces such as the selector chip, and the top edge line of the
     * bottom navigation bar.
     * TODO(designer): provisional token, needs approval.
     */
    val border: Color,
)

/** Approved Light palette. */
val LightAppColors = AppColors(
    contentPrimary = Color(0xFF1B1B8A),

    brandPrimary = Color(0xFF6300FC),
    brandSecondary = Color(0xFFB199FD),
    brandAccent = Color(0xFF9554FF),

    backgroundPrimary = Color(0xFFF0F0FE),
    surface = Color(0xFFFFFFFF),

    info = Color(0xFF428EFD),
    accent = Color(0xFF324EF9),
    accentLight = Color(0xFF63B9FD),

    chartPink = Color(0xFFFD78CC),

    success = Color(0xFF15B560),
    successLight = Color(0xFF56DD8B),

    warning = Color(0xFFFF9D1A),
    warningLight = Color(0xFFFECD72),

    error = Color(0xFFEF2F4B),

    onBrand = Color(0xFFFFFFFF),

    border = Color(0xFFFFFFFF),
)

/**
 * Dark palette, PROVISIONAL.
 *
 * The only approved Dark value so far is `backgroundPrimary` (#0F1115). The designer will
 * derive the other Dark equivalents from that color by changing opacity. Until they arrive,
 * every other token intentionally keeps its Light value (marked PROVISIONAL below) so that
 * theme switching works end to end without inventing colors.
 *
 * Known consequence: `contentPrimary` (#1B1B8A) has low contrast on #0F1115 until its Dark
 * value is approved.
 *
 * This is the ONLY place that must change when the Dark palette arrives; components and
 * screens need no edits.
 */
val DarkAppColors = AppColors(
    contentPrimary = Color(0xFF1B1B8A), // PROVISIONAL

    brandPrimary = Color(0xFF6300FC), // PROVISIONAL
    brandSecondary = Color(0xFFB199FD), // PROVISIONAL
    brandAccent = Color(0xFF9554FF), // PROVISIONAL

    backgroundPrimary = Color(0xFF0F1115), // Approved Dark background
    surface = Color(0xFFFFFFFF), // PROVISIONAL

    info = Color(0xFF428EFD), // PROVISIONAL
    accent = Color(0xFF324EF9), // PROVISIONAL
    accentLight = Color(0xFF63B9FD), // PROVISIONAL

    chartPink = Color(0xFFFD78CC), // PROVISIONAL

    success = Color(0xFF15B560), // PROVISIONAL
    successLight = Color(0xFF56DD8B), // PROVISIONAL

    warning = Color(0xFFFF9D1A), // PROVISIONAL
    warningLight = Color(0xFFFECD72), // PROVISIONAL

    error = Color(0xFFEF2F4B), // PROVISIONAL

    onBrand = Color(0xFFFFFFFF), // PROVISIONAL

    border = Color(0xFFFFFFFF), // PROVISIONAL
)

val LocalAppColors = staticCompositionLocalOf { LightAppColors }
