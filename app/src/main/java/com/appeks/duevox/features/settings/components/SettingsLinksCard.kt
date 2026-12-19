package com.appeks.duevox.features.settings.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import com.appeks.duevox.R
import com.appeks.duevox.core.design.components.AppIconBadge
import com.appeks.duevox.core.design.components.AppIconBadgeSize
import com.appeks.duevox.core.design.components.AppIconBadgeTone
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppOpacity
import com.appeks.duevox.core.design.theme.AppShapes
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography
import com.appeks.duevox.core.design.theme.softShadow

/**
 * Settings links card: one card that lists tappable rows, for example the "Privacy & About"
 * links of the Settings screen. Each row of [items] shows an icon badge, a title and a chevron.
 *
 * - **Card:** [AppDimensions.SettingsLinksCardHeight] tall (a minimum, so it can grow with
 *   large font scales), `surface` fill, [AppShapes.Card] corners and the shared soft shadow,
 *   like [com.appeks.duevox.core.design.components.AppSettingCard]. The content is
 *   [AppSpacing.Lg] from every edge.
 * - **Rows:** spread evenly from the top to the bottom of the card. Each one has a
 *   [AppIconBadgeSize.Compact] badge (`Brand` tone), the title in `buttonLabel` and the
 *   `contentPrimary` chevron at [AppOpacity.SettingCardForwardChevron].
 *
 * @param items the rows, from top to bottom.
 */
@Composable
fun SettingsLinksCard(
    items: List<SettingsLinkItem>,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.appColors

    Column(
        modifier = modifier
            .fillMaxWidth()
            .softShadow(AppShapes.Card, colors.contentPrimary)
            .clip(AppShapes.Card)
            .background(colors.surface)
            .heightIn(min = AppDimensions.SettingsLinksCardHeight)
            .padding(AppSpacing.Lg),
        verticalArrangement = Arrangement.SpaceBetween,
    ) {
        items.forEach { item -> SettingsLinkRow(item) }
    }
}

@Composable
private fun SettingsLinkRow(item: SettingsLinkItem) {
    val colors = MaterialTheme.appColors

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(AppShapes.ListItem)
            .clickable(role = Role.Button, onClick = item.onClick),
        horizontalArrangement = Arrangement.spacedBy(AppDimensions.SettingCardContentSpacing),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        AppIconBadge(
            icon = item.icon,
            tone = AppIconBadgeTone.Brand,
            size = AppIconBadgeSize.Compact,
        )
        Text(
            text = item.title,
            style = MaterialTheme.appTypography.buttonLabel,
            color = colors.contentPrimary,
            modifier = Modifier.weight(1f),
        )
        Icon(
            painter = painterResource(R.drawable.ic_chevron_right),
            contentDescription = null,
            tint = colors.contentPrimary.copy(alpha = AppOpacity.SettingCardForwardChevron),
            modifier = Modifier.size(AppDimensions.SettingCardChevronSize),
        )
    }
}
