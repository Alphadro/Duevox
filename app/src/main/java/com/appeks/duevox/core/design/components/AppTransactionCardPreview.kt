package com.appeks.duevox.core.design.components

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
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.AppTheme
import com.appeks.duevox.core.design.theme.ThemeMode
import com.appeks.duevox.core.design.theme.appColors
import java.time.LocalDate

@Preview(name = "Light", widthDp = 380)
@Composable
private fun AppTransactionCardLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { AppTransactionCardGallery() }
}

@Preview(name = "Dark", widthDp = 380)
@Composable
private fun AppTransactionCardDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { AppTransactionCardGallery() }
}

// The logos are drawables img_logo_google_one and img_logo_adobe_creative_cloud; screens pass their own.
@Composable
private fun AppTransactionCardGallery() {
    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppSpacing.Lg),
            verticalArrangement = Arrangement.spacedBy(AppDimensions.TransactionCardSpacing),
        ) {
            // Installment: subtitle, progress bar and count.
            AppTransactionCard(
                title = stringResource(R.string.transaction_sample_car_loan),
                amount = "$15.99",
                leading = AppTransactionLeading.Icon(R.drawable.ic_badge_car, AppIconBadgeTone.Info),
                subtitle = stringResource(R.string.transaction_sample_installment),
                progress = AppTransactionProgress(current = 4, total = 12),
                onClick = {},
            )
            // Icon with a subtitle only.
            AppTransactionCard(
                title = stringResource(R.string.transaction_sample_electricity_bill),
                amount = "$45.2",
                leading = AppTransactionLeading.Icon(
                    R.drawable.ic_badge_flame,
                    AppIconBadgeTone.WarningTonal,
                ),
                subtitle = stringResource(R.string.transaction_sample_due_soon),
                onClick = {},
            )
            // Image, date label and a tag.
            AppTransactionCard(
                title = stringResource(R.string.transaction_sample_google_one),
                amount = "$15.99",
                leading = AppTransactionLeading.Image(R.drawable.img_logo_google_one),
                date = LocalDate.of(2026, 6, 18),
                tag = {
                    AppTag(
                        text = stringResource(R.string.tag_due_soon),
                        tone = AppTagTone.Warning,
                        size = AppTagSize.Large,
                        icon = R.drawable.ic_tag_clock,
                    )
                },
                onClick = {},
            )
            // Free trial: the subtitle uses the accent color.
            AppTransactionCard(
                title = stringResource(R.string.transaction_sample_adobe_creative_cloud),
                amount = "$0.00",
                leading = AppTransactionLeading.Image(R.drawable.img_logo_adobe_creative_cloud),
                subtitle = stringResource(R.string.transaction_sample_free_trial),
                subtitleTone = AppTransactionSubtitleTone.Accent,
                onClick = {},
            )
        }
    }
}
