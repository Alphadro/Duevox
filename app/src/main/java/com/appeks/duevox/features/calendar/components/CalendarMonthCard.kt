package com.appeks.duevox.features.calendar.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import com.appeks.duevox.core.design.components.AppCalendar
import com.appeks.duevox.core.design.components.CalendarSelection
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppShapes
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.SpendingCategory
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.categoryColor
import com.appeks.duevox.core.design.theme.softShadow
import java.time.LocalDate
import java.time.YearMonth

/**
 * Month card (Calendar): the [AppCalendar] inside a card, with one selected day and a colored
 * dot under every day that has payments.
 *
 * - **Card:** [AppDimensions.CalendarCardHeight] tall (a minimum: a month that spans six weeks
 *   makes the card taller instead of clipping its last week), [AppShapes.Card] corners, the
 *   shared soft shadow, `backgroundPrimary` fill and the thin `border`, the same surface as the
 *   providers card. The inner margin is [AppSpacing.Sm] at the sides and [AppSpacing.Xs] above
 *   and below, which makes a five-week month exactly 312dp tall.
 * - **Markers:** the categories of a day become dots in their category colors
 *   (`categoryColor`); the calendar shows at most three per day.
 *
 * Stateless: the caller owns the shown [month] and the [selectedDate].
 *
 * @param dayCategories categories that have payments, per day; days without an entry show no dots.
 */
@Composable
fun CalendarMonthCard(
    month: YearMonth,
    onMonthChange: (YearMonth) -> Unit,
    selectedDate: LocalDate?,
    onDayClick: (LocalDate) -> Unit,
    dayCategories: Map<LocalDate, List<SpendingCategory>>,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.appColors
    val markers = remember(dayCategories, colors) {
        dayCategories.mapValues { (_, categories) -> categories.map { colors.categoryColor(it) } }
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .softShadow(AppShapes.Card, colors.contentPrimary)
            .clip(AppShapes.Card)
            .background(colors.backgroundPrimary)
            .border(AppDimensions.ChipBorderWidth, colors.border, AppShapes.Card)
            // The minimum height covers the margin below, so it is set before the padding.
            .heightIn(min = AppDimensions.CalendarCardHeight)
            // TODO(designer): the inner margin is estimated from the reference; confirm.
            .padding(horizontal = AppSpacing.Sm, vertical = AppSpacing.Xs),
    ) {
        AppCalendar(
            month = month,
            onMonthChange = onMonthChange,
            selection = CalendarSelection.Single(selectedDate),
            onDayClick = onDayClick,
            markers = markers,
        )
    }
}