package com.appeks.duevox.core.design.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import com.appeks.duevox.R
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppShapes
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography

/**
 * Selector chip: a tappable pill that shows the current value of a choice (currency, period,
 * ...). Tapping it is meant to open a dropdown or bottom sheet; this component only reports
 * the click, the caller owns what opens and where.
 *
 * Variants:
 * - text + trailing icon (default: chevron down)
 * - [leadingImage] + text + trailing icon, e.g. a country flag
 *
 * Card style (fill, border, shadow, height) comes from [AppChipContainer]. Text is
 * `buttonLabel` in `contentPrimary`.
 *
 * @param leadingImage drawable shown as-is (NOT tinted, clipped to a circle), e.g. a flag.
 * @param trailingIcon icon tinted with the content color; pass null to hide it.
 */
@Composable
fun AppSelectorChip(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    @DrawableRes leadingImage: Int? = null,
    @DrawableRes trailingIcon: Int? = R.drawable.ic_chevron_down,
) {
    AppChipContainer(
        onClick = onClick,
        contentColor = MaterialTheme.appColors.contentPrimary,
        modifier = modifier,
    ) {
        leadingImage?.let {
            Image(
                painter = painterResource(it),
                // Decorative: the text next to it already names the value.
                contentDescription = null,
                modifier = Modifier
                    .size(AppDimensions.ChipImageSize)
                    .clip(AppShapes.ChipImage),
            )
        }
        Text(
            text = text,
            style = MaterialTheme.appTypography.buttonLabel,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f, fill = false),
        )
        trailingIcon?.let {
            Icon(
                painter = painterResource(it),
                contentDescription = null,
                modifier = Modifier.size(AppDimensions.ChipArrowIconSize),
            )
        }
    }
}
