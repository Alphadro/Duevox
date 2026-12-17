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
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.AppTheme
import com.appeks.duevox.core.design.theme.ThemeMode
import com.appeks.duevox.core.design.theme.appColors

@Preview(name = "Light", widthDp = 200)
@Composable
private fun AppTagLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { AppTagGallery() }
}

@Preview(name = "Dark", widthDp = 200)
@Composable
private fun AppTagDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { AppTagGallery() }
}

@Composable
private fun AppTagGallery() {
    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        Column(
            modifier = Modifier.padding(AppSpacing.Lg),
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
}
