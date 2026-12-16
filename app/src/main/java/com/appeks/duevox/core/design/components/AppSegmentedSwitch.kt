package com.appeks.duevox.core.design.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.util.lerp
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppOpacity
import com.appeks.duevox.core.design.theme.AppShapes
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography
import com.appeks.duevox.core.design.theme.segmentedSwitchGradient
import com.appeks.duevox.core.design.theme.softShadow

/**
 * Segmented switch: a 140dp x 35dp pill that switches between two options (for example
 * Month / Timeline). It is stateless: the caller owns [selectedIndex] and updates it from
 * [onSelectedIndexChange].
 *
 * - Track: `contentPrimary` at [AppOpacity.SegmentedSwitchTrack] over `backgroundPrimary`, a
 *   1dp `border` stroke inside the edge and the shared soft shadow ([softShadow]).
 * - Selected option: a pill that hugs its text (text width plus
 *   [AppDimensions.SegmentedSwitchPillHorizontalPadding] on each side), with a gradient from
 *   `brandSecondary` (top-left) to `brandPrimary` (bottom-right) and `onBrand` text. The two
 *   options therefore have different widths: the unselected one takes the rest of the track
 *   and its text is centered in that space. The pill slides and resizes when the selection
 *   changes, and mirrors in RTL.
 * - Unselected option: `contentPrimary` text.
 *
 * Labels use `buttonLabel`. Each option is exposed to screen readers as a selectable tab. There
 * is no ripple: the moving pill and the text color are the press feedback.
 *
 * @param startText label of the first option (index 0).
 * @param endText label of the second option (index 1).
 * @param selectedIndex 0 or 1.
 */
@Composable
fun AppSegmentedSwitch(
    startText: String,
    endText: String,
    selectedIndex: Int,
    onSelectedIndexChange: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    require(selectedIndex in 0..1) { "selectedIndex must be 0 or 1, was $selectedIndex" }
    val colors = MaterialTheme.appColors
    val shape = AppShapes.SegmentedSwitch
    // 0f = first option selected, 1f = second option selected; animated in between.
    val selection by animateFloatAsState(
        targetValue = selectedIndex.toFloat(),
        label = "segmentedSwitchSelection",
    )

    Box(
        modifier = modifier
            .size(AppDimensions.SegmentedSwitchWidth, AppDimensions.SegmentedSwitchHeight)
            .softShadow(shape, colors.contentPrimary)
            .clip(shape)
            // Opaque base first: the shadow must not show through the translucent track.
            .background(colors.backgroundPrimary)
            .background(colors.contentPrimary.copy(alpha = AppOpacity.SegmentedSwitchTrack))
            // Modifier.border draws inside the shape bounds; the content sits inside the stroke.
            .border(AppDimensions.SegmentedSwitchBorderWidth, colors.border, shape)
            .padding(AppDimensions.SegmentedSwitchBorderWidth)
            .selectableGroup(),
    ) {
        SegmentedSwitchLayout(selection = selection) {
            Box(Modifier.background(colors.segmentedSwitchGradient, shape))
            SegmentedSwitchOption(
                text = startText,
                selected = selectedIndex == 0,
                onClick = { onSelectedIndexChange(0) },
            )
            SegmentedSwitchOption(
                text = endText,
                selected = selectedIndex == 1,
                onClick = { onSelectedIndexChange(1) },
            )
        }
    }
}

/**
 * Lays out exactly three children: the selected pill, the start option and the end option.
 *
 * The pill is as wide as the selected option's text plus its horizontal padding. The selected
 * option fills the pill and the other option fills the rest of the width. [selection] blends
 * between the two arrangements (0f: start selected, 1f: end selected). Positions use
 * `placeRelative`, so the whole layout mirrors in RTL.
 */
@Composable
private fun SegmentedSwitchLayout(
    selection: Float,
    content: @Composable () -> Unit,
) {
    Layout(content = content) { measurables, constraints ->
        val (pill, start, end) = measurables
        val width = constraints.maxWidth
        val height = constraints.maxHeight
        val padding = AppDimensions.SegmentedSwitchPillHorizontalPadding.roundToPx() * 2

        val startPillWidth = (start.maxIntrinsicWidth(height) + padding).coerceAtMost(width)
        val endPillWidth = (end.maxIntrinsicWidth(height) + padding).coerceAtMost(width)

        val pillWidth = lerp(startPillWidth, endPillWidth, selection)
        val pillX = lerp(0, width - endPillWidth, selection)
        val startWidth = lerp(startPillWidth, width - endPillWidth, selection)
        val endWidth = width - startWidth

        val pillPlaceable = pill.measure(Constraints.fixed(pillWidth, height))
        val startPlaceable = start.measure(Constraints.fixed(startWidth, height))
        val endPlaceable = end.measure(Constraints.fixed(endWidth, height))

        layout(width, height) {
            pillPlaceable.placeRelative(pillX, 0)
            startPlaceable.placeRelative(0, 0)
            endPlaceable.placeRelative(startWidth, 0)
        }
    }
}

@Composable
private fun SegmentedSwitchOption(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
) {
    val colors = MaterialTheme.appColors
    val textColor by animateColorAsState(
        targetValue = if (selected) colors.onBrand else colors.contentPrimary,
        label = "segmentedSwitchTextColor",
    )

    Box(
        modifier = Modifier.selectable(
            selected = selected,
            onClick = onClick,
            role = Role.Tab,
            interactionSource = remember { MutableInteractionSource() },
            indication = null,
        ),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = text,
            style = MaterialTheme.appTypography.buttonLabel,
            color = textColor,
            textAlign = TextAlign.Center,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}
