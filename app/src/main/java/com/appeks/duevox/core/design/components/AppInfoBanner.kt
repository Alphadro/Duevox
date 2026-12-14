package com.appeks.duevox.core.design.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalLayoutDirection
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
import com.appeks.duevox.core.design.theme.infoBannerGradient

/**
 * Info banner: a tappable full-width pill card that announces something ("New Update is
 * available. Tap to learn more") and opens it on click.
 *
 * From the start: the [icon], a thin divider line, the [text], and a chevron at the end. The
 * card is [AppDimensions.InfoBannerHeight] tall; its fill is `brandPrimary` fading
 * horizontally and its stroke is `brandPrimary` at low opacity. The divider is `brandPrimary`
 * too. The text is `textButton` in `contentPrimary`.
 *
 * Give it a width through [modifier] (usually `fillMaxWidth()`); without one it follows the
 * content. The touch target is at least 48dp tall, as for the chips.
 *
 * @param icon decorative, drawn in `brandPrimary`; the text carries the meaning for screen
 * readers.
 */
@Composable
fun AppInfoBanner(
    text: String,
    onClick: () -> Unit,
    @DrawableRes icon: Int,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.appColors
    val layoutDirection = LocalLayoutDirection.current

    // Outer box: the 48dp touch target. Inner row: the visible card.
    Box(
        modifier = modifier.minimumInteractiveComponentSize(),
        contentAlignment = Alignment.Center,
        propagateMinConstraints = true,
    ) {
        Row(
            modifier = Modifier
                .height(AppDimensions.InfoBannerHeight)
                .clip(AppShapes.InfoBanner)
                .background(colors.infoBannerGradient(layoutDirection))
                // Modifier.border draws inside the shape bounds, above the content.
                .border(
                    AppDimensions.InfoBannerBorderWidth,
                    colors.brandPrimary.copy(alpha = AppOpacity.InfoBannerBorder),
                    AppShapes.InfoBanner,
                )
                .clickable(role = Role.Button, onClick = onClick),
            horizontalArrangement = Arrangement.spacedBy(AppSpacing.Sm),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                painter = painterResource(icon),
                contentDescription = null,
                tint = colors.brandPrimary,
                modifier = Modifier
                    .padding(start = AppSpacing.Sm)
                    .size(AppDimensions.InfoBannerIconSize),
            )
            Box(
                modifier = Modifier
                    .size(
                        width = AppDimensions.InfoBannerDividerWidth,
                        height = AppDimensions.InfoBannerDividerHeight,
                    )
                    .background(colors.brandPrimary.copy(alpha = AppOpacity.InfoBannerDivider)),
            )
            Text(
                text = text,
                style = MaterialTheme.appTypography.textButton,
                color = colors.contentPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f),
            )
            Icon(
                painter = painterResource(R.drawable.ic_chevron_right),
                contentDescription = null,
                tint = colors.contentPrimary,
                modifier = Modifier
                    .padding(end = AppSpacing.Md)
                    .size(AppDimensions.InfoBannerChevronSize),
            )
        }
    }
}
