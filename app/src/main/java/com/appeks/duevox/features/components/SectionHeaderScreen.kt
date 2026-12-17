package com.appeks.duevox.features.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.appeks.duevox.R
import com.appeks.duevox.core.design.components.AppSectionHeader
import com.appeks.duevox.core.design.theme.AppSpacing

/** TODO: temporary showcase of the section header (the sample of the design reference). */
@Composable
fun SectionHeaderScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(AppSpacing.Lg),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.Sm),
    ) {
        AppSectionHeader(
            title = stringResource(R.string.section_header_sample_title),
            onActionClick = {},
        )
        AppSectionHeader(
            title = stringResource(R.string.section_header_sample_long_title),
            onActionClick = {},
        )
    }
}
