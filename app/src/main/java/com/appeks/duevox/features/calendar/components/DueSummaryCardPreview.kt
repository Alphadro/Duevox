package com.appeks.duevox.features.calendar.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.appeks.duevox.R
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.AppTheme
import com.appeks.duevox.core.design.theme.ThemeMode
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.features.calendar.CalendarSampleData

@Preview(name = "Light", widthDp = 380)
@Composable
private fun DueSummaryCardLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { DueSummaryCardGallery() }
}

@Preview(name = "Dark", widthDp = 380)
@Composable
private fun DueSummaryCardDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { DueSummaryCardGallery() }
}

@Composable
private fun DueSummaryCardGallery() {
    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppSpacing.Lg),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.Md),
        ) {
            DueSummaryCard(
                title = stringResource(R.string.calendar_total_due, "June"),
                amount = CalendarSampleData.TotalDue,
                summary = stringResource(
                    R.string.calendar_due_summary,
                    CalendarSampleData.RemainingCount,
                    CalendarSampleData.PaidCount,
                ),
                image = R.drawable.img_calendar_summary,
            )
        }
    }
}