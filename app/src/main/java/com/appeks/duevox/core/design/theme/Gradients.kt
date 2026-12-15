package com.appeks.duevox.core.design.theme

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.LinearGradientShader
import androidx.compose.ui.graphics.Shader
import androidx.compose.ui.graphics.ShaderBrush
import androidx.compose.ui.unit.LayoutDirection

/** Linear gradient from bottom-left to top-right: brandPrimary to brandAccent. */
val AppColors.primaryButtonGradient: Brush
    get() = Brush.linearGradient(
        colors = listOf(brandPrimary, brandAccent),
        start = Offset(0f, Float.POSITIVE_INFINITY),
        end = Offset(Float.POSITIVE_INFINITY, 0f),
    )

/**
 * Nearly vertical linear gradient from accentLight to accent: it starts at the top, slightly
 * to the left, and ends at the bottom, slightly to the right.
 *
 * TODO(designer): the slant is an estimate (the design says only "a bit"). Confirm or
 *  replace [AccentGradientSlant].
 */
val AppColors.accentGradient: Brush
    get() = object : ShaderBrush() {
        override fun createShader(size: Size): Shader = LinearGradientShader(
            from = Offset(size.width * AccentGradientSlant, 0f),
            to = Offset(size.width * (1f - AccentGradientSlant), size.height),
            colors = listOf(accentLight, accent),
        )
    }

/**
 * Inner dot of the selected radio button: vertical linear gradient from brandAccent at the top
 * to brandPrimary at the bottom.
 */
val AppColors.radioButtonGradient: Brush
    get() = Brush.verticalGradient(listOf(brandAccent, brandPrimary))

/** Horizontal share of the width where the accent gradient starts (and, mirrored, ends). */
private const val AccentGradientSlant = 0.3f


/**
 * Fill of the info banner: `brandPrimary` fading horizontally from [AppOpacity.InfoBannerFillStart]
 * to [AppOpacity.InfoBannerFillEnd]. It starts on the icon side, so it mirrors in RTL.
 */
fun AppColors.infoBannerGradient(layoutDirection: LayoutDirection): Brush = horizontalFade(
    color = brandPrimary,
    startAlpha = AppOpacity.InfoBannerFillStart,
    endAlpha = AppOpacity.InfoBannerFillEnd,
    layoutDirection = layoutDirection,
)

/** Horizontal fade of [color] from [startAlpha] to [endAlpha], left to right in LTR. */
private fun horizontalFade(
    color: Color,
    startAlpha: Float,
    endAlpha: Float,
    layoutDirection: LayoutDirection,
): Brush {
    val stops = listOf(color.copy(alpha = startAlpha), color.copy(alpha = endAlpha))
    return Brush.horizontalGradient(
        if (layoutDirection == LayoutDirection.Ltr) stops else stops.reversed(),
    )
}
