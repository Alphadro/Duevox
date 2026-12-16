package com.appeks.duevox.core.design.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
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
private fun AppToggleLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { AppToggleGallery() }
}

@Preview(name = "Dark", widthDp = 200)
@Composable
private fun AppToggleDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { AppToggleGallery() }
}

@Composable
private fun AppToggleGallery() {
    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        Row(
            modifier = Modifier.padding(AppSpacing.Lg),
            horizontalArrangement = Arrangement.spacedBy(AppSpacing.Lg),
        ) {
            AppToggle(checked = true, onCheckedChange = {})
            AppToggle(checked = false, onCheckedChange = {})
        }
    }
}
