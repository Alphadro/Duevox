package com.appeks.duevox.features.calendar.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import com.appeks.duevox.R
import com.appeks.duevox.core.design.components.AppSwipeActionType
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppOpacity
import com.appeks.duevox.core.design.theme.AppShapes
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography
import com.appeks.duevox.features.calendar.TimelineDay
import com.appeks.duevox.features.calendar.TimelineDayStatus
import com.appeks.duevox.features.home.components.HomeTransactionCards
import java.time.format.DateTimeFormatter
import java.util.Locale

// Three-letter month and the day: "Jun 15". Fixed to English because the app is English-only
// in this release.
private val DayHeaderFormatter: DateTimeFormatter =
    DateTimeFormatter.ofPattern("MMM d", Locale.ENGLISH)

/**
 * One day of the Calendar timeline: a dot and a heading such as "Jun 15 • Overdue", and under
 * them the transaction cards of that day with a continuous vertical line beside them.
 *
 * - **Dot:** [AppDimensions.TimelineDotSize] at the start. `error` for an overdue day,
 *   `brandPrimary` for today and for upcoming days.
 * - **Heading:** `spendingItemTitle` in `contentPrimary`, [AppSpacing.Xs] after the dot. The row
 *   is announced as one heading. The first card is [AppDimensions.TimelineHeaderCardsGap] under it.
 * - **Line:** [AppDimensions.TimelineLineWidth] wide, `contentPrimary` at
 *   [AppOpacity.TimelineLine]. It runs under the dot, from the bottom of the heading to the
 *   bottom of the last card, and is centered on the dot.
 * - **Cards:** the Home transaction cards ([HomeTransactionCards]), lined up with the heading
 *   text and [AppDimensions.TransactionCardSpacing] apart. Each card is dragged toward the
 *   start edge to reveal Pay and Cancel. A dragged card is cut at the start edge of the card
 *   area, so it never slides over the line.
 *
 * The line and the dot are decorative; the heading carries the meaning.
 *
 * TODO: the cards and the Pay and Cancel actions have no destination in the agreed scope yet.
 */
@Composable
fun TimelineDaySection(
    day: TimelineDay,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.appColors
    val dotColor = when (day.status) {
        TimelineDayStatus.Overdue -> colors.error
        TimelineDayStatus.Today, TimelineDayStatus.Upcoming -> colors.brandPrimary
    }
    val lineColor = colors.contentPrimary.copy(alpha = AppOpacity.TimelineLine)
    val headerText = stringResource(
        R.string.calendar_timeline_day_header,
        remember(day.date) { DayHeaderFormatter.format(day.date) },
        stringResource(day.status.label),
    )

    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.semantics(mergeDescendants = true) { heading() },
            horizontalArrangement = Arrangement.spacedBy(AppSpacing.Xs),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            TimelineDot(dotColor)
            Text(
                text = headerText,
                style = MaterialTheme.appTypography.spendingItemTitle,
                color = colors.contentPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
        if (day.transactions.isNotEmpty()) {
            HomeTransactionCards(
                transactions = day.transactions,
                swipeActionTypes = listOf(AppSwipeActionType.Pay, AppSwipeActionType.Cancel),
                modifier = Modifier
                    .padding(top = AppDimensions.TimelineHeaderCardsGap)
                    .timelineLine(lineColor)
                    .padding(start = AppDimensions.TimelineDotSize + AppSpacing.Xs)
                    .clipDraggedCards(),
            )
        }
    }
}

/** The dot of a day: a filled circle in [color]. Decorative. */
@Composable
private fun TimelineDot(color: Color) {
    Box(
        modifier = Modifier
            .size(AppDimensions.TimelineDotSize)
            .background(color, AppShapes.Badge),
    )
}

/**
 * Draws the timeline line behind the content: centered on the dot (which is the same width as
 * the space before the content), from [AppDimensions.TimelineHeaderCardsGap] above the content
 * (the bottom of the heading) down to its bottom. It mirrors in RTL.
 */
@Composable
private fun Modifier.timelineLine(color: Color): Modifier {
    val density = LocalDensity.current
    val dotCenter = with(density) { (AppDimensions.TimelineDotSize / 2).toPx() }
    val top = with(density) { -AppDimensions.TimelineHeaderCardsGap.toPx() }
    val width = with(density) { AppDimensions.TimelineLineWidth.toPx() }
    return drawBehind {
        val x = if (layoutDirection == LayoutDirection.Ltr) dotCenter else size.width - dotCenter
        drawLine(
            color = color,
            start = Offset(x, top),
            end = Offset(x, size.height),
            strokeWidth = width,
        )
    }
}

/**
 * Cuts what is drawn at the start edge of the card area (a little beyond it), so a card dragged
 * toward the start edge disappears there. The other sides get room for the soft shadow of the
 * cards, which is drawn outside their bounds.
 */
private fun Modifier.clipDraggedCards(): Modifier = drawWithContent {
    val startAllowance = AppSpacing.Xxs.toPx()
    val shadowRoom = (AppDimensions.SoftShadowAmbientBlur * 2).toPx()
    val ltr = layoutDirection == LayoutDirection.Ltr
    clipRect(
        left = if (ltr) -startAllowance else -shadowRoom,
        top = -shadowRoom,
        right = if (ltr) size.width + shadowRoom else size.width + startAllowance,
        bottom = size.height + shadowRoom,
    ) {
        this@drawWithContent.drawContent()
    }
}