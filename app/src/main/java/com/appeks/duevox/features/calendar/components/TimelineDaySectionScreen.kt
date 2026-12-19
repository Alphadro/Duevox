package com.appeks.duevox.features.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.features.calendar.CalendarSampleData
import com.appeks.duevox.features.calendar.components.TimelineDaySection

/**
 * TODO: temporary showcase of the timeline day section: an overdue day, today and two upcoming
 * days. Drag a card toward the start edge to reveal Pay and Cancel.
 */
@Composable
fun TimelineDaySectionScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(AppSpacing.Lg),
        verticalArrangement = Arrangement.spacedBy(AppDimensions.TimelineDaysGap),
    ) {
        CalendarSampleData.TimelineDays.forEach { day -> TimelineDaySection(day = day) }
    }
}