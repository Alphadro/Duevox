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

@Preview(name = "Light", widthDp = 360)
@Composable
private fun AppSettingCardLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { AppSettingCardGallery() }
}

@Preview(name = "Dark", widthDp = 360)
@Composable
private fun AppSettingCardDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { AppSettingCardGallery() }
}

@Composable
private fun AppSettingCardGallery() {
    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppSpacing.Lg),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.Sm),
        ) {
            // Without a tag.
            AppSettingCard(
                title = stringResource(R.string.settings_app_language),
                subtitle = stringResource(R.string.settings_language_value_sample),
                icon = R.drawable.ic_badge_globe,
                onClick = {},
                modifier = Modifier.fillMaxWidth(),
            )
            // With a tag after the title.
            AppSettingCard(
                title = stringResource(R.string.settings_speech_recognition),
                subtitle = stringResource(R.string.settings_language_value_sample),
                icon = R.drawable.ic_fab_menu_mic,
                onClick = {},
                tagText = stringResource(R.string.settings_offline_ready),
                modifier = Modifier.fillMaxWidth(),
            )
            // Forward chevron and a long subtitle.
            AppSettingCard(
                title = stringResource(R.string.settings_theme_mode),
                subtitle = stringResource(R.string.settings_theme_mode_subtitle),
                icon = R.drawable.ic_theme_mood,
                onClick = {},
                chevron = AppSettingCardChevron.Forward,
                modifier = Modifier.fillMaxWidth(),
            )
            // Multicolor icon, a tag with an icon and a forward chevron.
            AppSettingCard(
                title = stringResource(R.string.settings_auto_backup),
                subtitle = stringResource(R.string.settings_auto_backup_subtitle),
                // TODO: replace with the multicolor Google Drive drawable (ic_badge_google_drive).
                icon = R.drawable.img_logo_google_drive_2,
                isIconTinted = false,
                onClick = {},
                tagText = stringResource(R.string.settings_watch_ad_to_unlock),
                // TODO: replace with the play icon of the tag (ic_tag_play).
                tagIcon = R.drawable.ic_tag_clock,
                chevron = AppSettingCardChevron.Forward,
                modifier = Modifier.fillMaxWidth(),
            )
            // Error tonal badge.
            AppSettingCard(
                title = stringResource(R.string.settings_notification_battery),
                subtitle = stringResource(R.string.settings_backup_drive_subtitle),
                // TODO: replace with the dedicated badge icon.
                icon = R.drawable.ic_notif_battery,
                iconTone = AppIconBadgeTone.ErrorTonal,
                onClick = {},
                chevron = AppSettingCardChevron.Forward,
                modifier = Modifier.fillMaxWidth(),
            )
            // Success tonal badge and a warning tag without an icon.
            AppSettingCard(
                title = stringResource(R.string.settings_reminders_battery_saver),
                subtitle = stringResource(R.string.settings_backup_drive_subtitle),
                // TODO: replace with the dedicated badge icon.
                icon = R.drawable.ic_reminder_battery_saver,
                iconTone = AppIconBadgeTone.SuccessTonal,
                onClick = {},
                tagText = stringResource(R.string.settings_fix),
                tagTone = AppTagTone.Warning,
                chevron = AppSettingCardChevron.Forward,
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}