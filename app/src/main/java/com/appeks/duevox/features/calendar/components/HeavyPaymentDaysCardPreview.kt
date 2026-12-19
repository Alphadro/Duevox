package com.appeks.duevox.features.calendar.components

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

@Preview(name = "Light", widthDp = 380)
@Composable
private fun HeavyPaymentDaysCardLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { HeavyPaymentDaysCardSample() }
}

@Preview(name = "Dark", widthDp = 380)
@Composable
private fun HeavyPaymentDaysCardDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { HeavyPaymentDaysCardSample() }
}

@Composable
private fun HeavyPaymentDaysCardSample() {
    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        HeavyPaymentDaysCard(
            title = stringResource(R.string.calendar_heavy_payment_days_title),
            body = stringResource(R.string.calendar_heavy_payment_days_body),
            onClick = {},
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppSpacing.Lg),
        )
    }
}