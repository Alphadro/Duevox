package com.appeks.duevox.features.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.appeks.duevox.R
import com.appeks.duevox.core.design.components.AppIconBadge
import com.appeks.duevox.core.design.components.AppIconBadgeSize
import com.appeks.duevox.core.design.components.AppIconBadgeTone

/** TODO: temporary showcase of the icon badge (the five samples of the design reference). */
@Composable
fun IconBadgesScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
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