package com.appeks.duevox.core.design.components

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
private fun AppLogoLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { AppLogoGallery() }
}

@Preview(name = "Dark", widthDp = 200)
@Composable
private fun AppLogoDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { AppLogoGallery() }
}

@Composable
private fun AppLogoGallery() {
    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        AppLogo(modifier = Modifier.padding(AppSpacing.Lg))
    }
}
