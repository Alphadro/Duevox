package com.appeks.duevox.features.analytics.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.ui.layout.ContentScale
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

/**
 * AI projection card of the Analytics screen: an image tile at the start, a [title] and a
 * [body] text beside it, and a chevron at the end, all over an image background.
 *
 * - **Size:** [AppDimensions.AiProjectionCardHeight] as a minimum, so the card can grow with
 *   large font scales, with [AppShapes.Card] corners and the shared soft shadow.
 * - **Background:** `img_ai_projection_bg`, scaled to fill the card and cropped.
 * - **Tile:** `img_ai_projection_icon` at [AppDimensions.AiProjectionIconSize], with
 *   [AppDimensions.AiProjectionCardPadding] from the card at the start, top and bottom. The
 *   image is drawn as it is, so its rounded shape belongs to the asset.
 * - **Text:** the title uses `spendingItemTitle` and the body `textButton`, both in `onBrand`.
 *   The body is never cut off.
 * - **Chevron:** `onBrand` at [AppOpacity.AiProjectionChevron].
 *
 * The whole card is one button. Its images are decorative: the texts carry the meaning.
 *
 * @param body formatted text, for example "Based on your behavior, next month's estimate is
 * $310.00 (expected $38.50 drop)".
 */
@Composable
fun AiProjectionCard(
    title: String,
    body: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.appColors
    val typography = MaterialTheme.appTypography

    Box(
        modifier = modifier
            .fillMaxWidth()
            .softShadow(AppShapes.Card, colors.contentPrimary)
            .clip(AppShapes.Card)
            // Opaque base under the image: the soft shadow is drawn behind the card.
            .background(colors.brandPrimary)
            .clickable(role = Role.Button, onClick = onClick),
    ) {
        Image(
            painter = painterResource(R.drawable.img_ai_projection_bg),
            contentDescription = null,
            // Follows the card size without influencing it.
            modifier = Modifier.matchParentSize(),
            contentScale = ContentScale.Crop,
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = AppDimensions.AiProjectionCardHeight)
                .padding(AppDimensions.AiProjectionCardPadding),
            horizontalArrangement = Arrangement.spacedBy(AppSpacing.Sm),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Image(
                painter = painterResource(R.drawable.img_ai_projection_icon),
                contentDescription = null,
                modifier = Modifier.size(AppDimensions.AiProjectionIconSize),
            )
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(AppSpacing.Xxs),
            ) {
                Text(
                    text = title,
                    style = typography.spendingItemTitle,
                    color = colors.onBrand,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = body,
                    style = typography.textButton,
                    color = colors.onBrand,
                )
            }
            Icon(
                painter = painterResource(R.drawable.ic_chevron_right),
                contentDescription = null,
                tint = colors.onBrand.copy(alpha = AppOpacity.AiProjectionChevron),
                modifier = Modifier.size(AppDimensions.AiProjectionChevronSize),
            )
        }
    }
}
