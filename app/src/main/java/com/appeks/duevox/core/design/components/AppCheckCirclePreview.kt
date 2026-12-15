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

@Preview(name = "Light", widthDp = 100)
@Composable
private fun AppCheckCircleLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { AppCheckCircleGallery() }
}

@Preview(name = "Dark", widthDp = 100)
@Composable
private fun AppCheckCircleDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { AppCheckCircleGallery() }
}

@Composable
private fun AppCheckCircleGallery() {
    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        AppCheckCircle(modifier = Modifier.padding(AppSpacing.Lg))
    }
}
