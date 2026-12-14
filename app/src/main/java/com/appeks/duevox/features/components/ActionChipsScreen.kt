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
import com.appeks.duevox.core.design.components.AppActionChip
import com.appeks.duevox.core.design.theme.appTypography
import com.appeks.duevox.core.design.theme.AppSpacing

/** TODO: temporary showcase of the action chip (the two samples of the design reference). */
@Composable
fun ActionChipsScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(AppSpacing.Lg),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.Sm),
    ) {
        // Icons are placeholders until the real icons are wired.
        AppActionChip(
            text = stringResource(R.string.chip_view_analytics),
            onClick = {},
            textStyle = MaterialTheme.appTypography.setItemSubtitle,
            leadingIcon = R.drawable.ic_analytics_bars,
            trailingIcon = R.drawable.ic_chevron_right,
        )
        AppActionChip(
            text = stringResource(R.string.chip_skip),
            onClick = {},
        )
    }
}
