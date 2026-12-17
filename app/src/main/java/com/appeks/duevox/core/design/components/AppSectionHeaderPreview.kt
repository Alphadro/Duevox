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
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.AppTheme
import com.appeks.duevox.core.design.theme.ThemeMode
import com.appeks.duevox.core.design.theme.appColors

@Preview(name = "Light", widthDp = 380)
@Composable
private fun AppSectionHeaderLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { AppSectionHeaderGallery() }
}

@Preview(name = "Dark", widthDp = 380)
@Composable
private fun AppSectionHeaderDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { AppSectionHeaderGallery() }
}

@Composable
private fun AppSectionHeaderGallery() {
    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppSpacing.Lg),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.Sm),
        ) {
            AppSectionHeader(
                title = stringResource(R.string.section_header_sample_title),
                onActionClick = {},
            )
            // A long title shortens with an ellipsis; the action never moves or shrinks.
            AppSectionHeader(
                title = stringResource(R.string.section_header_sample_long_title),
                onActionClick = {},
            )
        }
    }
}
