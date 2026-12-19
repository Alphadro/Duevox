package com.appeks.duevox.features.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.appeks.duevox.R
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.features.calendar.components.HeavyPaymentDaysCard

/** TODO: temporary showcase of the heavy payment days card (the reference). */
@Composable
fun HeavyPaymentDaysCardScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(AppSpacing.Lg),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.Md),
    ) {
        HeavyPaymentDaysCard(
            title = stringResource(R.string.calendar_heavy_payment_days_title),
            body = stringResource(R.string.calendar_heavy_payment_days_body),
            onClick = {},
        )
    }
}