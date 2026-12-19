package com.appeks.duevox.core.design.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.appeks.duevox.R
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.AppTheme
import com.appeks.duevox.core.design.theme.ThemeMode
import com.appeks.duevox.core.design.theme.appColors

@Preview(name = "Light", widthDp = 380)
@Composable
private fun AppProviderCardLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { AppProviderCardGallery() }
}

@Preview(name = "Dark", widthDp = 380)
@Composable
private fun AppProviderCardDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { AppProviderCardGallery() }
}

@Composable
private fun AppProviderCardGallery() {
    val overspend = AppProviderItem.Overspend(
        title = "Electricity Bill",
        leading = AppTransactionLeading.Icon(R.drawable.ic_badge_flame, AppIconBadgeTone.WarningTonal),
        percent = 14,
        extraAmount = "\$15.50",
    )
    val inactive = AppProviderItem.Inactive(
        title = "Google One",
        leading = AppTransactionLeading.Image(R.drawable.img_logo_google_one),
        savingAmount = "\$15.99",
    )
    val overspendImage = AppProviderItem.Overspend(
        title = "Adobe Creative Cloud",
        leading = AppTransactionLeading.Image(R.drawable.img_logo_adobe_creative_cloud),
        percent = 8,
        extraAmount = "\$4.20",
    )

    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppSpacing.Lg),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.Md),
        ) {
            // The reference: one overspend row and one inactive row.
            AppProviderCard(items = listOf(overspend, inactive), onCancelClick = {})
            // The smallest card: one row.
            AppProviderCard(items = listOf(overspend), onCancelClick = {})
            AppProviderCard(items = listOf(inactive), onCancelClick = {})
            // The largest card: three rows, an image and an icon mixed.
            AppProviderCard(items = listOf(overspend, overspendImage, inactive), onCancelClick = {})
        }
    }
}
