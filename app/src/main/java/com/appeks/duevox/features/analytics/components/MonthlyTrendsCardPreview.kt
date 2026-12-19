package com.appeks.duevox.features.analytics.components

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
import com.appeks.duevox.features.analytics.AnalyticsSampleData

// Interactive previews: tap a circle to show its tooltip.
@Preview(name = "Light", widthDp = 380)
@Composable
private fun MonthlyTrendsCardLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { MonthlyTrendsCardGallery() }
}

@Preview(name = "Dark", widthDp = 380)
@Composable
private fun MonthlyTrendsCardDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { MonthlyTrendsCardGallery() }
}

@Composable
private fun MonthlyTrendsCardGallery() {
    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppSpacing.Lg),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.Md),
        ) {
            // Less spent than last month: green badge, down arrow.
            MonthlyTrendsCardSample(TrendChangeDirection.Decrease)
            // More spent than last month: red badge, up arrow.
            MonthlyTrendsCardSample(TrendChangeDirection.Increase)
        }
    }
}

@Composable
private fun MonthlyTrendsCardSample(direction: TrendChangeDirection) {
    MonthlyTrendsCard(
        title = stringResource(R.string.monthly_trends_title),
        changePercent = AnalyticsSampleData.TrendChangePercent,
        changeDirection = direction,
        points = AnalyticsSampleData.TrendPoints,
        previousValues = AnalyticsSampleData.TrendPreviousValues,
        chartDescription = stringResource(R.string.monthly_trends_chart_description),
    )
}
