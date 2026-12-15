package com.appeks.duevox.core.design.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.AppTheme
import com.appeks.duevox.core.design.theme.ThemeMode
import com.appeks.duevox.core.design.theme.appColors

@Preview(name = "Light", widthDp = 200)
@Composable
private fun AppPageIndicatorLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { AppPageIndicatorGallery() }
}

@Preview(name = "Dark", widthDp = 200)
@Composable
private fun AppPageIndicatorDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { AppPageIndicatorGallery() }
}

@Composable
private fun AppPageIndicatorGallery() {
    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        Column(
            modifier = Modifier.padding(AppSpacing.Lg),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.Md),
        ) {
            AppPageIndicator(pageCount = 3, currentPage = 0)
            AppPageIndicator(pageCount = 3, currentPage = 1)
            AppPageIndicator(pageCount = 3, currentPage = 2)
        }
    }
}
