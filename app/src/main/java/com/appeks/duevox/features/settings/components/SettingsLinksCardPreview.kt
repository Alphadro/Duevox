package com.appeks.duevox.features.settings.components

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
private fun SettingsLinksCardLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { SettingsLinksCardGallery() }
}

@Preview(name = "Dark", widthDp = 360)
@Composable
private fun SettingsLinksCardDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { SettingsLinksCardGallery() }
}

@Composable
private fun SettingsLinksCardGallery() {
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

    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppSpacing.Lg),
        ) {
            // Four rows: the reference height of 214dp.
            SettingsLinksCard(items = items)
        }
    }
}
