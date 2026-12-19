package com.appeks.duevox.core.design.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.appeks.duevox.R
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.AppTheme
import com.appeks.duevox.core.design.theme.ThemeMode
import com.appeks.duevox.core.design.theme.appColors

@Preview(name = "Light", widthDp = 380)
@Composable
private fun AppTrendChartLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { AppTrendChartGallery() }
}

@Preview(name = "Dark", widthDp = 380)
@Composable
private fun AppTrendChartDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { AppTrendChartGallery() }
}

@Composable
private fun AppTrendChartGallery() {
    val description = stringResource(R.string.monthly_trends_chart_description)

    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppSpacing.Lg),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.Xxl),
        ) {
            // Nothing selected: the circles on every peak and low.
            TrendChartSample(selectedIndex = null, description = description)
            // A peak selected: the tooltip opens to the end and downward.
            TrendChartSample(selectedIndex = 3, description = description)
            // A low selected, near the bottom: the tooltip opens upward.
            TrendChartSample(selectedIndex = 4, description = description)
            // The last peak, near the end edge: the tooltip turns to the start side.
            TrendChartSample(selectedIndex = 5, description = description)
        }
    }
}

@Composable
private fun TrendChartSample(selectedIndex: Int?, description: String) {
    AppTrendChart(
        points = PreviewPoints,
        previousValues = PreviewPreviousValues,
        selectedIndex = selectedIndex,
        onSelectedIndexChange = {},
        description = description,
        modifier = Modifier
            .fillMaxWidth()
            .height(AppDimensions.TrendsChartHeight),
    )
}

// Sample shaped like the design reference: three peaks and two lows.
private val PreviewPoints = listOf(
    AppTrendPoint(5.00f, "$5.00", "Jun 1,2025"),
    AppTrendPoint(14.16f, "$14.16", "Jun 2,2025"),
    AppTrendPoint(6.58f, "$6.58", "Jun 3,2025"),
    AppTrendPoint(25.02f, "$25.02", "Jun 5,2025"),
    AppTrendPoint(8.39f, "$8.39", "Jun 6,2025"),
    AppTrendPoint(22.87f, "$22.87", "Jun 7,2025"),
    AppTrendPoint(8.17f, "$8.17", "Jun 8,2025"),
)

private val PreviewPreviousValues = listOf(6.7f, 21.7f, 15.2f, 19.6f, 17.5f, 19.0f, 15.7f)
