package com.appeks.duevox.features.calendar.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.AppTheme
import com.appeks.duevox.core.design.theme.ThemeMode
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.features.calendar.CalendarSampleData
import java.time.YearMonth

// Interactive previews: change the month and tap a day.
@Preview(name = "Light", widthDp = 380)
@Composable
private fun CalendarMonthCardLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { CalendarMonthCardSample() }
}

@Preview(name = "Dark", widthDp = 380)
@Composable
private fun CalendarMonthCardDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { CalendarMonthCardSample() }
}

@Composable
private fun CalendarMonthCardSample() {
    var month by remember { mutableStateOf(YearMonth.from(CalendarSampleData.SelectedDate)) }
    var selectedDate by remember { mutableStateOf(CalendarSampleData.SelectedDate) }

    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        CalendarMonthCard(
            month = month,
            onMonthChange = { month = it },
            selectedDate = selectedDate,
            onDayClick = { selectedDate = it },
            dayCategories = CalendarSampleData.DayCategories,
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppSpacing.Lg),
        )
    }
}