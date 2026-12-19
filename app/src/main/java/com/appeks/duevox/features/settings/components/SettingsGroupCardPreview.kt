package com.appeks.duevox.features.settings.components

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
import com.appeks.duevox.features.settings.SettingsSampleData

@Preview(name = "Light", widthDp = 360)
@Composable
private fun SettingsGroupCardLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { SettingsGroupCardGallery() }
}

@Preview(name = "Dark", widthDp = 360)
@Composable
private fun SettingsGroupCardDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { SettingsGroupCardGallery() }
}

@Composable
private fun SettingsGroupCardGallery() {
    val appLanguage = SettingsGroupItem(
        title = stringResource(R.string.settings_app_language),
        subtitle = SettingsSampleData.AppLanguage,
        icon = R.drawable.ic_badge_globe,
        onClick = {},
    )
    val speechRecognition = SettingsGroupItem(
        title = stringResource(R.string.settings_speech_recognition),
        subtitle = SettingsSampleData.SpeechLanguage,
        icon = R.drawable.ic_fab_menu_mic,
        onClick = {},
        tagText = stringResource(R.string.settings_offline_ready),
    )

    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppSpacing.Lg),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.Lg),
        ) {
            // Two rows: the reference height of 262dp.
            SettingsGroupCard(
                title = stringResource(R.string.settings_language_voice_title),
                illustration = R.drawable.img_settings_language_voice,
                items = listOf(appLanguage, speechRecognition),
            )
            // Three rows: the card grows by one row, the header stays the same.
            SettingsGroupCard(
                title = stringResource(R.string.settings_language_voice_title),
                illustration = R.drawable.img_settings_language_voice,
                items = listOf(appLanguage, speechRecognition, appLanguage),
            )
        }
    }
}