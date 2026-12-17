package com.appeks.duevox.core.design.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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

@Preview(name = "Light", widthDp = 360)
@Composable
private fun AppCountCardLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { AppCountCardGallery() }
}

@Preview(name = "Dark", widthDp = 360)
@Composable
private fun AppCountCardDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { AppCountCardGallery() }
}

@Composable
private fun AppCountCardGallery() {
    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppSpacing.Lg),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.Sm),
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(AppSpacing.Sm)) {
                AppCountCard(
                    title = stringResource(R.string.home_subscriptions),
                    count = 3,
                    icon = R.drawable.ic_badge_subscriptions,
                    onClick = {},
                    iconTone = AppIconBadgeTone.BrandGradient,
                    modifier = Modifier.weight(1f),
                )
                AppCountCard(
                    title = stringResource(R.string.home_bills),
                    count = 2,
                    icon = R.drawable.ic_badge_bill,
                    onClick = {},
                    iconTone = AppIconBadgeTone.AccentGradient,
                    modifier = Modifier.weight(1f),
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(AppSpacing.Sm)) {
                AppCountCard(
                    title = stringResource(R.string.home_installments),
                    count = 4,
                    icon = R.drawable.ic_badge_calendar,
                    onClick = {},
                    iconTone = AppIconBadgeTone.SuccessGradient,
                    modifier = Modifier.weight(1f),
                )
                AppCountCard(
                    title = stringResource(R.string.home_expirations),
                    count = 1,
                    icon = R.drawable.ic_tag_clock,
                    onClick = {},
                    iconTone = AppIconBadgeTone.WarningGradient,
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
}
