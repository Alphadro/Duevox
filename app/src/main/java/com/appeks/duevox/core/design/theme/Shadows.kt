package com.appeks.duevox.core.design.theme

import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawOutline
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.ln

/**
 * The soft shadow style shared by chips and the segmented switch: two [dropShadow] layers (a
 * wide faint ambient one and a tight contact one) in [color], normally `contentPrimary`. Sizes
 * and opacities come from `AppDimensions.SoftShadow*` and `AppOpacity.SoftShadow*`, so the
 * look is tuned in one place. The same rules as [dropShadow] apply: the element must be opaque.
 */
fun Modifier.softShadow(shape: Shape, color: Color): Modifier = this
    .dropShadow(
        shape = shape,
        color = color.copy(alpha = AppOpacity.SoftShadowAmbient),
        blur = AppDimensions.SoftShadowAmbientBlur,
        offsetY = AppDimensions.SoftShadowAmbientOffsetY,
    )
    .dropShadow(
        shape = shape,
        color = color.copy(alpha = AppOpacity.SoftShadowContact),
        blur = AppDimensions.SoftShadowContactBlur,
        offsetY = AppDimensions.SoftShadowContactOffsetY,
    )

/**
 * Soft drop shadow drawn behind an opaque element, following its [shape].
 *
 * [blur] works like the Figma / CSS blur field (Gaussian, sigma = blur / 2), [color] carries
 * the shadow opacity, and [offsetX] / [offsetY] shift the shadow. Call it twice for a layered
 * shadow (a wide ambient one plus a tight contact one).
 *
 * Apply it where the modifier size equals the visible element: a padding or minimum touch
 * target that comes after it would make the shadow larger than the element.
 *
 * Compose's `Modifier.shadow` has no offset or blur control, so this is plain Canvas drawing
 * and looks the same on every API level. Soft shadows are very faint, so the fade is built
 * from layers of exactly one 8-bit alpha step (1/255) each, placed where the Gaussian edge
 * reaches that step. Splitting the opacity evenly over many layers would round most of them
 * to zero and leave a hard, uneven ring.
 *
 * The element must be opaque, otherwise the shadow shows through it.
 */
fun Modifier.dropShadow(
    shape: Shape,
    color: Color,
    blur: Dp,
    offsetX: Dp = 0.dp,
    offsetY: Dp = 0.dp,
): Modifier = drawBehind {
    val sigma = blur.toPx() / 2f
    if (sigma <= 0f) return@drawBehind
    val dx = offsetX.toPx()
    val dy = offsetY.toPx()
    val peak = color.alpha * AlphaSteps
    val layerColor = color.copy(alpha = 1f / AlphaSteps)
    val minGrow = -size.minDimension / 2f + 1f

    for (step in 1..peak.toInt()) {
        // Distance from the edge at which the blurred shadow reaches this alpha step.
        val ratio = peak / (step - 0.5f) - 1f
        val grow = (sigma * ln(ratio) / LogisticSlope).coerceAtLeast(minGrow)
        val outline = shape.createOutline(
            Size(size.width + 2f * grow, size.height + 2f * grow),
            layoutDirection,
            this,
        )
        translate(left = dx - grow, top = dy - grow) {
            drawOutline(outline = outline, color = layerColor)
        }
    }
}

/** Alpha levels of an 8-bit color channel. */
private const val AlphaSteps = 255f

/** Slope of the logistic curve that approximates a Gaussian-blurred edge. */
private const val LogisticSlope = 1.702f
