package com.appeks.duevox.core.design.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import com.appeks.duevox.R
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppOpacity
import com.appeks.duevox.core.design.theme.AppShapes
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography
import com.appeks.duevox.core.design.theme.softShadow
import java.text.NumberFormat

/**
 * Count card: a tappable card that shows an icon, a [title] and a [count], and opens the list
 * behind them on click ("Subscriptions 3", "Bills 2").
 *
 * From the start: a circular [AppIconBadge] ([AppDimensions.IconBadgeSizeCompact]) centered
 * vertically, [AppDimensions.CountCardContentSpacing], then the title (`setItemSubtitle`) above
 * the count (`screenTitle`), and a chevron at the end. The title and the chevron use
 * `contentPrimary` at [AppOpacity.CountCardSecondaryContent]; the count uses `contentPrimary`.
 * The fill is `surface`, the corners are [AppShapes.Card] and the shadow is the shared soft one.
 *
 * The height is a minimum of [AppDimensions.CountCardHeight], so the card can grow with large
 * font scales. Give it a width through [modifier] (usually `Modifier.weight(1f)` in a row).
 *
 * @param icon drawable inside the badge, drawn in `onBrand`.
 * @param iconTone background of the icon badge; use one of the gradient tones.
 */
@Composable
fun AppCountCard(
    title: String,
    count: Int,
    @DrawableRes icon: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    iconTone: AppIconBadgeTone = AppIconBadgeTone.BrandGradient,
) {
    val colors = MaterialTheme.appColors
    val typography = MaterialTheme.appTypography
    val countText = remember(count) { NumberFormat.getIntegerInstance().format(count) }

    Row(
        modifier = modifier
            .heightIn(min = AppDimensions.CountCardHeight)
            .softShadow(AppShapes.Card, colors.contentPrimary)
            .clip(AppShapes.Card)
            .background(colors.surface)
            .clickable(role = Role.Button, onClick = onClick)
            .padding(horizontal = AppSpacing.Sm),
        horizontalArrangement = Arrangement.spacedBy(AppDimensions.CountCardContentSpacing),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        AppIconBadge(
            icon = icon,
            tone = iconTone,
            size = AppIconBadgeSize.Compact,
            shape = AppIconBadgeShape.Circle,
        )
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.Center,
        ) {
            Text(
                text = title,
                style = typography.setItemSubtitle,
                color = colors.contentPrimary.copy(alpha = AppOpacity.CountCardSecondaryContent),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = countText,
                style = typography.screenTitle,
                color = colors.contentPrimary,
                maxLines = 1,
            )
        }
        Icon(
            painter = painterResource(R.drawable.ic_chevron_right),
            contentDescription = null,
            tint = colors.contentPrimary.copy(alpha = AppOpacity.CountCardSecondaryContent),
            modifier = Modifier.size(AppDimensions.CountCardChevronSize),
        )
    }
}
