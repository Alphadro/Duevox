package com.appeks.duevox.core.design.components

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

@Preview(name = "Light", widthDp = 390)
@Composable
private fun AppSpendingBreakdownCardLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { AppSpendingBreakdownCardGallery() }
}

@Preview(name = "Dark", widthDp = 390)
@Composable
private fun AppSpendingBreakdownCardDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { AppSpendingBreakdownCardGallery() }
}

@Composable
private fun AppSpendingBreakdownCardGallery() {
    Surface(color = MaterialTheme.appColors.surface) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppSpacing.Lg),
        ) {
            AppSpendingBreakdownCard(
                title = stringResource(R.string.spending_breakdown_title),
                total = "€345.50",
                items = listOf(
                    AppSpendingItem(
                        label = stringResource(R.string.spending_breakdown_subs),
                        percent = 30,
                        icon = R.drawable.ic_badge_subscriptions,
                        tone = AppSpendingTone.Brand,
                    ),
                    AppSpendingItem(
                        label = stringResource(R.string.home_bills),
                        percent = 45,
                        icon = R.drawable.ic_badge_bill,
                        tone = AppSpendingTone.Accent,
                    ),
                    AppSpendingItem(
                        label = stringResource(R.string.home_installments),
                        percent = 20,
                        icon = R.drawable.ic_badge_calendar,
                        tone = AppSpendingTone.Success,
                    ),
                    AppSpendingItem(
                        label = stringResource(R.string.home_expirations),
                        percent = 5,
                        icon = R.drawable.ic_tag_clock,
                        tone = AppSpendingTone.Warning,
                    ),
                ),
            )
        }
    }
}
