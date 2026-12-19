package com.appeks.duevox.core.design.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.appeks.duevox.R
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.AppTheme
import com.appeks.duevox.core.design.theme.ThemeMode
import com.appeks.duevox.core.design.theme.appColors

@Preview(name = "Light", widthDp = 360)
@Composable
private fun AppIconBadgeLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { AppIconBadgeGallery() }
}

@Preview(name = "Dark", widthDp = 360)
@Composable
private fun AppIconBadgeDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { AppIconBadgeGallery() }
}

// Icons are placeholders; screens pass their own drawables.
@Composable
private fun AppIconBadgeGallery() {
    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        Column(
            modifier = Modifier.padding(AppSpacing.Lg),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.Sm),
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(AppSpacing.Sm),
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
                    tone = AppIconBadgeTone.Info,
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
                AppIconBadge(
                    icon = R.drawable.ic_badge_flame,
                    tone = AppIconBadgeTone.WarningTonal,
                )
            }
            Row(
                horizontalArrangement = Arrangement.spacedBy(AppSpacing.Sm),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                AppIconBadge(
                    icon = R.drawable.ic_badge_cart,
                    tone = AppIconBadgeTone.Brand,
                    size = AppIconBadgeSize.ExtraLarge,
                    shape = AppIconBadgeShape.Circle,
                )
                AppIconBadge(
                    icon = R.drawable.ic_badge_bill,
                    tone = AppIconBadgeTone.AccentGradient,
                    size = AppIconBadgeSize.Compact,
                    shape = AppIconBadgeShape.Circle,
                )
                AppIconBadge(
                    icon = R.drawable.ic_badge_bill_cost,
                    tone = AppIconBadgeTone.Success,
                    size = AppIconBadgeSize.Compact,
                    shape = AppIconBadgeShape.Circle,
                )
                AppIconBadge(
                    icon = R.drawable.ic_badge_update,
                    tone = AppIconBadgeTone.AccentTonal,
                    size = AppIconBadgeSize.Compact,
                    shape = AppIconBadgeShape.Circle,
                )
                AppIconBadge(
                    icon = R.drawable.ic_badge_calendar,
                    tone = AppIconBadgeTone.Brand,
                    size = AppIconBadgeSize.Compact,
                    shape = AppIconBadgeShape.Circle,
                )
                AppIconBadge(
                    icon = R.drawable.ic_badge_check,
                    tone = AppIconBadgeTone.Success,
                    size = AppIconBadgeSize.ExtraSmall,
                    shape = AppIconBadgeShape.Circle,
                )
            }
            Row(
                horizontalArrangement = Arrangement.spacedBy(AppSpacing.Sm),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                AppIconBadge(
                    icon = R.drawable.ic_chip_notification,
                    tone = AppIconBadgeTone.ErrorTonal,
                )
                AppIconBadge(
                    icon = R.drawable.ic_badge_calendar,
                    tone = AppIconBadgeTone.SuccessTonal,
                )
                // The icon keeps its own colors; only the badge fill comes from the tone.
                AppIconBadge(
                    icon = R.drawable.ic_badge_update,
                    tone = AppIconBadgeTone.Background,
                    tintIcon = false,
                )
            }
        }
    }
}
