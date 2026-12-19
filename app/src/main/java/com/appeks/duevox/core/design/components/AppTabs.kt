package com.appeks.duevox.core.design.components

import androidx.annotation.DrawableRes
import androidx.compose.animation.core.FloatExponentialDecaySpec
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animate
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.layout.layout
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.LayoutDirection
import com.appeks.duevox.R
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppOpacity
import com.appeks.duevox.core.design.theme.AppShapes
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography
import com.appeks.duevox.core.design.theme.softShadow
import com.appeks.duevox.core.design.theme.tabEdgeFade
import com.appeks.duevox.core.design.theme.tabSelectedGradient
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

/**
 * Content of one tab.
 *
 * @param icon optional icon. It is shown only while the tab is selected (see [AppTabs]), tinted
 * with the content color of the tab.
 */
@Immutable
data class AppTabItem(
    val text: String,
    @DrawableRes val icon: Int? = null,
)

/** Fill of the unselected tabs. */
enum class AppTabsBackground {
    /** `contentPrimary` at [AppOpacity.TabsGroupFill] over the page background. */
    Tinted,

    /** The `surface` (white card) color. */
    Surface,
}

/**
 * Tabs: a scrolling strip of options where exactly one is selected. Stateless: the caller owns
 * [selectedIndex] and updates it from [onSelectedIndexChange].
 *
 * The items are not tappable. The selection changes only by scrolling.
 *
 * Look:
 * - The unselected tabs are glued together in one strip ([unselectedBackground] fill, full
 *   pill, soft shadow). The selected tab is a separate piece on top of it with a left-to-right
 *   gradient from `brandAccent` to `brandPrimary` and `onBrand` text and icon.
 * - Only the selected piece shows an icon (and only when [showSelectedIcon] is true).
 *   Unselected tabs are text only.
 * - Height 35dp. The texts of neighbouring tabs are 20dp apart (10dp padding on each side).
 *   The selected piece has more room: [AppDimensions.TabSelectedHorizontalPadding] on each
 *   side of its content.
 * - Text is `setItemSubtitle`; unselected content is `contentPrimary`.
 *
 * Behaviour:
 * - The strip is as wide as its tabs, or the available width when the tabs are wider. It starts
 *   at the start edge.
 * - A normal drag or fling scrolls it. The selected piece tries to stay in the middle: on the
 *   first scroll from the first tab it slides toward the middle, then it stays there while the
 *   tabs move under it, and the tab that reaches it becomes selected
 *   ([onSelectedIndexChange] is called while scrolling). At the end of the scroll it moves on
 *   toward the last tab, so the first and the last tabs are selected by scrolling to the end.
 *   A scroll always settles with a tab selected.
 * - When all tabs fit, nothing moves under the piece; the piece itself follows the drag from
 *   tab to tab.
 * - Small chevrons fade in at an edge while more tabs are hidden behind it; they are only a
 *   hint and cannot be pressed.
 *
 * @param items the tabs, in logical order. Must not be empty.
 * @param selectedIndex index of the selected tab, in [items]. The caller must store the value
 * it gets from [onSelectedIndexChange]; the strip shows the tab it has scrolled to.
 * @param unselectedBackground fill of the unselected tabs (and of the strip).
 * @param showSelectedIcon whether the selected piece shows its icon.
 */
@Composable
fun AppTabs(
    items: List<AppTabItem>,
    selectedIndex: Int,
    onSelectedIndexChange: (Int) -> Unit,
    modifier: Modifier = Modifier,
    unselectedBackground: AppTabsBackground = AppTabsBackground.Tinted,
    showSelectedIcon: Boolean = true,
) {
    require(items.isNotEmpty()) { "items must not be empty" }
    require(selectedIndex in items.indices) {
        "selectedIndex $selectedIndex is out of range 0..${items.lastIndex}"
    }
    val density = LocalDensity.current
    val textMeasurer = rememberTextMeasurer()
    // The same style the tab text is drawn with, so the measured widths match the layout.
    val textStyle = LocalTextStyle.current.merge(MaterialTheme.appTypography.setItemSubtitle)

    // Width of every tab when unselected: its text plus the padding on both sides.
    val tabWidths = remember(items, textStyle, density) {
        val padding = with(density) { AppDimensions.TabHorizontalPadding.roundToPx() } * 2
        items.map { item ->
            textMeasurer.measure(
                text = item.text,
                style = textStyle,
                overflow = TextOverflow.Clip,
                softWrap = false,
                maxLines = 1,
            ).size.width + padding
        }
    }
    // Extra room a tab needs while it is selected: the wider padding on both sides of its
    // content, plus its icon and the gap after it.
    val extraWidths = remember(items, showSelectedIcon, density) {
        val iconRoom = with(density) {
            AppDimensions.TabIconSize.roundToPx() + AppDimensions.TabContentSpacing.roundToPx()
        }
        val selectedPadding = with(density) {
            (AppDimensions.TabSelectedHorizontalPadding - AppDimensions.TabHorizontalPadding)
                .roundToPx()
        } * 2
        items.map { item ->
            selectedPadding + if (showSelectedIcon && item.icon != null) iconRoom else 0
        }
    }

    BoxWithConstraints(modifier = modifier.fillMaxWidth()) {
        val availableWidth = if (constraints.hasBoundedWidth) constraints.maxWidth else Int.MAX_VALUE
        // Worst case for any selection (the widest icon room), so the strip never changes its
        // width just because another tab is selected.
        val contentWidth = tabWidths.sum() + (extraWidths.maxOrNull() ?: 0)
        TabsScrolling(
            items = items,
            selectedIndex = selectedIndex,
            onSelectedIndexChange = onSelectedIndexChange,
            background = unselectedBackground,
            showSelectedIcon = showSelectedIcon,
            tabWidths = tabWidths,
            extraWidths = extraWidths,
            viewportWidth = minOf(contentWidth, availableWidth),
        )
    }
}

/**
 * One strip whose tabs scroll under the selected piece, [viewportWidth] px wide.
 *
 * The only state is [position], the fractional index of the tab under the selected piece (see
 * [TabsFocusLayout]). A drag changes it directly, a release settles it on a whole tab, and a
 * new [selectedIndex] from outside animates it to that tab. It is read only while measuring
 * and drawing, so scrolling does not recompose.
 */
@Composable
private fun TabsScrolling(
    items: List<AppTabItem>,
    selectedIndex: Int,
    onSelectedIndexChange: (Int) -> Unit,
    background: AppTabsBackground,
    showSelectedIcon: Boolean,
    tabWidths: List<Int>,
    extraWidths: List<Int>,
    viewportWidth: Int,
) {
    val colors = MaterialTheme.appColors
    val layoutDirection = LocalLayoutDirection.current
    val rtl = layoutDirection == LayoutDirection.Rtl
    val shape = AppShapes.Tab
    val fill = background.fillColor()
    val arrowWidth = with(LocalDensity.current) { AppDimensions.TabArrowSize.toPx() }

    val lastIndex = items.lastIndex
    val focus = remember(tabWidths, extraWidths, viewportWidth) {
        TabsFocusLayout(tabWidths, extraWidths, viewportWidth)
    }
    val position = remember { mutableFloatStateOf(selectedIndex.toFloat()) }
    val motion = remember { TabsMotion(emitted = selectedIndex) }
    val scope = rememberCoroutineScope()
    val currentOnChange by rememberUpdatedState(onSelectedIndexChange)
    val decay = remember { FloatExponentialDecaySpec() }
    // The tab the selected piece is on now; changes only when the piece passes a tab's middle.
    val shownIndex by remember {
        derivedStateOf { position.floatValue.roundToInt().coerceIn(0, lastIndex) }
    }

    fun commit(index: Int) {
        if (index != motion.emitted) {
            motion.emitted = index
            currentOnChange(index)
        }
    }

    /** Moves the position to [target]. [notify] reports the tabs passed on the way (a scroll). */
    fun animateTo(target: Int, velocity: Float, notify: Boolean) {
        motion.job?.cancel()
        motion.job = scope.launch {
            animate(
                initialValue = position.floatValue,
                targetValue = target.toFloat(),
                initialVelocity = velocity,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioNoBouncy,
                    stiffness = Spring.StiffnessMediumLow,
                ),
            ) { value, _ ->
                position.floatValue = value
                if (notify) commit(value.roundToInt().coerceIn(0, lastIndex))
            }
            if (notify) commit(target)
        }
    }

    // A selection that came from outside (not from this strip): move the strip to it.
    LaunchedEffect(selectedIndex) {
        val busy = motion.dragging || motion.job?.isActive == true
        if (!busy && position.floatValue.roundToInt() != selectedIndex) {
            motion.emitted = selectedIndex
            animateTo(selectedIndex, velocity = 0f, notify = false)
        }
    }

    val dragState = rememberDraggableState { delta ->
        val logicalDelta = if (rtl) -delta else delta
        val pitch = focus.pitch(position.floatValue)
        position.floatValue =
            (position.floatValue - logicalDelta / pitch).coerceIn(0f, lastIndex.toFloat())
        commit(position.floatValue.roundToInt().coerceIn(0, lastIndex))
    }

    val viewportWidthDp = with(LocalDensity.current) { viewportWidth.toDp() }
    Box(
        modifier = Modifier
            .width(viewportWidthDp)
            .height(AppDimensions.TabHeight)
            .draggable(
                state = dragState,
                orientation = Orientation.Horizontal,
                onDragStarted = {
                    motion.job?.cancel()
                    motion.dragging = true
                },
                onDragStopped = { velocity ->
                    motion.dragging = false
                    // A fling moves on by the decay distance, then settles on the nearest tab.
                    val pitch = focus.pitch(position.floatValue)
                    val positionVelocity = -(if (rtl) -velocity else velocity) / pitch
                    val projected = decay.getTargetValue(position.floatValue, positionVelocity)
                    animateTo(
                        target = projected.roundToInt().coerceIn(0, lastIndex),
                        velocity = positionVelocity,
                        notify = true,
                    )
                },
            ),
    ) {
        // The strip: shadow, clip and fill share one shape, so the shadow follows the outline.
        Box(
            modifier = Modifier
                .matchParentSize()
                .softShadow(shape, colors.contentPrimary)
                .clip(shape)
                .background(fill),
        ) {
            TabsScrollingItems(
                items = items,
                tabWidths = tabWidths,
                focus = focus,
                position = { position.floatValue },
                shownIndex = shownIndex,
            )
            TabsEdgeHint(
                atStart = true,
                fill = fill,
                visibility = { focus.frame(position.floatValue).scroll / arrowWidth },
                modifier = Modifier.align(Alignment.CenterStart),
            )
            TabsEdgeHint(
                atStart = false,
                fill = fill,
                visibility = {
                    val frame = focus.frame(position.floatValue)
                    (frame.maxScroll - frame.scroll) / arrowWidth
                },
                modifier = Modifier.align(Alignment.CenterEnd),
            )
        }
        // Not inside the clip above, so its own shadow is not cut off.
        TabsFocusPiece(
            item = items[shownIndex],
            showIcon = showSelectedIcon,
            focus = focus,
            position = { position.floatValue },
        )
    }
}

/** Mutable bookkeeping of [TabsScrolling] that must not trigger recomposition. */
private class TabsMotion(var emitted: Int) {
    var job: Job? = null
    var dragging: Boolean = false
}

/**
 * The tabs of the scrolling strip, each centered in its room and moved by the scroll. The room
 * of the tab under the selected piece is wider, so the piece never covers a neighbour's text.
 */
@Composable
private fun TabsScrollingItems(
    items: List<AppTabItem>,
    tabWidths: List<Int>,
    focus: TabsFocusLayout,
    position: () -> Float,
    shownIndex: Int,
) {
    Layout(
        content = {
            items.forEachIndexed { index, item ->
                TabContent(item = item, selected = index == shownIndex)
            }
        },
        modifier = Modifier
            .fillMaxSize()
            .selectableGroup(),
    ) { measurables, constraints ->
        val frame = focus.frame(position())
        val rtl = layoutDirection == LayoutDirection.Rtl
        val placeables = measurables.mapIndexed { index, measurable ->
            measurable.measure(Constraints.fixed(tabWidths[index], constraints.maxHeight))
        }
        layout(constraints.maxWidth, constraints.maxHeight) {
            placeables.forEachIndexed { index, placeable ->
                val room = frame.slotLefts[index + 1] - frame.slotLefts[index]
                val start = frame.slotLefts[index] - frame.scroll + (room - placeable.width) / 2f
                val x = if (rtl) constraints.maxWidth - start - placeable.width else start
                placeable.place(x.roundToInt(), 0)
            }
        }
    }
}

/** The selected piece of the scrolling strip: gradient pill that shows the tab it is on. */
@Composable
private fun TabsFocusPiece(
    item: AppTabItem,
    showIcon: Boolean,
    focus: TabsFocusLayout,
    position: () -> Float,
) {
    val colors = MaterialTheme.appColors
    val shape = AppShapes.Tab
    Box(
        modifier = Modifier
            // Size and place the piece for the current position, while measuring.
            .layout { measurable, constraints ->
                val frame = focus.frame(position())
                val width = frame.focusWidth.roundToInt()
                val placeable = measurable.measure(Constraints.fixed(width, constraints.maxHeight))
                val rtl = layoutDirection == LayoutDirection.Rtl
                val x = if (rtl) constraints.maxWidth - frame.focusLeft - width else frame.focusLeft
                layout(constraints.maxWidth, constraints.maxHeight) {
                    placeable.place(x.roundToInt(), 0)
                }
            }
            .softShadow(shape, colors.contentPrimary)
            .clip(shape)
            .background(colors.tabSelectedGradient),
        contentAlignment = Alignment.Center,
    ) {
        Row(
            // The piece can be briefly narrower than its content while it moves between two
            // tabs; the content keeps its size and the pill clips it.
            modifier = Modifier.wrapContentWidth(Alignment.CenterHorizontally, unbounded = true),
            horizontalArrangement = Arrangement.spacedBy(AppDimensions.TabContentSpacing),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (showIcon && item.icon != null) {
                Icon(
                    painter = painterResource(item.icon),
                    // Decorative: the text next to it names the tab.
                    contentDescription = null,
                    tint = colors.onBrand,
                    modifier = Modifier.size(AppDimensions.TabIconSize),
                )
            }
            Text(
                text = item.text,
                style = MaterialTheme.appTypography.setItemSubtitle,
                color = colors.onBrand,
                maxLines = 1,
                softWrap = false,
            )
        }
    }
}

/**
 * Hint at an edge of the scrolling strip that more tabs are hidden behind it. Purely visual:
 * it fades in with [visibility] (0 to 1), has no semantics and cannot be pressed.
 */
@Composable
private fun TabsEdgeHint(
    atStart: Boolean,
    fill: Color,
    visibility: () -> Float,
    modifier: Modifier = Modifier,
) {
    val layoutDirection = LocalLayoutDirection.current
    // The icon points right; it is flipped on the left edge of the screen.
    val onLeft = atStart == (layoutDirection == LayoutDirection.Ltr)
    Box(
        modifier = modifier
            .width(AppDimensions.TabArrowSize)
            .fillMaxHeight()
            .graphicsLayer { alpha = visibility().coerceIn(0f, 1f) }
            .background(tabEdgeFade(fill, atStart, layoutDirection))
            .clearAndSetSemantics { },
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_chevron_right),
            contentDescription = null,
            tint = MaterialTheme.appColors.brandPrimary,
            modifier = Modifier
                .size(AppDimensions.TabArrowIconSize)
                .graphicsLayer { scaleX = if (onLeft) -1f else 1f },
        )
    }
}

/**
 * Text of one tab inside the strip. Not clickable: the selection follows the scroll. [selected]
 * is only for accessibility, the selected piece itself is drawn by [TabsFocusPiece].
 */
@Composable
private fun TabContent(
    item: AppTabItem,
    selected: Boolean,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .height(AppDimensions.TabHeight)
            .semantics {
                role = Role.Tab
                this.selected = selected
            }
            .padding(horizontal = AppDimensions.TabHorizontalPadding),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = item.text,
            style = MaterialTheme.appTypography.setItemSubtitle,
            color = MaterialTheme.appColors.contentPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

/**
 * Fill of the unselected tabs as one opaque color. It must be opaque: the soft shadow is drawn
 * behind the piece and would show through a translucent tint.
 */
@Composable
private fun AppTabsBackground.fillColor(): Color {
    val colors = MaterialTheme.appColors
    return when (this) {
        AppTabsBackground.Tinted ->
            colors.contentPrimary.copy(alpha = AppOpacity.TabsGroupFill)
                .compositeOver(colors.backgroundPrimary)
        AppTabsBackground.Surface -> colors.surface
    }
}