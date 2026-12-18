package com.appeks.duevox.core.design.components

import androidx.compose.animation.core.animate
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.CustomAccessibilityAction
import androidx.compose.ui.semantics.customActions
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.LayoutDirection
import com.appeks.duevox.core.design.theme.AppDimensions
import kotlin.math.abs
import kotlin.math.roundToInt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

/** One button revealed by [AppSwipeableCard]: its [type] (label, icon, fill) and its click callback. */
data class AppSwipeAction(
    val type: AppSwipeActionType,
    val onClick: () -> Unit,
)

/**
 * State of an [AppSwipeableCard]: how far the card is dragged and whether it rests open.
 * Create it with [rememberAppSwipeRevealState]. A parent that needs to close a card from the
 * outside (for example when another card opens) keeps the state and calls [close].
 */
@Stable
class AppSwipeRevealState internal constructor(
    initiallyOpen: Boolean,
    private val scope: CoroutineScope,
) {
    /** True while the card rests open or is animating toward open. */
    var isOpen by mutableStateOf(initiallyOpen)
        private set

    /** Distance the card is moved toward the start edge, from 0 (closed) to the buttons' width. */
    internal var offsetPx by mutableFloatStateOf(0f)
        private set

    private var revealPx = 0f
    private var animationJob: Job? = null

    /** Opens the card with an animation. */
    fun open() = animateTo(revealPx)

    /** Closes the card with an animation. */
    fun close() = animateTo(0f)

    internal fun updateReveal(newRevealPx: Float) {
        revealPx = newRevealPx
        if (animationJob?.isActive == true) return
        // Keeps a resting card in place when the buttons change; also opens an initially open card.
        offsetPx = if (isOpen) newRevealPx else offsetPx.coerceIn(0f, newRevealPx)
    }

    internal fun dragBy(delta: Float) {
        animationJob?.cancel()
        offsetPx = (offsetPx + delta).coerceIn(0f, revealPx)
    }

    /** Settles after a drag. [velocity] is positive when the card moves toward open. */
    internal fun settle(velocity: Float) {
        val shouldOpen = if (abs(velocity) > FlingVelocity) {
            velocity > 0f
        } else {
            offsetPx > revealPx / 2f
        }
        animateTo(if (shouldOpen) revealPx else 0f, velocity)
    }

    private fun animateTo(target: Float, velocity: Float = 0f) {
        isOpen = target > 0f
        animationJob?.cancel()
        animationJob = scope.launch {
            animate(initialValue = offsetPx, targetValue = target, initialVelocity = velocity) { value, _ ->
                offsetPx = value
            }
        }
    }
}

/** Remembers an [AppSwipeRevealState]. [initiallyOpen] is for previews and tests. */
@Composable
fun rememberAppSwipeRevealState(initiallyOpen: Boolean = false): AppSwipeRevealState {
    val scope = rememberCoroutineScope()
    return remember { AppSwipeRevealState(initiallyOpen, scope) }
}

/**
 * A card that is dragged toward the start edge (left in LTR, right in RTL) to reveal action
 * buttons behind it.
 *
 * - **Buttons:** one [AppSwipeActionButton] per item of [actions], in the given order from the
 *   card toward the end edge. They are as tall as the [content] and [AppDimensions.SwipeActionSpacing]
 *   apart; the same gap separates the card from the first button.
 * - **Drag:** the card follows the finger and stops at the width of the buttons. When released it
 *   settles open or closed: by the fling direction, otherwise by which half it is in.
 * - **After a click:** the button's callback runs and the card closes.
 * - **Accessibility:** dragging is not required; every action is also exposed as a custom
 *   accessibility action.
 *
 * The buttons are composed only while the card is moved, so they never show at the card's
 * rounded corners when it rests closed.
 */
@Composable
fun AppSwipeableCard(
    actions: List<AppSwipeAction>,
    modifier: Modifier = Modifier,
    state: AppSwipeRevealState = rememberAppSwipeRevealState(),
    content: @Composable () -> Unit,
) {
    // +1 moves the card toward the left (LTR); -1 toward the right (RTL).
    val direction = if (LocalLayoutDirection.current == LayoutDirection.Ltr) 1f else -1f
    val revealPx = with(LocalDensity.current) {
        ((AppDimensions.SwipeActionWidth + AppDimensions.SwipeActionSpacing) * actions.size).toPx()
    }
    SideEffect { state.updateReveal(revealPx) }

    val labels = actions.map { stringResource(it.type.label) }
    Box(
        modifier = modifier
            .semantics {
                customActions = actions.mapIndexed { index, action ->
                    CustomAccessibilityAction(labels[index]) {
                        action.onClick()
                        true
                    }
                }
            }
            .draggable(
                orientation = Orientation.Horizontal,
                state = rememberDraggableState { delta -> state.dragBy(-direction * delta) },
                onDragStopped = { velocity -> state.settle(-direction * velocity) },
            ),
    ) {
        if (state.offsetPx > 0f) {
            Row(
                modifier = Modifier.matchParentSize(),
                horizontalArrangement = Arrangement.spacedBy(
                    AppDimensions.SwipeActionSpacing,
                    Alignment.End,
                ),
            ) {
                actions.forEach { action ->
                    AppSwipeActionButton(
                        type = action.type,
                        onClick = {
                            action.onClick()
                            state.close()
                        },
                        modifier = Modifier.fillMaxHeight(),
                    )
                }
            }
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .offset { IntOffset((-direction * state.offsetPx).roundToInt(), 0) },
        ) { content() }
    }
}

/**
 * Release speed, in px/s, above which a drag opens or closes the card by its direction alone,
 * whatever the distance moved.
 */
private const val FlingVelocity = 500f
