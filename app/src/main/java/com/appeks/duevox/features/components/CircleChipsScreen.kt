package com.appeks.duevox.features.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.appeks.duevox.R
import com.appeks.duevox.core.design.components.AppIconChip
import com.appeks.duevox.core.design.components.AppIconChipSize
import com.appeks.duevox.core.design.components.AppIconChipStyle
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.AppSpacing

/** TODO: temporary showcase of the round icon chips (the five samples of the design reference). */
@Composable
fun CircleChipsScreen(modifier: Modifier = Modifier) {
    val colors = MaterialTheme.appColors

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(AppSpacing.Lg),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.Sm),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        AppIconChip(
            icon = R.drawable.ic_chip_chevron_back,
            contentDescription = stringResource(R.string.icon_chip_back),
            onClick = {},
            iconSize = AppDimensions.IconChipCompactIconSize,
            size = AppIconChipSize.Medium,
            style = AppIconChipStyle.Surface,
        )
        AppIconChip(
            icon = R.drawable.ic_chip_grid,
            contentDescription = stringResource(R.string.icon_chip_grid),
            onClick = {},
            size = AppIconChipSize.Medium,
            contentColor = colors.brandPrimary,
        )
        AppIconChip(
            icon = R.drawable.ic_chip_reset,
            contentDescription = stringResource(R.string.icon_chip_reset),
            onClick = {},
            size = AppIconChipSize.Medium,
        )
        AppIconChip(
            icon = R.drawable.ic_chip_chevron_back,
            contentDescription = stringResource(R.string.icon_chip_back),
            onClick = {},
            iconSize = AppDimensions.IconChipCompactIconSize,
        )
        AppIconChip(
            icon = R.drawable.ic_chip_close,
            contentDescription = stringResource(R.string.icon_chip_close),
            onClick = {},
            iconSize = AppDimensions.IconChipCloseIconSize,
            style = AppIconChipStyle.Tonal,
            contentColor = colors.brandPrimary,
        )
    }
}
