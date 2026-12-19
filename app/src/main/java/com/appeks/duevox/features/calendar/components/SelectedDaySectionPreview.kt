package com.appeks.duevox.features.calendar.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.AppTheme
import com.appeks.duevox.core.design.theme.ThemeMode
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.features.calendar.CalendarSampleData

@Preview(name = "Light", widthDp = 380)
@Composable
private fun SelectedDaySectionLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { SelectedDaySectionSample() }
}

@Preview(name = "Dark", widthDp = 380)
@Composable
private fun SelectedDaySectionDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { SelectedDaySectionSample() }
}

@Composable
private fun SelectedDaySectionSample() {
    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        SelectedDaySection(
            date = CalendarSampleData.SelectedDate,
            transactions = CalendarSampleData.transactionsOn(CalendarSampleData.SelectedDate),
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppSpacing.Lg),
        )
    }
}