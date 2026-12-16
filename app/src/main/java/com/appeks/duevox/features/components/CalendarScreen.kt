package com.appeks.duevox.features.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import com.appeks.duevox.R
import com.appeks.duevox.core.design.components.AppButton
import com.appeks.duevox.core.design.components.AppCalendar
import com.appeks.duevox.core.design.components.CalendarSelection
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.SpendingCategory
import com.appeks.duevox.core.design.theme.categoryColor
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography
import java.time.LocalDate
import java.time.YearMonth

/** TODO: temporary showcase of the calendar: range selection and single day with markers. */
@Composable
fun CalendarScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(AppSpacing.Md),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.Lg),
    ) {
        RangeSample()
        SingleDaySample()
    }
}

@Composable
private fun RangeSample() {
    var month by rememberSaveable { mutableStateOf(YearMonth.of(2026, 6)) }
    var start by rememberSaveable { mutableStateOf<LocalDate?>(null) }
    var end by rememberSaveable { mutableStateOf<LocalDate?>(null) }
    val range = CalendarSelection.Range(start, end)

    Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.Sm)) {
        AppCalendar(
            month = month,
            onMonthChange = { month = it },
            selection = range,
            onDayClick = { date ->
                val next = range.select(date)
                start = next.start
                end = next.end
            },
        )
        AppButton(
            text = stringResource(R.string.calendar_apply),
            // Nothing to apply the range to in this showcase.
            onClick = {},
            modifier = Modifier.fillMaxWidth(),
        )
    }
}

@Composable
private fun SingleDaySample() {
    var month by rememberSaveable { mutableStateOf(YearMonth.of(2026, 6)) }
    var date by rememberSaveable { mutableStateOf(LocalDate.of(2026, 6, 9)) }
    val colors = MaterialTheme.appColors
    val markers = sampleMarkers(SpendingCategory.entries.map { colors.categoryColor(it) })

    Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.Sm)) {
        AppCalendar(
            month = month,
            onMonthChange = { month = it },
            selection = CalendarSelection.Single(date),
            onDayClick = { date = it },
            markers = markers,
        )
        // Placeholder for the data of the selected day.
        Text(
            text = stringResource(
                R.string.calendar_day_summary,
                date.toString(),
                markers[date]?.size ?: 0,
            ),
            style = MaterialTheme.appTypography.buttonLabel,
            color = colors.contentPrimary,
        )
    }
}

/** Sample data for June 2026: each day gets one to three of the [palette] colors. */
private fun sampleMarkers(palette: List<Color>): Map<LocalDate, List<Color>> =
    (1..30).filter { it % 5 != 4 }.associate { day ->
        LocalDate.of(2026, 6, day) to List(day % 3 + 1) { palette[(day + it) % palette.size] }
    }
