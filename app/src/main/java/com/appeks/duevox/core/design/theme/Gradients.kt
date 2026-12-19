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

/** Vertical gradient: brandSecondary at the top, brandPrimary at the bottom. */
val AppColors.brandGradient: Brush
    get() = Brush.verticalGradient(listOf(brandSecondary, brandPrimary))

/** Vertical gradient: successLight at the top, success at the bottom. */
val AppColors.successGradient: Brush
    get() = Brush.verticalGradient(listOf(successLight, success))

/** Vertical gradient: warningLight at the top, warning at the bottom. */
val AppColors.warningGradient: Brush
    get() = Brush.verticalGradient(listOf(warningLight, warning))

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

/**
 * Diagonal linear gradient from the top-left corner to the bottom-right corner: warning to error.
 *
 * TODO(designer): the direction is an estimate from the reference image; confirm or replace.
 */
val AppColors.warningErrorGradient: Brush
    get() = Brush.linearGradient(
        colors = listOf(warning, error),
        start = Offset.Zero,
        end = Offset.Infinite,
    )

/**
 * Selected pill of the segmented switch: linear gradient from the top-left corner to the
 * bottom-right corner, from brandSecondary to brandPrimary.
 */
val AppColors.segmentedSwitchGradient: Brush
    get() = Brush.linearGradient(
        colors = listOf(brandSecondary, brandPrimary),
        start = Offset.Zero,
        end = Offset.Infinite,
    )

/** Selected item of the option selector: vertical, brandSecondary (top) to brandPrimary (bottom). */
val AppColors.optionSelectorGradient: Brush
    get() = Brush.verticalGradient(listOf(brandSecondary, brandPrimary))

/** Selected day of the calendar: top-right to bottom-left, brandSecondary to brandPrimary. */
val AppColors.calendarDayGradient: Brush
    get() = Brush.linearGradient(
        colors = listOf(brandSecondary, brandPrimary),
        start = Offset(Float.POSITIVE_INFINITY, 0f),
        end = Offset(0f, Float.POSITIVE_INFINITY),
    )

/** Selected tab: horizontal linear gradient, left to right, from brandAccent to brandPrimary. */
val AppColors.tabSelectedGradient: Brush
    get() = Brush.horizontalGradient(listOf(brandAccent, brandPrimary))

/**
 * Selected bottom navigation indicator: `brandPrimary` at full opacity in the middle, fading to
 * [AppOpacity.BottomBarIndicatorEdge] at both ends. Symmetric, so it needs no RTL handling.
 * The ends keep the hue of `brandPrimary` so the fade does not pass through gray.
 */
val AppColors.bottomBarIndicatorGradient: Brush
    get() = Brush.horizontalGradient(
        listOf(
            brandPrimary.copy(alpha = AppOpacity.BottomBarIndicatorEdge),
            brandPrimary,
            brandPrimary.copy(alpha = AppOpacity.BottomBarIndicatorEdge),
        ),
    )

/**
 * Edge hint of a scrolling tab strip: [fill] solid at the outer edge and fading out toward the
 * tabs, so tabs scrolled under it disappear softly. It is at the start edge when [atStart] is
 * true, otherwise at the end edge, and mirrors in RTL. The faded end keeps the hue of [fill].
 */
fun tabEdgeFade(fill: Color, atStart: Boolean, layoutDirection: LayoutDirection): Brush {
    val faded = fill.copy(alpha = AppOpacity.TabEdgeFadeEnd)
    val onLeft = atStart == (layoutDirection == LayoutDirection.Ltr)
    return Brush.horizontalGradient(
        colorStops = if (onLeft) {
            arrayOf(0f to fill, TabEdgeSolidShare to fill, 1f to faded)
        } else {
            arrayOf(0f to faded, 1f - TabEdgeSolidShare to fill, 1f to fill)
        },
    )
}

/** Share of the tab edge hint that stays solid before the fade starts. */
private const val TabEdgeSolidShare = 0.6f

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

/**
 * Fill of the heavy payment days card: horizontal, `warningLight` at
 * [AppOpacity.HeavyPaymentDaysFillStart] to `chartPink` at [AppOpacity.HeavyPaymentDaysFillEnd].
 * It starts on the icon side, so it mirrors in RTL.
 */
fun AppColors.heavyPaymentDaysGradient(layoutDirection: LayoutDirection): Brush {
    val stops = listOf(
        warningLight.copy(alpha = AppOpacity.HeavyPaymentDaysFillStart),
        chartPink.copy(alpha = AppOpacity.HeavyPaymentDaysFillEnd),
    )
    return Brush.horizontalGradient(
        if (layoutDirection == LayoutDirection.Ltr) stops else stops.reversed(),
    )
}

/**
 * Area under the current month line of the trend chart: `brandPrimary` at [AppOpacity.TrendAreaTop]
 * at [top] (the highest point of the line), fading to [AppOpacity.TrendAreaBottom] at [bottom].
 * Both are pixel positions in the drawing area.
 */
fun AppColors.trendAreaGradient(top: Float, bottom: Float): Brush = Brush.verticalGradient(
    colors = listOf(
        brandPrimary.copy(alpha = AppOpacity.TrendAreaTop),
        brandPrimary.copy(alpha = AppOpacity.TrendAreaBottom),
    ),
    startY = top,
    endY = bottom,
)