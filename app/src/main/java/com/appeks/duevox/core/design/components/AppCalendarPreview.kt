package com.appeks.duevox.core.design.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.appeks.duevox.core.design.theme.AppTheme
import com.appeks.duevox.core.design.theme.ThemeMode
import com.appeks.duevox.core.design.theme.appColors
import java.time.LocalDate
import java.time.YearMonth

@Preview(name = "Range, light", widthDp = 360)
@Composable
private fun AppCalendarRangePreview() {
    AppTheme(themeMode = ThemeMode.Light) {
        AppCalendarSample(
            CalendarSelection.Range(LocalDate.of(2026, 6, 9), LocalDate.of(2026, 6, 23)),
        )
    }
}

@Preview(name = "Single, dark", widthDp = 360)
@Composable
private fun AppCalendarSinglePreview() {
    AppTheme(themeMode = ThemeMode.Dark) {
        AppCalendarSample(CalendarSelection.Single(LocalDate.of(2026, 6, 9)))
    }
}

@Preview(name = "Single with markers, light", widthDp = 360)
@Composable
private fun AppCalendarSingleMarkersPreview() {
    AppTheme(themeMode = ThemeMode.Light) {
        val colors = MaterialTheme.appColors
        // The selected day (9) has no markers itself, its neighbours do.
        val markers = mapOf(
            LocalDate.of(2026, 6, 8) to listOf(colors.success, colors.warning),
            LocalDate.of(2026, 6, 10) to listOf(colors.error, colors.info, colors.success),
            LocalDate.of(2026, 6, 11) to listOf(colors.warning),
        )
        AppCalendarSample(CalendarSelection.Single(LocalDate.of(2026, 6, 9)), markers)
    }
}

@Composable
private fun AppCalendarSample(
    selection: CalendarSelection,
    markers: Map<LocalDate, List<Color>> = emptyMap(),
) {
    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        AppCalendar(
            month = YearMonth.of(2026, 6),
            onMonthChange = {},
            selection = selection,
            onDayClick = {},
            markers = markers,
        )
    }
}