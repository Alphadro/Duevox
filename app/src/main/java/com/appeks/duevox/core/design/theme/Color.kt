package com.appeks.duevox.core.design.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

/**
 * DueVox semantic color tokens.
 *
 * Source of truth for token NAMES: "DueVox – Color System" document (camelCase in Kotlin).
 * Source of truth for HEX values: Color System document; PROJECT_GUIDELINES §4.1 lists
 * identical values for every token.
 *
 * Components must read colors through `MaterialTheme.appColors`, never by hex.
 *
 * ### Naming differences vs PROJECT_GUIDELINES §4.1 (pending final designer confirmation)
 * Names below follow the Color System document. The guidelines use different names
 * for these six tokens (same hex values):
 *
 * | Kotlin token (Color System) | Hex       | PROJECT_GUIDELINES §4.1 name |
 * |-----------------------------|-----------|------------------------------|
 * | `textPrimary`               | #1B1B8A   | `contentPrimary`             |
 * | `background`                | #F0F0FE   | `backgroundPrimary`          |
 * | `brandSecondary`            | #B199FD   | `softViolet`                 |
 * | `brandViolet`               | #9554FF   | `violet`                     |
 * | `freeTrial`                 | #428EFD   | `accentBlue`                 |
 * | `chartPink`                 | #FD78CC   | `chartCurrencyPink`          |
 *
 * `brandPrimary`, `billsGradientStart`, `billsGradientEnd`, `success`, `successLight`,
 * `warning`, `warningLight` and `error` are identical in both documents.
 *
 * Removed color: #FB7A3E must not be used or recreated.
 */
@Immutable
class AppColors(
    // Primary & content
    val textPrimary: Color,
    val brandPrimary: Color,
    val brandSecondary: Color,
    val brandViolet: Color,

    // Background
    val background: Color,

    /** White card fill (white icon chip). Dark value is provisional (aliases Light). */
    val surface: Color,

    // Blue
    val billsGradientStart: Color,
    val billsGradientEnd: Color,
    val freeTrial: Color,

    // Chart
    // Note: the Color System asks for chart colors to live in a dedicated Chart set;
    // kept flat for now so no new token/group name is introduced (pending confirmation).
    val chartPink: Color,

    // Success
    val success: Color,
    val successLight: Color,

    // Warning
    val warning: Color,
    val warningLight: Color,

    // Error & destructive
    val error: Color,

    /** Text and icons on filled (brand, accent, error, gradient) surfaces. */
    val onBrand: Color,

    /**
     * Thin outline of light surfaces such as the selector chip (white in Light).
     * TODO(designer): NEW token, needs approval. Dark value is provisional (aliases Light).
     */
    val border: Color,
)

/** Approved Light palette. */
val LightAppColors = AppColors(
    textPrimary = Color(0xFF1B1B8A),
    brandPrimary = Color(0xFF6300FC),
    brandSecondary = Color(0xFFB199FD),
    brandViolet = Color(0xFF9554FF),

    background = Color(0xFFF0F0FE),
    surface = Color(0xFFFFFFFF),

    billsGradientStart = Color(0xFF63B9FD),
    billsGradientEnd = Color(0xFF324EF9),
    freeTrial = Color(0xFF428EFD),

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
 * INCOMPLETE – Dark palette is not approved yet.
 *
 * TODO(designer): replace with approved Dark values. In particular the Dark equivalents of
 *  `textPrimary`, `brandPrimary` and `background` (and any Dark surface/text/icon/border
 *  roles) are still pending. No Dark color has been invented.
 *
 * Until then this intentionally aliases [LightAppColors] so that the Dark structure exists
 * and the app stays readable. This is the ONLY place that must change when the Dark palette
 * arrives; components and screens need no edits.
 */
val DarkAppColors: AppColors = LightAppColors

val LocalAppColors = staticCompositionLocalOf { LightAppColors }
