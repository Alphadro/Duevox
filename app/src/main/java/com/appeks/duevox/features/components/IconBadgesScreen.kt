package com.appeks.duevox.features.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.appeks.duevox.R
import com.appeks.duevox.core.design.components.AppIconBadge
import com.appeks.duevox.core.design.components.AppIconBadgeShape
import com.appeks.duevox.core.design.components.AppIconBadgeSize
import com.appeks.duevox.core.design.components.AppIconBadgeTone
import com.appeks.duevox.core.design.theme.AppSpacing

/**
 * TODO: temporary showcase of the icon badge: the five rounded squares and the six circles of
 * the design references. The rounded squares use placeholder icons.
 */
@Composable
fun IconBadgesScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(AppSpacing.Lg),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.Sm),
    ) {
        // Rounded squares.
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

        // Circles.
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
}
