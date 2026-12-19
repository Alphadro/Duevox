package com.appeks.duevox.features.calendar

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.appeks.duevox.R
import com.appeks.duevox.core.common.MainHeaderSampleData
import com.appeks.duevox.core.design.components.AppMainTopBar
import com.appeks.duevox.core.design.components.AppSegmentedSwitch
import com.appeks.duevox.core.design.components.AppTabItem
import com.appeks.duevox.core.design.components.AppTabs
import com.appeks.duevox.core.design.components.AppTabsBackground
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography
import com.appeks.duevox.features.calendar.components.CalendarMonthCard
import com.appeks.duevox.features.calendar.components.DueSummaryCard
import com.appeks.duevox.features.calendar.components.HeavyPaymentDaysCard
import com.appeks.duevox.features.calendar.components.TimelineDaySection
import com.appeks.duevox.features.calendar.components.SelectedDaySection
import java.time.YearMonth
import java.time.format.TextStyle
import java.util.Locale

/**
 * Calendar screen. It has the main header and the title row with the Month / Timeline switch.
 * Everything under the title row depends on the selected view:
 * - **Month:** the due summary card, the month card and the transactions of the selected day.
 * - **Timeline:** the heavy payment days card, the category tabs, the "Timeline & Heavy Days"
 *   title and the days of the month with their transactions.
 *
 * TODO: the rest of the Timeline view is not designed yet.
 */
@Composable
fun CalendarTabScreen(modifier: Modifier = Modifier) {
    var selectedViewIndex by rememberSaveable { mutableStateOf(0) }
    // Selected category tab of the Timeline view; 0 is All.
    var selectedTimelineTabIndex by rememberSaveable { mutableStateOf(0) }
    var month by rememberSaveable { mutableStateOf(YearMonth.from(CalendarSampleData.SelectedDate)) }
    var selectedDate by rememberSaveable { mutableStateOf(CalendarSampleData.SelectedDate) }
    val selectedDayTransactions = remember(selectedDate) {
        CalendarSampleData.transactionsOn(selectedDate)
    }
    val dueMonthName = remember {
        CalendarSampleData.DueMonth.getDisplayName(TextStyle.FULL, Locale.getDefault())
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            // Same margins as Home: the header chips already add a 48dp touch target.
            .padding(
                start = AppSpacing.Lg,
                end = AppSpacing.Lg,
                top = AppSpacing.Xs,
                bottom = AppSpacing.Lg,
            ),
    ) {
        AppMainTopBar(notificationCount = MainHeaderSampleData.NotificationCount)
        CalendarTitleRow(
            selectedViewIndex = selectedViewIndex,
            onSelectedViewIndexChange = { selectedViewIndex = it },
            // Same visible gap under the main header as every other main screen.
            modifier = Modifier.padding(top = AppDimensions.MainHeaderContentPadding),
        )
        if (selectedViewIndex == MonthViewIndex) {
            DueSummaryCard(
                title = stringResource(R.string.calendar_total_due, dueMonthName),
                amount = CalendarSampleData.TotalDue,
                summary = stringResource(
                    R.string.calendar_due_summary,
                    CalendarSampleData.RemainingCount,
                    CalendarSampleData.PaidCount,
                ),
                image = R.drawable.img_calendar_summary,
                modifier = Modifier.padding(top = CalendarSectionSpacing),
            )
            CalendarMonthCard(
                month = month,
                onMonthChange = { month = it },
                selectedDate = selectedDate,
                onDayClick = { selectedDate = it },
                dayCategories = CalendarSampleData.DayCategories,
                modifier = Modifier.padding(top = CalendarSectionSpacing),
            )
            SelectedDaySection(
                date = selectedDate,
                transactions = selectedDayTransactions,
                modifier = Modifier.padding(top = SelectedDaySpacing),
            )
        } else {
            CalendarTimelineSection(
                selectedTabIndex = selectedTimelineTabIndex,
                onSelectedTabIndexChange = { selectedTimelineTabIndex = it },
                modifier = Modifier.padding(top = CalendarSectionSpacing),
            )
        }
    }
}

/** Index of the Month view in the Month / Timeline switch; index 1 is the Timeline view. */
private const val MonthViewIndex = 0

/** Labels of the category tabs of the Timeline view, in order: All first, then the categories. */
private val TimelineTabLabels = listOf(
    R.string.calendar_timeline_tab_all,
    R.string.calendar_timeline_tab_entertainment,
    R.string.calendar_timeline_tab_utilities,
    R.string.calendar_timeline_tab_finance,
    R.string.calendar_timeline_tab_insurance,
    R.string.calendar_timeline_tab_health,
    R.string.calendar_timeline_tab_living,
)

/**
 * Content of the Timeline view, under the title row: the heavy payment days card, the category
 * tabs, the section title and one [TimelineDaySection] per day. The tabs change only by
 * scrolling, as [AppTabs] works.
 *
 * TODO: the heavy payment days card has no destination yet, and the tabs do not filter the
 *  days yet.
 */
@Composable
private fun CalendarTimelineSection(
    selectedTabIndex: Int,
    onSelectedTabIndexChange: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val tabItems = TimelineTabLabels.map { AppTabItem(text = stringResource(it)) }

    Column(modifier = modifier.fillMaxWidth()) {
        HeavyPaymentDaysCard(
            title = stringResource(R.string.calendar_heavy_payment_days_title),
            body = stringResource(R.string.calendar_heavy_payment_days_body),
            onClick = {},
        )
        AppTabs(
            items = tabItems,
            selectedIndex = selectedTabIndex,
            onSelectedIndexChange = onSelectedTabIndexChange,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = CalendarSectionSpacing),
            unselectedBackground = AppTabsBackground.Surface,
        )
        Text(
            text = stringResource(R.string.calendar_timeline_title),
            style = MaterialTheme.appTypography.screenTitle,
            color = MaterialTheme.appColors.contentPrimary,
            // Same visible gap above and below the title.
            modifier = Modifier
                .padding(vertical = CalendarSectionSpacing)
                .semantics { heading() },
        )
        Column(verticalArrangement = Arrangement.spacedBy(AppDimensions.TimelineDaysGap)) {
            CalendarSampleData.TimelineDays.forEach { day ->
                // The key keeps the swipe state of the cards with their day.
                key(day.date) { TimelineDaySection(day = day) }
            }
        }
    }
}

/**
 * Visible gap between the title row, the due summary card and the month card. Requested by the project owner as
 * 10dp, which is not on the [AppSpacing] scale; replace it with a token once the designer
 * confirms the value.
 */
private val CalendarSectionSpacing = 10.dp

/**
 * Visible gap between the month card and the selected day section. Requested by the project
 * owner as 22dp, which is not on the [AppSpacing] scale; replace it with a token once the
 * designer confirms the value.
 */
private val SelectedDaySpacing = 22.dp

/** Title of the screen at the start and the Month / Timeline switch at the end. */
@Composable
private fun CalendarTitleRow(
    selectedViewIndex: Int,
    onSelectedViewIndexChange: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(AppSpacing.Xs),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = stringResource(R.string.nav_calendar),
            style = MaterialTheme.appTypography.screenTitle,
            color = MaterialTheme.appColors.contentPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier
                .weight(1f)
                .semantics { heading() },
        )
        AppSegmentedSwitch(
            startText = stringResource(R.string.segmented_switch_month),
            endText = stringResource(R.string.segmented_switch_timeline),
            selectedIndex = selectedViewIndex,
            onSelectedIndexChange = onSelectedViewIndexChange,
        )
    }
}