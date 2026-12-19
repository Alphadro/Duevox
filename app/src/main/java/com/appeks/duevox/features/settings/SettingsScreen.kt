package com.appeks.duevox.features.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import com.appeks.duevox.R
import com.appeks.duevox.core.common.MainHeaderSampleData
import com.appeks.duevox.core.design.components.AppButton
import com.appeks.duevox.core.design.components.AppIconBadgeTone
import com.appeks.duevox.core.design.components.AppMainTopBar
import com.appeks.duevox.core.design.components.AppPromoCard
import com.appeks.duevox.core.design.components.AppSettingCard
import com.appeks.duevox.core.design.components.AppSettingCardChevron
import com.appeks.duevox.core.design.components.AppTagPadding
import com.appeks.duevox.core.design.components.AppTagTone
import com.appeks.duevox.core.design.components.AppWarningBanner
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppOpacity
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography
import com.appeks.duevox.features.settings.components.SettingsGroupCard
import com.appeks.duevox.features.settings.components.SettingsGroupItem
import com.appeks.duevox.features.settings.components.SettingsLinkItem
import com.appeks.duevox.features.settings.components.SettingsLinksCard

/**
 * Settings screen. So far it shows the "Language & Voice" and "Currency & Rates" groups, the
 * widget promo card, the "Theme Mode" card, the "Personal Cloud Backup" and "Privacy & About"
 * sections and the app version; the other items come with the remaining references.
 *
 * [onOpenComponents] is the temporary entry point to the component showcase.
 */
@Composable
fun SettingsScreen(
    onOpenComponents: () -> Unit,
    modifier: Modifier = Modifier,
) {
    // TODO: the rows have no destination in the agreed scope yet.
    val languageVoiceItems = listOf(
        SettingsGroupItem(
            title = stringResource(R.string.settings_app_language),
            subtitle = SettingsSampleData.AppLanguage,
            icon = R.drawable.ic_badge_globe,
            onClick = {},
        ),
        SettingsGroupItem(
            title = stringResource(R.string.settings_speech_recognition),
            subtitle = SettingsSampleData.SpeechLanguage,
            // TODO: replace with a dedicated badge icon (ic_badge_mic) once it exists.
            icon = R.drawable.ic_fab_menu_mic,
            onClick = {},
            tagText = if (SettingsSampleData.IsSpeechOfflineReady) {
                stringResource(R.string.settings_offline_ready)
            } else {
                null
            },
        ),
    )

    // TODO: the two rows have no destination in the agreed scope yet.
    val currencyRatesItems = listOf(
        SettingsGroupItem(
            title = stringResource(R.string.settings_primary_currency),
            subtitle = SettingsSampleData.PrimaryCurrency,
            // TODO: confirm the icon with the design; placeholder from the existing badges.
            icon = R.drawable.ic_badge_bill_cost,
            onClick = {},
        ),
        SettingsGroupItem(
            title = stringResource(R.string.settings_offline_rates),
            subtitle = SettingsSampleData.OfflineRatesStatus,
            // TODO: confirm the icon with the design; placeholder from the existing badges.
            icon = R.drawable.ic_badge_update,
            onClick = {},
        ),
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            // Same margins as Home: the header chips already add a 48dp touch target.
            .padding(
                start = AppSpacing.Lg,
                end = AppSpacing.Lg,
                top = AppSpacing.Xs,
                // The version text is the last item: 10dp from the end of the page.
                bottom = AppDimensions.SettingsGroupSpacing,
            ),
    ) {
        AppMainTopBar(notificationCount = MainHeaderSampleData.NotificationCount)
        Column(
            modifier = Modifier.padding(top = AppDimensions.MainHeaderContentPadding),
            verticalArrangement = Arrangement.spacedBy(AppDimensions.SettingsGroupSpacing),
        ) {
            SettingsGroupCard(
                title = stringResource(R.string.settings_language_voice_title),
                illustration = R.drawable.img_settings_language_voice,
                items = languageVoiceItems,
            )
            SettingsGroupCard(
                title = stringResource(R.string.settings_currency_rates_title),
                // TODO: confirm the name of the illustration asset of this group.
                illustration = R.drawable.img_settings_currency_rates,
                items = currencyRatesItems,
            )
            // TODO: the Widget Customizer Studio has no destination in the agreed scope yet.
            AppPromoCard(
                title = stringResource(R.string.settings_widget_customizer_title),
                body = stringResource(R.string.settings_widget_customizer_subtitle),
                background = R.drawable.img_widget_customizer_bg,
                image = R.drawable.img_widget_customizer_icon,
                onClick = {},
            )
            // TODO: Theme Mode has no destination in the agreed scope yet.
            AppSettingCard(
                title = stringResource(R.string.settings_theme_mode),
                subtitle = stringResource(R.string.settings_theme_mode_subtitle),
                icon = R.drawable.ic_theme_mood,
                onClick = {},
                chevron = AppSettingCardChevron.Forward,
                modifier = Modifier.fillMaxWidth(),
            )
            PersonalCloudBackupSection(
                // The column above already adds SettingsGroupSpacing before this section.
                modifier = Modifier.padding(
                    top = AppDimensions.SettingsSectionTitleSpacing - AppDimensions.SettingsGroupSpacing,
                ),
            )
            PrivacyAboutSection()
            Text(
                text = stringResource(R.string.settings_app_version),
                style = MaterialTheme.appTypography.setItemSubtitle,
                color = MaterialTheme.appColors.contentPrimary.copy(alpha = AppOpacity.SettingCardSubtitle),
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth(),
            )
        }
        // TODO: temporary entries, removed when the real Settings screen is complete.
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = AppSpacing.Xl),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.Sm),
        ) {
            AppButton(
                text = stringResource(R.string.button_open_components),
                onClick = onOpenComponents,
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}

/**
 * "Personal Cloud Backup" section: a title, three setting cards and the battery warning
 * banner, all [AppDimensions.SettingsGroupSpacing] apart.
 */
@Composable
private fun PersonalCloudBackupSection(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(AppDimensions.SettingsGroupSpacing),
    ) {
        Text(
            text = stringResource(R.string.settings_personal_cloud_backup_title),
            style = MaterialTheme.appTypography.setCardTitle,
            color = MaterialTheme.appColors.contentPrimary,
            modifier = Modifier.semantics { heading() },
        )
        // TODO: the three rows have no destination in the agreed scope yet.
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
        AppSettingCard(
            title = stringResource(R.string.settings_reminders_battery_saver),
            subtitle = stringResource(R.string.settings_backup_drive_subtitle),
            // TODO: replace with the dedicated badge icon.
            icon = R.drawable.ic_reminder_battery_saver,
            iconTone = AppIconBadgeTone.SuccessTonal,
            onClick = {},
            tagText = stringResource(R.string.settings_fix),
            tagTone = AppTagTone.Warning,
            tagPadding = AppTagPadding.Wide,
            chevron = AppSettingCardChevron.Forward,
            modifier = Modifier.fillMaxWidth(),
        )
        AppWarningBanner(
            text = stringResource(R.string.settings_battery_optimization_restricted),
            modifier = Modifier.fillMaxWidth(),
        )
    }
}

/** "Privacy & About" section: a title and the card with its links, [AppDimensions.SettingsGroupSpacing] apart. */
@Composable
private fun PrivacyAboutSection(modifier: Modifier = Modifier) {
    // TODO: the four rows have no destination in the agreed scope yet.
    val items = listOf(
        SettingsLinkItem(
            title = stringResource(R.string.settings_recommend_friends),
            icon = R.drawable.ic_badge_share,
            onClick = {},
        ),
        SettingsLinkItem(
            title = stringResource(R.string.settings_ad_privacy_options),
            icon = R.drawable.ic_badge_ad_privacy,
            onClick = {},
        ),
        SettingsLinkItem(
            title = stringResource(R.string.settings_privacy_policy),
            icon = R.drawable.ic_badge_privacy_policy,
            onClick = {},
        ),
        SettingsLinkItem(
            title = stringResource(R.string.settings_security),
            icon = R.drawable.ic_badge_security,
            onClick = {},
        ),
    )

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(AppDimensions.SettingsGroupSpacing),
    ) {
        Text(
            text = stringResource(R.string.settings_privacy_about_title),
            style = MaterialTheme.appTypography.setCardTitle,
            color = MaterialTheme.appColors.contentPrimary,
            modifier = Modifier.semantics { heading() },
        )
        SettingsLinksCard(items = items)
    }
}
