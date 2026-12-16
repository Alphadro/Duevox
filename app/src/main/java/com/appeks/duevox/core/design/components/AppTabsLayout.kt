package com.appeks.duevox.core.design.components

import kotlin.math.abs
import kotlin.math.floor
import kotlin.math.max
import kotlin.math.min

/**
 * Where everything is for one position of the scrolling tabs. All coordinates are logical
 * (measured from the start edge, in px), so the same numbers serve LTR and RTL.
 *
 * @param slotLefts start edge of the room of every tab in the scrolling content, plus the end
 * of the last one (so it has one more entry than there are tabs). A tab's room is its own width
 * plus the part of its icon room that the selected piece currently asks for.
 * @param scroll how far the content is moved toward the start edge.
 * @param maxScroll the largest useful [scroll].
 * @param focusCenter content position of the center of the selected piece.
 * @param focusWidth width of the selected piece.
 */
internal class TabsFrame(
    val slotLefts: FloatArray,
    val scroll: Float,
    val maxScroll: Float,
    val focusCenter: Float,
    val focusWidth: Float,
) {
    /** Start edge of the selected piece inside the viewport. */
    val focusLeft: Float get() = focusCenter - scroll - focusWidth / 2f
}

/**
 * Layout math of the scrolling [AppTabs], in pixels. Plain data, no Compose, so it can be unit
 * tested.
 *
 * The whole state is one number, the position `t`: the (fractional) index of the tab that holds
 * the selected piece. At a whole `t` the selected piece sits exactly on tab `t`; in between it
 * is moving from one tab to the next.
 *
 * The selected piece wants to be in the middle of the viewport. While the tabs are long enough
 * on both sides of it, it stays there and the content moves under it. Near the two ends of the
 * content it cannot be centered, so the content stays still and the piece itself moves toward
 * the end tab. That is why the first and the last tabs can only be selected by a tap.
 *
 * @param tabWidths width of every tab when it is not selected.
 * @param extraWidths extra room of tab i while it holds the selected piece (its icon and the
 * gap after it), 0 for a tab without an icon.
 * @param viewportWidth width of the strip.
 */
internal class TabsFocusLayout(
    private val tabWidths: List<Int>,
    private val extraWidths: List<Int>,
    private val viewportWidth: Int,
) {
    val lastIndex: Int = tabWidths.lastIndex

    /** The layout for position [position] (clamped to the tabs). */
    fun frame(position: Float): TabsFrame {
        val t = position.coerceIn(0f, lastIndex.toFloat())
        val lower = min(floor(t).toInt(), lastIndex)
        val upper = min(lower + 1, lastIndex)
        val fraction = t - lower

        val lefts = FloatArray(tabWidths.size + 1)
        for (i in tabWidths.indices) {
            // A tab grows by its icon room while the selected piece is on it, and the growth
            // fades linearly as the piece moves away, so nothing jumps between two positions.
            val share = (1f - abs(t - i)).coerceAtLeast(0f)
            lefts[i + 1] = lefts[i] + tabWidths[i] + extraWidths[i] * share
        }
        val focusLeft = lerp(lefts[lower], lefts[upper], fraction)
        val focusRight = lerp(lefts[lower + 1], lefts[upper + 1], fraction)
        val center = (focusLeft + focusRight) / 2f
        val maxScroll = max(0f, lefts[tabWidths.size] - viewportWidth)
        return TabsFrame(
            slotLefts = lefts,
            scroll = (center - viewportWidth / 2f).coerceIn(0f, maxScroll),
            maxScroll = maxScroll,
            focusCenter = center,
            focusWidth = focusRight - focusLeft,
        )
    }

    /**
     * How many px the selected piece travels over the content (in the middle: how far the
     * content moves) for one whole step of the position. A drag of d px changes the position by
     * d / pitch, so the content follows the finger.
     */
    fun pitch(position: Float): Float {
        val from = (position - PitchProbe).coerceAtLeast(0f)
        val to = (position + PitchProbe).coerceAtMost(lastIndex.toFloat())
        if (to - from < MinProbeSpan) return 1f
        val travelled = frame(to).focusCenter - frame(from).focusCenter
        return (travelled / (to - from)).coerceAtLeast(1f)
    }

    private fun lerp(from: Float, to: Float, fraction: Float): Float = from + (to - from) * fraction

    private companion object {
        /** Half of the step of the position used to measure the pitch. */
        const val PitchProbe = 0.05f

        /** Below this span (only a single tab) there is nothing to measure. */
        const val MinProbeSpan = 0.001f
    }
}