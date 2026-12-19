package com.appeks.duevox.core.design.components

import androidx.annotation.DrawableRes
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
import com.appeks.duevox.core.design.theme.AppShapes
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography
import com.appeks.duevox.core.design.theme.softShadow

/**
 * Promo card: a tappable card over an image [background], with a small [image] at the start,
 * a [title] and a [body] beside it, and a chevron at the end. For example, the "Widget
 * Customizer Studio" card of the Settings screen.
 *
 * - **Card:** [AppDimensions.PromoCardHeight] tall (a minimum, so it can grow with large font
 *   scales), [AppShapes.Card] corners and the shared soft shadow. The [background] is scaled
 *   to fill the card and cropped.
 * - **Image:** [AppDimensions.PromoCardImageSize], [AppDimensions.PromoCardHorizontalInset]
 *   from the start edge. It is drawn as it is, so its shape belongs to the asset.
 * - **Texts**, [AppDimensions.PromoCardContentSpacing] after the image: the [title] in
 *   `setItemTitle` above the [body] in `textButton`, both `onBrand`.
 * - **Chevron:** `onBrand`, at the end of the card, [AppDimensions.SettingCardChevronSize] like
 *   every chevron of the Settings screen.
 *
 * The whole card is one button. Its images are decorative: the texts carry the meaning.
 */
@Composable
fun AppPromoCard(
    title: String,
    body: String,
    @DrawableRes background: Int,
    @DrawableRes image: Int,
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
            painter = painterResource(background),
            contentDescription = null,
            // Follows the card size without influencing it.
            modifier = Modifier.matchParentSize(),
            contentScale = ContentScale.Crop,
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = AppDimensions.PromoCardHeight)
                // TODO(designer): the end margin is not specified; it mirrors the start inset.
                .padding(horizontal = AppDimensions.PromoCardHorizontalInset),
            horizontalArrangement = Arrangement.spacedBy(AppDimensions.PromoCardContentSpacing),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Image(
                painter = painterResource(image),
                contentDescription = null,
                modifier = Modifier.size(AppDimensions.PromoCardImageSize),
            )
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(AppSpacing.Xxs),
            ) {
                Text(
                    text = title,
                    style = typography.setItemTitle,
                    color = colors.onBrand,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                // Never cut off: it grows to more lines on large font scales.
                Text(
                    text = body,
                    style = typography.textButton,
                    color = colors.onBrand,
                )
            }
            Icon(
                painter = painterResource(R.drawable.ic_chevron_right),
                contentDescription = null,
                tint = colors.onBrand,
                modifier = Modifier.size(AppDimensions.SettingCardChevronSize),
            )
        }
    }
}