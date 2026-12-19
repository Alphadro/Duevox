package com.appeks.duevox.core.design.components

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.unit.Dp
import com.appeks.duevox.core.design.theme.AppOpacity
import kotlin.math.PI
import kotlin.math.asin
import kotlin.math.ceil
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin
import kotlin.math.sqrt

/** One slice of an [AppDonutChart]: its share of the whole and the gradient that fills it. */
data class AppDonutSlice(
    /** Share of the whole. Only the ratio to the other slices matters, so percents or amounts work. */
    val value: Float,
    val brush: Brush,
)

/**
 * Three-dimensional donut chart, seen from the bottom-right: a ring face with a solid side wall
 * under it, visible along the bottom and the right, and on the far side of the hole.
 *
 * - **Slices:** one ring segment per slice, clockwise from the top, with rounded corners and a
 *   small [sliceGap] between neighbours. Each is filled with its own [AppDonutSlice.brush]
 *   stretched over the slice's own bounds, so a vertical gradient (the Home chip gradients) runs
 *   from the top to the bottom of every slice instead of across the whole ring.
 * - **Depth:** the side wall is the same ring drawn again, shifted toward the bottom-right in
 *   small steps, and darkened with [depthColor]. The shift is [depth] down and a share of it to
 *   the right.
 *
 * The chart fits the face and its side wall in [modifier]'s size, centered. It is decorative: the
 * data it shows must also be given as text next to it.
 *
 * @param thickness width of the ring face.
 * @param depth height of the side wall.
 * @param sliceCornerRadius largest corner radius of a slice. A slice that is too thin to fit it
 * gets the largest radius that fits.
 * @param sliceGap gap between two neighbouring slices, measured along the middle of the ring.
 * @param depthColor color that darkens the side wall, at [AppOpacity.SpendingChartSideShade].
 */
@Composable
fun AppDonutChart(
    slices: List<AppDonutSlice>,
    thickness: Dp,
    depth: Dp,
    sliceCornerRadius: Dp,
    sliceGap: Dp,
    depthColor: Color,
    modifier: Modifier = Modifier,
) {
    Canvas(modifier = modifier.clearAndSetSemantics {}) {
        val total = slices.sumOf { it.value.toDouble() }.toFloat()
        if (total <= 0f) return@Canvas

        val depthY = depth.toPx()
        val depthX = depthY * DepthHorizontalShare
        val face = min(size.width - depthX, size.height - depthY)
        if (face <= 0f) return@Canvas

        val outer = Rect(
            offset = Offset(
                (size.width - (face + depthX)) / 2f,
                (size.height - (face + depthY)) / 2f,
            ),
            size = Size(face, face),
        )
        val inner = outer.deflate(thickness.toPx())
        val layout = SliceLayout(
            outer = outer,
            inner = inner,
            gapDegrees = gapToDegrees(sliceGap.toPx(), (outer.width + inner.width) / 4f),
            maxCornerRadius = sliceCornerRadius.toPx(),
        )

        // Side wall, from the farthest copy to the nearest, then the face on top.
        val steps = ceil(depthY / SideStepPx).toInt().coerceAtLeast(1)
        for (step in steps downTo 1) {
            val share = step / steps.toFloat()
            translate(depthX * share, depthY * share) {
                drawSlices(slices, total, layout, shade = depthColor)
            }
        }
        drawSlices(slices, total, layout, shade = null)
    }
}

/** Geometry shared by every slice of one chart. */
private class SliceLayout(
    val outer: Rect,
    val inner: Rect,
    val gapDegrees: Float,
    val maxCornerRadius: Float,
)

private fun DrawScope.drawSlices(
    slices: List<AppDonutSlice>,
    total: Float,
    layout: SliceLayout,
    shade: Color?,
) {
    var start = FirstSliceAngle
    slices.forEach { slice ->
        val sweep = slice.value / total * FullCircle
        val drawnSweep = sweep - layout.gapDegrees
        if (drawnSweep > 0f) {
            // The gap is split evenly between both ends of the slice.
            val path = roundedRingSegment(
                outer = layout.outer,
                inner = layout.inner,
                startDegrees = start + layout.gapDegrees / 2f,
                sweepDegrees = drawnSweep,
                cornerRadius = fittingCornerRadius(layout, drawnSweep),
            )
            val bounds = path.getBounds()
            clipPath(path) {
                translate(bounds.left, bounds.top) {
                    drawRect(brush = slice.brush, size = bounds.size)
                }
            }
            if (shade != null) {
                drawPath(path, shade.copy(alpha = AppOpacity.SpendingChartSideShade))
            }
        }
        start += sweep
    }
}

/** Angle, in degrees, that a gap of [gapPx] covers on a circle of radius [radiusPx]. */
private fun gapToDegrees(gapPx: Float, radiusPx: Float): Float =
    if (radiusPx <= 0f) 0f else Math.toDegrees((gapPx / radiusPx).toDouble()).toFloat()

/**
 * The largest corner radius that fits a slice drawn over [drawnSweep] degrees, up to the layout's
 * maximum. A corner circle touches the inner arc, the outer arc and the straight edge of the
 * slice, so it needs half the ring width and, along the inner arc, room for both corners.
 */
private fun fittingCornerRadius(layout: SliceLayout, drawnSweep: Float): Float {
    val outerRadius = layout.outer.width / 2f
    val innerRadius = layout.inner.width / 2f
    val widthLimit = (outerRadius - innerRadius) / 2f * CornerWidthShare
    // Both inner corners must fit on the inner arc: 2 * asin(k / (r + k)) <= sweep.
    val s = sin(Math.toRadians(drawnSweep / 2.0)).toFloat() * CornerArcShare
    val arcLimit = innerRadius * s / (1f - s)
    return min(layout.maxCornerRadius, min(widthLimit, arcLimit)).coerceAtLeast(0f)
}

/**
 * Ring segment with four rounded corners. Each corner is a circle of [cornerRadius] that touches
 * the straight edge and the arc next to it; the path is built clockwise from the inner end of the
 * start edge.
 */
private fun roundedRingSegment(
    outer: Rect,
    inner: Rect,
    startDegrees: Float,
    sweepDegrees: Float,
    cornerRadius: Float,
): Path {
    val k = cornerRadius
    val center = outer.center
    val outerRadius = outer.width / 2f
    val innerRadius = inner.width / 2f
    val endDegrees = startDegrees + sweepDegrees

    if (k <= 0f) {
        return Path().apply {
            arcTo(outer, startDegrees, sweepDegrees, true)
            arcTo(inner, endDegrees, -sweepDegrees, false)
            close()
        }
    }

    // Angle, in degrees, between a straight edge and the corner circle's touch point on an arc.
    val outerShift = Math.toDegrees(asin((k / (outerRadius - k)).toDouble())).toFloat()
    val innerShift = Math.toDegrees(asin((k / (innerRadius + k)).toDouble())).toFloat()
    // Distance from the ring center to where a corner circle touches a straight edge.
    val outerEdge = sqrt((outerRadius - k) * (outerRadius - k) - k * k)
    val innerEdge = sqrt((innerRadius + k) * (innerRadius + k) - k * k)

    fun point(radius: Float, degrees: Float): Offset {
        val rad = degrees * PI.toFloat() / 180f
        return Offset(center.x + radius * cos(rad), center.y + radius * sin(rad))
    }

    fun cornerRect(cornerCenterRadius: Float, degrees: Float): Rect {
        val c = point(cornerCenterRadius, degrees)
        return Rect(c.x - k, c.y - k, c.x + k, c.y + k)
    }

    return Path().apply {
        // Start edge: from the inner corner up to the outer corner.
        moveTo(point(innerEdge, startDegrees))
        lineTo(point(outerEdge, startDegrees))
        // Outer corner at the start, then the outer arc, then the outer corner at the end.
        arcTo(cornerRect(outerRadius - k, startDegrees + outerShift), startDegrees - 90f, 90f + outerShift, false)
        arcTo(outer, startDegrees + outerShift, sweepDegrees - 2f * outerShift, false)
        arcTo(cornerRect(outerRadius - k, endDegrees - outerShift), endDegrees - outerShift, 90f + outerShift, false)
        // End edge: from the outer corner down to the inner corner.
        lineTo(point(innerEdge, endDegrees))
        // Inner corner at the end, then the inner arc backwards, then the inner corner at the start.
        arcTo(cornerRect(innerRadius + k, endDegrees - innerShift), endDegrees + 90f, 90f - innerShift, false)
        arcTo(inner, endDegrees - innerShift, -(sweepDegrees - 2f * innerShift), false)
        arcTo(cornerRect(innerRadius + k, startDegrees + innerShift), startDegrees + innerShift + 180f, 90f - innerShift, false)
        close()
    }
}

private fun Path.moveTo(offset: Offset) = moveTo(offset.x, offset.y)

private fun Path.lineTo(offset: Offset) = lineTo(offset.x, offset.y)

/** Angle of the first slice's start: 12 o'clock, since 0 degrees is 3 o'clock in Compose. */
private const val FirstSliceAngle = -90f
private const val FullCircle = 360f

/**
 * Share of half the ring width that a corner radius may use. Below 1, so the straight edge keeps
 * a visible length between its two corners.
 */
private const val CornerWidthShare = 0.9f

/** Share of the sine bound that the corners may use on the inner arc, so it never shrinks to a point. */
private const val CornerArcShare = 0.9f

/** Distance, in px, between two copies of the ring that build the side wall. */
private const val SideStepPx = 2f

/**
 * Share of the depth that the side wall is shifted to the right (the rest is shifted down).
 * TODO(designer): estimated from the reference image; confirm or replace.
 */
private const val DepthHorizontalShare = 0.6f