package com.appeks.duevox.core.design.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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

@Preview(name = "Light", widthDp = 360)
@Composable
private fun AppTopBarLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { AppTopBarGallery() }
}

@Preview(name = "Dark", widthDp = 360)
@Composable
private fun AppTopBarDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { AppTopBarGallery() }
}

@Composable
private fun AppTopBarGallery() {
    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        Column(
            modifier = Modifier.padding(AppSpacing.Lg),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.Sm),
        ) {
            AppTopBar(
                title = stringResource(R.string.header_sample_notifications),
                onBackClick = {},
            )
            AppTopBar(
                title = stringResource(R.string.header_sample_settings),
                onBackClick = {},
            ) {
                AppIconChip(
                    icon = R.drawable.ic_chip_profile,
                    contentDescription = stringResource(R.string.icon_chip_profile),
                    onClick = {},
                    size = AppIconChipSize.Medium,
                    contentColor = MaterialTheme.appColors.brandPrimary,
                    width = AppDimensions.IconChipWideWidth,
                ) { AppStatusDot() }
            }
            AppBrandTopBar {
                AppSelectorChip(
                    text = stringResource(R.string.chip_usd),
                    onClick = {},
                    leadingImage = R.drawable.img_flag_us,
                )
                AppIconChip(
                    icon = R.drawable.ic_chip_notification,
                    contentDescription = stringResource(R.string.icon_chip_reminders),
                    onClick = {},
                    size = AppIconChipSize.Medium,
                ) { AppCountBadge(count = 5) }
            }
        }
    }
}