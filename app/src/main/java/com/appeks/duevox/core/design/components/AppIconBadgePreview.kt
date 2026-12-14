package com.appeks.duevox.core.design.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.appeks.duevox.R
import com.appeks.duevox.core.design.theme.AppTheme
import com.appeks.duevox.core.design.theme.ThemeMode
import com.appeks.duevox.core.design.theme.appColors

@Preview(name = "Light", widthDp = 320)
@Composable
private fun AppIconBadgeLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { AppIconBadgeGallery() }
}

@Preview(name = "Dark", widthDp = 320)
@Composable
private fun AppIconBadgeDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { AppIconBadgeGallery() }
}

@Composable
private fun AppIconBadgeGallery() {
    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        Row(
            modifier = Modifier.padding(20.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            AppIconBadge(icon = R.drawable.ic_badge_globe)
            AppIconBadge(
                icon = R.drawable.ic_badge_font,
                tone = AppIconBadgeTone.Brand,
                size = AppIconBadgeSize.Medium,
            )
            AppIconBadge(
                icon = R.drawable.ic_badge_car,
                tone = AppIconBadgeTone.Blue,
            )
            AppIconBadge(
                icon = R.drawable.ic_badge_share,
                size = AppIconBadgeSize.Small,
            )
            AppIconBadge(
                icon = R.drawable.ic_badge_home,
                tone = AppIconBadgeTone.Brand,
                size = AppIconBadgeSize.ExtraSmall,
            )
        }
    }
}