package com.appeks.duevox.core.design.components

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
private fun AppInfoBannerLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { AppInfoBannerGallery() }
}

@Preview(name = "Dark", widthDp = 360)
@Composable
private fun AppInfoBannerDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { AppInfoBannerGallery() }
}

@Composable
private fun AppInfoBannerGallery() {
    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        AppInfoBanner(
            text = stringResource(R.string.banner_update_available),
            onClick = {},
            icon = R.drawable.ic_banner_megaphone,
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppSpacing.Lg),
        )
    }
}
