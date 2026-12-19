package com.appeks.duevox.core.design.components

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

@Preview(name = "Light", widthDp = 360)
@Composable
private fun AppMainTopBarLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { AppMainTopBarGallery() }
}

@Preview(name = "Dark", widthDp = 360)
@Composable
private fun AppMainTopBarDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { AppMainTopBarGallery() }
}

@Composable
private fun AppMainTopBarGallery() {
    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        Column(modifier = Modifier.padding(AppSpacing.Lg)) {
            AppMainTopBar(notificationCount = PreviewNotificationCount)
        }
    }
}

/** Sample badge number for the previews. */
private const val PreviewNotificationCount = 5