package com.appeks.duevox.core.design.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.absoluteOffset
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.sp
import com.appeks.duevox.R
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppOpacity
import com.appeks.duevox.core.design.theme.AppShapes
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography
import com.appeks.duevox.core.design.theme.softShadow
import com.appeks.duevox.core.design.theme.trendAreaGradient
import kotlin.math.roundToInt
import kotlin.math.sqrt

/**
 * One sample of the current month in an [AppTrendChart].
 *
 * @param value position of the point on the vertical axis. Only the ratio to the other values
 * (of both months) matters, so amounts in any unit work.
 * @param amount formatted amount shown in the tooltip, for example "$25.02".
 * @param date formatted date shown in the tooltip, for example "Jun 5,2025".
 */
data class AppTrendPoint(
    val value: Float,
    val amount: String,
    val date: String,
)

/**
 * Line chart of a month's spending trend, compared with the previous month.
 *
 * - **Current month:** a smooth `brandPrimary` line with a `brandPrimary` area under it that
 *   fades from [AppOpacity.TrendAreaTop] at the line to nothing at the bottom.
 * - **Previous month:** a dashed `contentPrimary` line at [AppOpacity.TrendPreviousLine], behind
 *   the current one. It is only context, so it has no points and no tooltip.
 * - **Peaks and lows:** every local maximum and minimum of [points] gets a circle: a ring, or
 *   a filled circle when it is the selected one. The first and last point never get one.
 * - **Tooltip:** selecting a circle shows a card with its amount and date next to it. It opens
 *   toward the end and downward, and turns around where it would leave the chart.
 *
 * Both lines share one vertical scale, so the comparison is honest. Each line spreads its own
 * samples over the full width. The time axis always runs from left to right, in every layout
 * direction. The chart has no axes or labels.
 *
 * Selection is owned by the caller. Tapping a circle reports its index, tapping the selected
 * circle or empty space reports `null`. Only peaks and lows can be selected.
 *
 * Give it a width and a height through [modifier]. It needs at least two [points] to draw.
 *
 * @param previousValues values of the previous month, on the same scale as [AppTrendPoint.value].
 * @param selectedIndex index in [points] of the selected peak or low, or `null` for none.
 * @param description summary for screen readers. Each circle is also read on its own.
 */
@Composable
fun AppTrendChart(
    points: List<AppTrendPoint>,
    previousValues: List<Float>,
    selectedIndex: Int?,
    onSelectedIndexChange: (Int?) -> Unit,
    description: String,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.appColors
    val density = LocalDensity.current

    BoxWithConstraints(
        modifier = modifier.pointerInput(onSelectedIndexChange) {
            // Tapping empty space clears the selection. A tap on a circle is consumed by it.
            detectTapGestures { onSelectedIndexChange(null) }
        },
    ) {
        val widthPx = constraints.maxWidth.toFloat()
        val heightPx = constraints.maxHeight.toFloat()
        if (points.size < 2 || widthPx <= 0f || heightPx <= 0f) return@BoxWithConstraints

        val insetPx = with(density) { (AppDimensions.TrendPointSize / 2).toPx() }
        val shape = remember(points, previousValues, widthPx, heightPx, insetPx) {
            buildTrendShape(points.map { it.value }, previousValues, widthPx, heightPx, insetPx)
        }
        val peaksAndLows = remember(points) { findPeaksAndLows(points.map { it.value }) }
        val selectedPoint = selectedIndex?.takeIf { it in peaksAndLows }

        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .semantics { contentDescription = description },
        ) {
            drawPath(
                path = shape.previousPath,
                color = colors.contentPrimary.copy(alpha = AppOpacity.TrendPreviousLine),
                style = Stroke(
                    width = AppDimensions.TrendPreviousLineWidth.toPx(),
                    pathEffect = PathEffect.dashPathEffect(
                        floatArrayOf(
                            AppDimensions.TrendPreviousDashLength.toPx(),
                            AppDimensions.TrendPreviousDashGap.toPx(),
                        ),
                    ),
                ),
            )
            drawPath(
                path = shape.areaPath,
                brush = colors.trendAreaGradient(top = shape.lineTop, bottom = size.height),
            )
            drawPath(
                path = shape.linePath,
                color = colors.brandPrimary,
                style = Stroke(
                    width = AppDimensions.TrendLineWidth.toPx(),
                    cap = StrokeCap.Round,
                    join = StrokeJoin.Round,
                ),
            )
            val radius = AppDimensions.TrendPointSize.toPx() / 2f
            val ring = AppDimensions.TrendPointRingWidth.toPx()
            peaksAndLows.forEach { index ->
                val center = shape.current[index]
                drawCircle(color = colors.brandPrimary, radius = radius, center = center)
                if (index != selectedPoint) {
                    // Hollow circle: the surface color inside a brand ring.
                    drawCircle(color = colors.surface, radius = radius - ring, center = center)
                }
            }
        }

        // One touch target per circle, at least 48dp wide, with its own description.
        val touchHalfPx = with(density) { AppDimensions.MinTouchTarget.toPx() / 2f }
        peaksAndLows.forEach { index ->
            key(index) {
                val center = shape.current[index]
                val point = points[index]
                val pointDescription = stringResource(
                    R.string.trend_point_description,
                    point.amount,
                    point.date,
                )
                Box(
                    modifier = Modifier
                        .absoluteOffset {
                            IntOffset(
                                (center.x - touchHalfPx).roundToInt(),
                                (center.y - touchHalfPx).roundToInt(),
                            )
                        }
                        .size(AppDimensions.MinTouchTarget)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            role = Role.Button,
                        ) { onSelectedIndexChange(if (index == selectedPoint) null else index) }
                        .semantics {
                            contentDescription = pointDescription
                            selected = index == selectedPoint
                        },
                )
            }
        }

        if (selectedPoint != null) {
            TrendTooltipHost(
                anchor = shape.current[selectedPoint],
                gapPx = with(density) { AppDimensions.TrendTooltipAnchorGap.toPx() },
                overlapPx = with(density) { AppDimensions.TrendTooltipAnchorOverlap.toPx() },
                modifier = Modifier.fillMaxSize(),
            ) {
                TrendTooltip(point = points[selectedPoint])
            }
        }
    }
}

/** Date line of the tooltip: the owner asked for `textButton` at 8sp, which is not on the type scale. */
private val TooltipDateFontSize = 8.sp

/** White card with the amount (large) and the date (small). Display-only. */
@Composable
private fun TrendTooltip(point: AppTrendPoint, modifier: Modifier = Modifier) {
    val colors = MaterialTheme.appColors
    val typography = MaterialTheme.appTypography

    // The width follows the text, with a padding on both sides. The height is a minimum, so
    // larger font scales grow the card instead of cutting the text.
    Column(
        modifier = modifier
            .defaultMinSize(minHeight = AppDimensions.TrendTooltipHeight)
            .softShadow(AppShapes.TrendTooltip, colors.contentPrimary)
            .clip(AppShapes.TrendTooltip)
            .background(colors.surface)
            .padding(horizontal = AppDimensions.TrendTooltipHorizontalPadding)
            // The matching circle already reads the amount and the date.
            .clearAndSetSemantics {},
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Text(
            text = point.amount,
            style = typography.setItemTitle,
            color = colors.contentPrimary,
            maxLines = 1,
        )
        Text(
            text = point.date,
            style = typography.textButton.copy(fontSize = TooltipDateFontSize),
            color = colors.contentPrimary,
            maxLines = 1,
        )
    }
}

/**
 * Places its single child next to [anchor] (a pixel position in its own area): to the right and
 * downward by default, to the left where it would pass the right edge, and above where it would
 * pass the bottom edge. Positions are absolute, so the chart is not mirrored in RTL.
 */
@Composable
private fun TrendTooltipHost(
    anchor: Offset,
    gapPx: Float,
    overlapPx: Float,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    Layout(content = content, modifier = modifier) { measurables, constraints ->
        val placeable = measurables.first().measure(Constraints())
        layout(constraints.maxWidth, constraints.maxHeight) {
            val fitsAtEnd = anchor.x + gapPx + placeable.width <= constraints.maxWidth
            val x = if (fitsAtEnd) anchor.x + gapPx else anchor.x - gapPx - placeable.width
            val fitsBelow = anchor.y - overlapPx + placeable.height <= constraints.maxHeight
            val y = if (fitsBelow) anchor.y - overlapPx else anchor.y + overlapPx - placeable.height
            placeable.place(x.roundToInt(), y.roundToInt())
        }
    }
}

/** Pixel geometry of the chart for one size: the sample positions and the paths drawn from them. */
private class TrendShape(
    val current: List<Offset>,
    val linePath: Path,
    val areaPath: Path,
    val previousPath: Path,
    /** Highest position of the current line; the area gradient starts here. */
    val lineTop: Float,
)

private fun buildTrendShape(
    values: List<Float>,
    previousValues: List<Float>,
    width: Float,
    height: Float,
    inset: Float,
): TrendShape {
    val all = values + previousValues
    val min = all.min()
    val max = all.max()
    val current = plot(values, min, max, width, height, inset)
    val previous = plot(previousValues, min, max, width, height, inset)
    return TrendShape(
        current = current,
        linePath = smoothPath(current),
        areaPath = smoothPath(current, fillTo = height),
        previousPath = smoothPath(previous),
        lineTop = current.minOf { it.y },
    )
}

/**
 * Maps [values] to pixel positions: spread evenly over [width], on a scale shared with the other
 * month. The top and bottom keep [inset] free, so a circle on the highest or lowest value is
 * not cut off.
 */
private fun plot(
    values: List<Float>,
    min: Float,
    max: Float,
    width: Float,
    height: Float,
    inset: Float,
): List<Offset> {
    if (values.size < 2) return emptyList()
    val range = max - min
    val usable = height - inset * 2f
    return values.mapIndexed { index, value ->
        val share = if (range > 0f) (value - min) / range else 0.5f
        Offset(
            x = width * index / (values.size - 1),
            y = inset + (1f - share) * usable,
        )
    }
}

/** Indexes of the local maxima and minima. The first and last sample are never included. */
private fun findPeaksAndLows(values: List<Float>): List<Int> =
    (1 until values.lastIndex).filter { index ->
        val before = values[index - 1]
        val value = values[index]
        val after = values[index + 1]
        (value > before && value > after) || (value < before && value < after)
    }

/**
 * Smooth curve through [points]. It is a monotone cubic curve: the tangent is flat on every
 * peak and low and never overshoots, so a circle always sits exactly on the line's extreme.
 * With [fillTo] set, the path continues down to that y, back to the start, and closes: the area
 * under the line.
 */
private fun smoothPath(points: List<Offset>, fillTo: Float? = null): Path {
    val path = Path()
    if (points.size < 2) return path
    val tangents = monotoneTangents(points)
    path.moveTo(points[0].x, points[0].y)
    for (index in 0 until points.lastIndex) {
        val from = points[index]
        val to = points[index + 1]
        val third = (to.x - from.x) / 3f
        path.cubicTo(
            from.x + third, from.y + tangents[index] * third,
            to.x - third, to.y - tangents[index + 1] * third,
            to.x, to.y,
        )
    }
    if (fillTo != null) {
        path.lineTo(points.last().x, fillTo)
        path.lineTo(points.first().x, fillTo)
        path.close()
    }
    return path
}

/** Slopes of the monotone cubic (Fritsch-Carlson) curve at every point. */
private fun monotoneTangents(points: List<Offset>): FloatArray {
    val count = points.size
    val secants = FloatArray(count - 1) {
        (points[it + 1].y - points[it].y) / (points[it + 1].x - points[it].x)
    }
    val tangents = FloatArray(count)
    tangents[0] = secants.first()
    tangents[count - 1] = secants.last()
    for (index in 1 until count - 1) {
        tangents[index] = if (secants[index - 1] * secants[index] <= 0f) {
            0f
        } else {
            (secants[index - 1] + secants[index]) / 2f
        }
    }
    for (index in 0 until count - 1) {
        val secant = secants[index]
        if (secant == 0f) {
            tangents[index] = 0f
            tangents[index + 1] = 0f
            continue
        }
        val a = tangents[index] / secant
        val b = tangents[index + 1] / secant
        val squares = a * a + b * b
        if (squares > MaxTangentSquares) {
            val scale = MaxTangentRatio / sqrt(squares)
            tangents[index] = scale * a * secant
            tangents[index + 1] = scale * b * secant
        }
    }
    return tangents
}

/** Fritsch-Carlson limit: the tangent may be at most 3 times the secant, so the curve stays monotone. */
private const val MaxTangentRatio = 3f
private const val MaxTangentSquares = MaxTangentRatio * MaxTangentRatio
