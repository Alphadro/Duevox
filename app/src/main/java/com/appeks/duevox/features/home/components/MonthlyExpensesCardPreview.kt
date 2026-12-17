package com.appeks.duevox.features.home.components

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
import com.appeks.duevox.features.home.HomeSampleData

@Preview(name = "Light", widthDp = 400)
@Composable
private fun MonthlyExpensesCardLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { MonthlyExpensesCardSample(isAmountVisible = true) }
}

@Preview(name = "Dark, hidden amount", widthDp = 400)
@Composable
private fun MonthlyExpensesCardDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { MonthlyExpensesCardSample(isAmountVisible = false) }
}

@Composable
private fun MonthlyExpensesCardSample(isAmountVisible: Boolean) {
    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        MonthlyExpensesCard(
            amount = HomeSampleData.MonthlyExpenses,
            isAmountVisible = isAmountVisible,
            onToggleAmountVisibility = {},
            onViewAnalytics = {},
            modifier = Modifier.padding(AppSpacing.Lg),
        )
    }
}
