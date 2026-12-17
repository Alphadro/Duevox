package com.appeks.duevox.features.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.appeks.duevox.R
import com.appeks.duevox.core.design.components.AppTag
import com.appeks.duevox.core.design.components.AppTagSize
import com.appeks.duevox.core.design.components.AppTagTone
import com.appeks.duevox.core.design.theme.AppSpacing

/** TODO: temporary showcase of the tag (the four samples of the design reference). */
@Composable
fun TagsScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(AppSpacing.Lg),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.Sm),
    ) {
        AppTag(
            text = stringResource(R.string.tag_watch_ad),
            icon = R.drawable.ic_tag_clock,
        )
        AppTag(text = stringResource(R.string.tag_offline_ready))
        AppTag(
            text = stringResource(R.string.tag_overdue),
            tone = AppTagTone.Error,
            size = AppTagSize.Large,
            icon = R.drawable.ic_tag_alert,
        )
        AppTag(
            text = stringResource(R.string.tag_utilities),
            tone = AppTagTone.Brand,
            size = AppTagSize.Medium,
        )
        AppTag(
            text = stringResource(R.string.tag_due_soon),
            tone = AppTagTone.Warning,
            size = AppTagSize.Large,
            icon = R.drawable.ic_tag_clock,
        )
    }
}
