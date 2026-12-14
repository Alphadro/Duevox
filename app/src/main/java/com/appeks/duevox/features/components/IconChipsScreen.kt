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
import com.appeks.duevox.core.design.components.AppCountBadge
import com.appeks.duevox.core.design.components.AppIconChip
import com.appeks.duevox.core.design.components.AppStatusDot
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.AppSpacing

/** TODO: temporary showcase of the icon chip (the two samples of the design reference). */
@Composable
fun IconChipsScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(AppSpacing.Lg),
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
    }
}
