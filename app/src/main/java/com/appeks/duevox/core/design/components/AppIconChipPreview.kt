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

@Preview(name = "Light", widthDp = 200)
@Composable
private fun AppIconChipLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { AppIconChipGallery() }
}

@Preview(name = "Dark", widthDp = 200)
@Composable
private fun AppIconChipDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { AppIconChipGallery() }
}

@Composable
private fun AppIconChipGallery() {
    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        Column(
            modifier = Modifier.padding(AppSpacing.Lg),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.Sm),
        ) {
            AppIconChip(
                icon = R.drawable.ic_chip_profile,
                contentDescription = stringResource(R.string.icon_chip_profile),
                onClick = {},
                contentColor = MaterialTheme.appColors.brandPrimary,
                width = AppDimensions.IconChipWideWidth,
            ) { AppStatusDot() }
            AppIconChip(
                icon = R.drawable.ic_chip_notification,
                contentDescription = stringResource(R.string.icon_chip_reminders),
                onClick = {},
            ) { AppCountBadge(count = 5) }
            AppIconChip(
                icon = R.drawable.ic_chip_reset,
                contentDescription = stringResource(R.string.icon_chip_reset),
                onClick = {},
                size = AppIconChipSize.Medium,
                style = AppIconChipStyle.Surface,
            )
            AppIconChip(
                icon = R.drawable.ic_chip_close,
                contentDescription = stringResource(R.string.icon_chip_close),
                onClick = {},
                style = AppIconChipStyle.Tonal,
                iconSize = AppDimensions.IconChipCompactIconSize,
                contentColor = MaterialTheme.appColors.brandPrimary,
            )
        }
    }
}
