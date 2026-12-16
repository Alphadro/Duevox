package com.appeks.duevox.features.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.appeks.duevox.R
import com.appeks.duevox.core.design.components.AppBrandTopBar
import com.appeks.duevox.core.design.components.AppCountBadge
import com.appeks.duevox.core.design.components.AppIconChip
import com.appeks.duevox.core.design.components.AppIconChipSize
import com.appeks.duevox.core.design.components.AppSelectorChip
import com.appeks.duevox.core.design.components.AppStatusDot
import com.appeks.duevox.core.design.components.AppTopBar
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.appColors

/** TODO: temporary showcase of the three headers of the design reference. */
@Composable
fun HeadersScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(AppSpacing.Lg),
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