package com.appeks.duevox.core.design.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppOpacity
import com.appeks.duevox.core.design.theme.AppShapes
import com.appeks.duevox.core.design.theme.appColors

/**
 * Toggle: an on/off switch of 35dp x 20dp with a white 15dp thumb. It is stateless: the
 * caller owns [checked] and updates it from [onCheckedChange].
 *
 * - Active: a `brandPrimary` track, the thumb at the start edge.
 * - Inactive: a `contentPrimary` track at [AppOpacity.ToggleInactiveTrack], the thumb at the
 *   end edge.
 *
 * The track color fades and the thumb slides when [checked] changes. The thumb position
 * follows the layout direction, so it mirrors in RTL. There is no ripple: the track and
 * thumb animation is the press feedback.
 *
 * It is exposed to screen readers as a switch with its on/off state. It carries no label:
 * put it in a row with the text it controls and merge the semantics of the row. The touch
 * target is at least 48dp.
 */
@Composable
fun AppToggle(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.appColors
    val trackColor by animateColorAsState(
        targetValue = if (checked) {
            colors.brandPrimary
        } else {
            colors.contentPrimary.copy(alpha = AppOpacity.ToggleInactiveTrack)
        },
        label = "toggleTrackColor",
    )
    // Thumb position measured from the start edge of the track.
    val thumbStart by animateDpAsState(
        targetValue = if (checked) {
            AppDimensions.ToggleThumbInset
        } else {
            AppDimensions.ToggleWidth - AppDimensions.ToggleThumbSize - AppDimensions.ToggleThumbInset
        },
        label = "toggleThumbOffset",
    )

    Box(
        modifier = modifier
            .minimumInteractiveComponentSize()
            .toggleable(
                value = checked,
                onValueChange = onCheckedChange,
                role = Role.Switch,
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Box(
            modifier = Modifier
                .size(AppDimensions.ToggleWidth, AppDimensions.ToggleHeight)
                .clip(AppShapes.Toggle)
                .background(trackColor),
            contentAlignment = Alignment.CenterStart,
        ) {
            Box(
                modifier = Modifier
                    .offset(x = thumbStart)
                    .size(AppDimensions.ToggleThumbSize)
                    .background(colors.onBrand, AppShapes.Toggle),
            )
        }
    }
}