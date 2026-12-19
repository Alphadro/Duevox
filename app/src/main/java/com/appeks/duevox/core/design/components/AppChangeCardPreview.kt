package com.appeks.duevox.core.design.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.appeks.duevox.R
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.AppTheme
import com.appeks.duevox.core.design.theme.ThemeMode
import com.appeks.duevox.core.design.theme.appColors

@Preview(name = "Light", widthDp = 360)
@Composable
private fun AppChangeCardLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { AppChangeCardGallery() }
}

@Preview(name = "Dark", widthDp = 360)
@Composable
private fun AppChangeCardDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { AppChangeCardGallery() }
}

@Composable
private fun AppChangeCardGallery() {
    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppSpacing.Lg),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.Sm),
        ) {
            // Both variants side by side, sharing the width like on the Analytics screen.
            Row(horizontalArrangement = Arrangement.spacedBy(AppSpacing.Sm)) {
                AppChangeCard(
                    title = stringResource(R.string.home_subscriptions),
                    amount = "\$104.99",
                    changePercent = 2,
                    direction = AppChangeDirection.Increase,
                    leading = AppTransactionLeading.Icon(
                        R.drawable.ic_badge_flame,
                        AppIconBadgeTone.WarningTonal,
                    ),
                    modifier = Modifier.weight(1f),
                )
                AppChangeCard(
                    title = stringResource(R.string.home_bills),
                    amount = "\$156.00",
                    changePercent = 4,
                    direction = AppChangeDirection.Decrease,
                    leading = AppTransactionLeading.Image(R.drawable.img_logo_google_one),
                    modifier = Modifier.weight(1f),
                )
            }
            // One card at the width of the design reference.
            AppChangeCard(
                title = stringResource(R.string.home_subscriptions),
                amount = "\$104.99",
                changePercent = 2,
                direction = AppChangeDirection.Increase,
                leading = AppTransactionLeading.Icon(
                    R.drawable.ic_badge_subscriptions,
                    AppIconBadgeTone.BrandGradient,
                ),
                modifier = Modifier.width(ReferenceWidth),
            )
        }
    }
}

/** Width of the card in the design reference. */
private val ReferenceWidth = 176.dp