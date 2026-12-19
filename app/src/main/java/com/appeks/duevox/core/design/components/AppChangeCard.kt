package com.appeks.duevox.core.design.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import com.appeks.duevox.R
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppShapes
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography
import com.appeks.duevox.core.design.theme.softShadow
import java.text.NumberFormat

/** Direction of the change shown by an [AppChangeCard]. */
enum class AppChangeDirection {
    /** The value went up: `error` color and a rise arrow. */
    Increase,

    /** The value went down: `successLight` color and a down arrow. */
    Decrease,
}

/**
 * Change card (Analytics): a display-only card that shows how the price of a category changed,
 * for example "Subscriptions $104.99 ↑ 2% increase".
 *
 * - **Card:** [AppDimensions.ChangeCardHeight] tall (a minimum, so it can grow with large font
 *   scales), `surface` fill, [AppShapes.Card] corners and the shared soft shadow, like
 *   [AppCountCard]. The reference width is 176dp; the card takes its width from [modifier]
 *   (usually `Modifier.weight(1f)` in a row).
 * - **Leading square:** an icon badge or a bundled image, see [AppTransactionLeading].
 *   [AppDimensions.ChangeCardLeadingSize] wide and high, with the same
 *   [AppDimensions.ChangeCardLeadingInset] margin on the start, top and bottom sides.
 * - **Texts**, [AppDimensions.ChangeCardContentSpacing] after the square, top to bottom:
 *   the [title] in `setItemSubtitle`, the [amount] in `cardTitle` (both `contentPrimary`) and the
 *   change line in `textButton`, with an arrow before it. The change line is `error` for
 *   [AppChangeDirection.Increase] and `successLight` for [AppChangeDirection.Decrease].
 *
 * The card has no click action. Its texts are read by screen readers as one item.
 *
 * @param title name of the category; it is data, not a fixed UI string.
 * @param amount the already formatted amount, for example "$104.99".
 * @param changePercent how much the amount changed, in whole percent and without a sign.
 */
@Composable
fun AppChangeCard(
    title: String,
    amount: String,
    changePercent: Int,
    direction: AppChangeDirection,
    leading: AppTransactionLeading,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.appColors
    val typography = MaterialTheme.appTypography
    val percentFormat = remember { NumberFormat.getPercentInstance() }

    val changeColor = when (direction) {
        AppChangeDirection.Increase -> colors.error
        AppChangeDirection.Decrease -> colors.successLight
    }
    val changeIcon = when (direction) {
        AppChangeDirection.Increase -> R.drawable.ic_arrow_rise
        AppChangeDirection.Decrease -> R.drawable.ic_arrow_down
    }
    val changeText = stringResource(
        when (direction) {
            AppChangeDirection.Increase -> R.string.change_card_increase
            AppChangeDirection.Decrease -> R.string.change_card_decrease
        },
        percentFormat.format(changePercent / PercentBase),
    )

    Row(
        modifier = modifier
            .heightIn(min = AppDimensions.ChangeCardHeight)
            .softShadow(AppShapes.Card, colors.contentPrimary)
            .clip(AppShapes.Card)
            .background(colors.surface)
            .semantics(mergeDescendants = true) {}
            .padding(horizontal = AppDimensions.ChangeCardLeadingInset),
        horizontalArrangement = Arrangement.spacedBy(AppDimensions.ChangeCardContentSpacing),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        ChangeCardLeading(leading)
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.Center,
        ) {
            Text(
                text = title,
                style = typography.setItemSubtitle,
                color = colors.contentPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = amount,
                style = typography.cardTitle,
                color = colors.contentPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Row(
                horizontalArrangement = Arrangement.spacedBy(AppDimensions.ChangeCardArrowGap),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                // Decorative: the text next to it says whether the price rose or dropped.
                Icon(
                    painter = painterResource(changeIcon),
                    contentDescription = null,
                    tint = changeColor,
                    modifier = Modifier.size(AppDimensions.ChangeCardArrowSize),
                )
                Text(
                    text = changeText,
                    style = typography.textButton,
                    color = changeColor,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f, fill = false),
                )
            }
        }
    }
}

/**
 * The leading square of the card. It is one dp larger than the 45dp frame of a transaction card,
 * because the card height and the 12dp margins decide its size.
 */
@Composable
private fun ChangeCardLeading(leading: AppTransactionLeading) {
    when (leading) {
        is AppTransactionLeading.Icon -> AppIconBadge(
            icon = leading.icon,
            tone = leading.tone,
            size = AppIconBadgeSize.Large,
            // A fixed size set here wins over the preset size of the badge.
            modifier = Modifier.size(AppDimensions.ChangeCardLeadingSize),
        )

        // Decorative: the title next to it names the category.
        is AppTransactionLeading.Image -> Image(
            painter = painterResource(leading.image),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(AppDimensions.ChangeCardLeadingSize)
                .clip(AppShapes.ItemImage),
        )
    }
}

/** Divisor that turns a whole percent (2) into the fraction the percent formatter expects (0.02). */
private const val PercentBase = 100.0