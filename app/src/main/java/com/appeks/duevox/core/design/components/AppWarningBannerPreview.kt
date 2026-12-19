package com.appeks.duevox.core.design.components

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

@Preview(name = "Light", widthDp = 360)
@Composable
private fun AppWarningBannerLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { AppWarningBannerGallery() }
}

@Preview(name = "Dark", widthDp = 360)
@Composable
private fun AppWarningBannerDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { AppWarningBannerGallery() }
}

@Composable
private fun AppWarningBannerGallery() {
    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppSpacing.Lg),
        ) {
            AppWarningBanner(
                text = stringResource(R.string.settings_battery_optimization_restricted),
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}
