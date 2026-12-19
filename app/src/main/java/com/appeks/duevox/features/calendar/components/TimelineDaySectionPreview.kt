package com.appeks.duevox.features.calendar.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.AppTheme
import com.appeks.duevox.core.design.theme.ThemeMode
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.features.calendar.CalendarSampleData

@Preview(name = "Light", widthDp = 380)
@Composable
private fun TimelineDaySectionLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { TimelineDaySectionGallery() }
}

@Preview(name = "Dark", widthDp = 380)
@Composable
private fun TimelineDaySectionDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { TimelineDaySectionGallery() }
}

/** All three statuses (overdue, today, upcoming) from the sample timeline. */
@Composable
private fun TimelineDaySectionGallery() {
    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppSpacing.Lg),
            verticalArrangement = Arrangement.spacedBy(AppDimensions.TimelineDaysGap),
        ) {
            CalendarSampleData.TimelineDays.forEach { day -> TimelineDaySection(day = day) }
        }
    }
}