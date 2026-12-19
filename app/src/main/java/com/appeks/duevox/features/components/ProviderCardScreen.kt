package com.appeks.duevox.features.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.appeks.duevox.R
import com.appeks.duevox.core.design.components.AppIconBadgeTone
import com.appeks.duevox.core.design.components.AppProviderCard
import com.appeks.duevox.core.design.components.AppProviderItem
import com.appeks.duevox.core.design.components.AppTransactionLeading
import com.appeks.duevox.core.design.theme.AppSpacing

/**
 * TODO: temporary showcase of the provider card: the reference (two rows), the smallest card
 * (one row of each kind) and the largest (three rows, icons and images mixed).
 */
@Composable
fun ProviderCardScreen(modifier: Modifier = Modifier) {
    val overspend = AppProviderItem.Overspend(
        title = "Electricity Bill",
        leading = AppTransactionLeading.Icon(R.drawable.ic_badge_flame, AppIconBadgeTone.WarningTonal),
        percent = 14,
        extraAmount = "\$15.50",
    )
    val overspendImage = AppProviderItem.Overspend(
        title = "Adobe Creative Cloud",
        leading = AppTransactionLeading.Image(R.drawable.img_logo_adobe_creative_cloud),
        percent = 8,
        extraAmount = "\$4.20",
    )
    val inactive = AppProviderItem.Inactive(
        title = "Google One",
        leading = AppTransactionLeading.Image(R.drawable.img_logo_google_one),
        savingAmount = "\$15.99",
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(AppSpacing.Lg),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.Md),
    ) {
        AppProviderCard(items = listOf(overspend, inactive), onCancelClick = {})
        AppProviderCard(items = listOf(overspend), onCancelClick = {})
        AppProviderCard(items = listOf(inactive), onCancelClick = {})
        AppProviderCard(items = listOf(overspend, overspendImage, inactive), onCancelClick = {})
    }
}
