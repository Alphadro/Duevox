package com.appeks.duevox.core.design.components

import androidx.annotation.DrawableRes
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.layout
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import com.appeks.duevox.R
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppOpacity
import com.appeks.duevox.core.design.theme.AppShapes
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.calendarDayGradient
import com.appeks.duevox.core.design.theme.softShadow
import kotlin.math.roundToInt

/**
 * One action of the menu of an [AppExpandableFab].
 *
 * @param icon drawable of the action, drawn at [AppDimensions.FabMenuIconSize] and tinted with
 * `brandPrimary`.
 * @param contentDescription what the action does, read by screen readers.
 */
class AppFabMenuItem(
    @DrawableRes val icon: Int,
    val contentDescription: String,
    val onClick: () -> Unit,
)

/**
 * Floating action button that opens a small menu of actions.
 *
 * - **Button:** a [AppDimensions.FabSize] circle with the calendar's selected-day gradient and an
 *   icon in `onBrand`: a plus while closed, a close cross while open. When the menu opens the
 *   whole circle turns half a turn to the left (counterclockwise; mirrored in RTL).
 * - **Menu:** opens at the same time toward the start side, **under** the button: the end of the
 *   pill is hidden behind the circle. Button and open menu together are
 *   [AppDimensions.FabExpandedWidth] wide. It is as tall as the button, with the page background
 *   (`backgroundPrimary`) and a full pill shape. It holds [items] with a vertical divider
 *   between them (`brandPrimary` at [AppOpacity.FabMenuDivider]).
 * - **Shadow:** both the circle and the menu use the shared soft shadow. The shadow of the circle
 *   stays still while the circle turns.
 *
 * The component is stateless: the screen owns [expanded] and decides what happens when an item is
 * tapped (usually it closes the menu). It does not draw a scrim and does not close itself.
 *
 * Place it with the screen's own alignment and margins; the component adds none. The shadow is
 * drawn outside the bounds, so do not clip the parent.
 *
 * @param expanded true while the menu is open.
 * @param onExpandedChange called with the new state when the button is tapped.
 * @param items the actions of the menu, in start-to-end order. Designed for two.
 */
@Composable
fun AppExpandableFab(
    expanded: Boolean,
    onExpandedChange: (Boolean) -> Unit,
    items: List<AppFabMenuItem>,
    modifier: Modifier = Modifier,
) {
    val isLtr = LocalLayoutDirection.current == LayoutDirection.Ltr
    // Counterclockwise is negative in Compose; in RTL the turn goes the other way round.
    val openRotation = if (isLtr) -OpenRotationDegrees else OpenRotationDegrees

    // One progress value drives the menu width, so it opens and closes together with the turn.
    val menuProgress by animateFloatAsState(
        targetValue = if (expanded) 1f else 0f,
        animationSpec = tween(AnimationMillis),
        label = "fabMenuProgress",
    )
    val rotation by animateFloatAsState(
        targetValue = if (expanded) openRotation else 0f,
        animationSpec = tween(AnimationMillis),
        label = "fabRotation",
    )

    // Both children sit at the end edge; the button is drawn last, so it covers the menu's end.
    Box(modifier = modifier, contentAlignment = Alignment.CenterEnd) {
        // Not composed while fully closed, so its actions cannot be reached or focused.
        if (menuProgress > 0f) {
            FabMenu(items = items, progress = menuProgress)
        }
        FabButton(
            expanded = expanded,
            rotation = rotation,
            onClick = { onExpandedChange(!expanded) },
        )
    }
}

@Composable
private fun FabButton(
    expanded: Boolean,
    rotation: Float,
    onClick: () -> Unit,
) {
    val colors = MaterialTheme.appColors

    Box(
        modifier = Modifier
            .size(AppDimensions.FabSize)
            // Before the turn, so the shadow offset does not turn with the circle.
            .softShadow(AppShapes.Fab, colors.contentPrimary)
            .graphicsLayer { rotationZ = rotation }
            .clip(AppShapes.Fab)
            .background(colors.calendarDayGradient)
            .clickable(role = Role.Button, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Crossfade(targetState = expanded, label = "fabIcon") { isExpanded ->
            Icon(
                painter = painterResource(
                R.drawable.ic_fab_add,
                ),
                contentDescription = stringResource(
                    if (isExpanded) R.string.fab_close_menu else R.string.fab_add_transaction,
                ),
                tint = colors.onBrand,
                modifier = Modifier.size(AppDimensions.FabIconSize),
            )
        }
    }
}

/**
 * The menu pill. Its width follows [progress] (0 to 1) and it grows from the button toward the
 * start side. The items always keep their full size; the pill clips them while it is narrow.
 * The pill is never narrower than the button, so its end under the button always has the full
 * round radius.
 * Its last button width is empty and stays under the button, so the round end of the pill is
 * never visible, and the items fill the space left of the button. The open pill is
 * [AppDimensions.FabExpandedWidth] wide.
 */
@Composable
private fun FabMenu(
    items: List<AppFabMenuItem>,
    progress: Float,
) {
    val colors = MaterialTheme.appColors

    Row(
        modifier = Modifier
            .height(AppDimensions.FabSize)
            // The shadow, clip and fill follow the animated width: they come before revealWidth.
            .softShadow(AppShapes.FabMenu, colors.contentPrimary)
            .clip(AppShapes.FabMenu)
            .background(colors.backgroundPrimary)
            .revealWidth(progress, minWidth = AppDimensions.FabSize)
            // Hidden under the button: the items end where the circle begins.
            .padding(end = AppDimensions.FabSize),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start,
    ) {
        items.forEachIndexed { index, item ->
            if (index > 0) {
                Box(
                    modifier = Modifier
                        .width(AppDimensions.FabMenuDividerWidth)
                        .height(AppDimensions.FabMenuDividerHeight)
                        .background(
                            colors.brandPrimary.copy(alpha = AppOpacity.FabMenuDivider),
                        ),
                )
            }
            Box(
                modifier = Modifier
                    .width(AppDimensions.FabMenuItemWidth)
                    .fillMaxHeight()
                    // No indication: the items show no ripple or hover/press feedback.
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        role = Role.Button,
                        onClick = item.onClick,
                    ),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    painter = painterResource(item.icon),
                    contentDescription = item.contentDescription,
                    tint = colors.brandPrimary,
                    modifier = Modifier.size(AppDimensions.FabMenuIconSize),
                )
            }
        }
    }
}

/**
 * Reports a width that grows from [minWidth] to the natural width as [progress] goes from 0 to 1,
 * and keeps the content stuck to the end edge, so the content is uncovered from the end side as
 * the width grows. `placeRelative` mirrors the position in RTL.
 *
 * The width never goes below [minWidth] (the button width): a narrower pill would lose its round
 * end (the corner radius follows the shortest side) and its square corners would stick out
 * around the button. At [minWidth] the end of the pill is exactly the circle of the button.
 */
private fun Modifier.revealWidth(progress: Float, minWidth: Dp): Modifier =
    layout { measurable, constraints ->
        val placeable = measurable.measure(constraints)
        val min = minOf(minWidth.roundToPx(), placeable.width)
        val width = (min + (placeable.width - min) * progress).roundToInt()
        layout(width, placeable.height) {
            placeable.placeRelative(width - placeable.width, 0)
        }
    }

/** Rotation of the button when the menu is open, in degrees: half a turn. */
private const val OpenRotationDegrees = 180f

/**
 * Duration of the open and close animation (turn and menu together), in milliseconds.
 * TODO(designer): not specified; confirm.
 */
private const val AnimationMillis = 300