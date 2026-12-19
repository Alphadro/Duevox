package com.appeks.duevox.core.design.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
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
 * One provider row of an [AppProviderCard]. Both kinds share the title and the leading frame
 * ([leading]: an icon badge or a bundled logo, see [AppTransactionLeading]) and differ in the
 * line under the title.
 */
sealed interface AppProviderItem {
    /** The provider name; it is data (typed by the user), not a UI string. */
    val title: String
    val leading: AppTransactionLeading

    /**
     * A provider that cost more than last month: "↑14% higher than last month (+$15.50)", with
     * the percent in `error`.
     *
     * @param percent how much higher the cost is, in whole percent.
     * @param extraAmount the already formatted extra cost, for example "$15.50" (without a sign).
     */
    data class Overspend(
        override val title: String,
        override val leading: AppTransactionLeading,
        val percent: Int,
        val extraAmount: String,
    ) : AppProviderItem

    /**
     * An inactive provider that can be cancelled: "Saving potential: $15.99/mo", with a Cancel
     * button at the end of the row.
     *
     * @param savingAmount the already formatted monthly saving, for example "$15.99".
     */
    data class Inactive(
        override val title: String,
        override val leading: AppTransactionLeading,
        val savingAmount: String,
    ) : AppProviderItem
}

/**
 * Provider card (Analytics): a short list of providers worth a look, either because they cost
 * more than last month ([AppProviderItem.Overspend]) or because they are inactive and can be
 * cancelled ([AppProviderItem.Inactive]). The kinds can be mixed in any order.
 *
 * - **Items:** at least one and at most 3, in the order given. Items past 3 are ignored and an
 *   empty list draws nothing.
 * - **Row:** a 45dp leading frame, [AppDimensions.ProviderItemContentSpacing] of space, then the
 *   title in `setItemTitle` over one line in `textButton`; all text is `contentPrimary`, except
 *   an overspend row, whose rise arrow and percent are `error`. An inactive row ends with the
 *   Cancel button of [AppSwipeActionButton] with a trash can icon
 *   ([AppDimensions.ProviderCancelButtonWidth] wide, as tall as the leading frame).
 * - **Divider:** a line between two rows, [AppDimensions.ProviderDividerWidth] wide and
 *   [AppDimensions.ProviderDividerHeight] high, in `brandPrimary` at [AppOpacity.ProviderDivider].
 *   It starts [AppDimensions.ProviderDividerStartInset] from the start edge of the rows, a little
 *   after the leading frame, and is cut short if the card is narrower.
 * - **Card:** [AppShapes.Card] corners, `backgroundPrimary` with the thin `border` and the
 *   shared soft shadow (the same surface as [AppSpendingBreakdownCard]).
 * - **Height:** it wraps its rows: [AppDimensions.ProviderCardPadding] above and below and
 *   [AppSpacing.Xs] between rows (the divider sits in that gap). Two rows are 126dp tall, as in
 *   the reference.
 *
 * TODO(designer): the owner asked for a 126dp card with up to 3 rows, but three 45dp rows cannot
 *  fit in 126dp. Today 1 row is 73dp, 2 rows are 126dp and 3 rows are 179dp. Confirm the rule.
 *
 * @param onCancelClick called with the row whose Cancel button was clicked.
 */
@Composable
fun AppProviderCard(
    items: List<AppProviderItem>,
    onCancelClick: (AppProviderItem.Inactive) -> Unit,
    modifier: Modifier = Modifier,
) {
    val shown = items.take(MaxItems)
    if (shown.isEmpty()) return

    val colors = MaterialTheme.appColors
    val percentFormat = remember { NumberFormat.getPercentInstance() }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .softShadow(AppShapes.Card, colors.contentPrimary)
            .clip(AppShapes.Card)
            .background(colors.backgroundPrimary)
            .border(AppDimensions.ChipBorderWidth, colors.border, AppShapes.Card)
            .padding(AppDimensions.ProviderCardPadding),
    ) {
        shown.forEachIndexed { index, item ->
            if (index > 0) ProviderDivider()
            ProviderRow(
                item = item,
                percentFormat = percentFormat,
                onCancelClick = onCancelClick,
            )
        }
    }
}

@Composable
private fun ProviderRow(
    item: AppProviderItem,
    percentFormat: NumberFormat,
    onCancelClick: (AppProviderItem.Inactive) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.appColors
    val typography = MaterialTheme.appTypography

    val title = when (item) {
        is AppProviderItem.Overspend -> item.title
        is AppProviderItem.Inactive -> stringResource(R.string.provider_inactive_title, item.title)
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = AppIconBadgeSize.Large.dimension),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        TransactionLeadingFrame(item.leading)
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = AppDimensions.ProviderItemContentSpacing),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.Xxs),
        ) {
            Text(
                text = title,
                style = typography.setItemTitle,
                color = colors.contentPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            when (item) {
                is AppProviderItem.Overspend -> Row(
                    horizontalArrangement = Arrangement.spacedBy(AppDimensions.ProviderRiseIconGap),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    // Decorative: the text next to it says the cost is higher.
                    Icon(
                        painter = painterResource(R.drawable.ic_arrow_rise),
                        contentDescription = null,
                        tint = colors.error,
                        modifier = Modifier.size(AppDimensions.ProviderRiseIconSize),
                    )
                    Text(
                        text = overspendDetail(item, percentFormat),
                        style = typography.textButton,
                        color = colors.contentPrimary,
                        maxLines = DetailMaxLines,
                        overflow = TextOverflow.Ellipsis,
                    )
                }

                is AppProviderItem.Inactive -> Text(
                    text = stringResource(R.string.provider_inactive_detail, item.savingAmount),
                    style = typography.textButton,
                    color = colors.contentPrimary,
                    maxLines = DetailMaxLines,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
        if (item is AppProviderItem.Inactive) {
            AppSwipeActionButton(
                type = AppSwipeActionType.Cancel,
                icon = R.drawable.ic_swipe_action_trash,
                onClick = { onCancelClick(item) },
                // A fixed size set here wins over the default swipe button width.
                modifier = Modifier
                    .padding(start = AppSpacing.Xs)
                    .size(
                        width = AppDimensions.ProviderCancelButtonWidth,
                        height = AppIconBadgeSize.Large.dimension,
                    ),
            )
        }
    }
}

/**
 * The line of an overspend row, with its percent ("14%") in `error`. The percent is found in
 * the finished text, so a translation may move it anywhere in the sentence.
 */
@Composable
private fun overspendDetail(
    item: AppProviderItem.Overspend,
    percentFormat: NumberFormat,
): AnnotatedString {
    val errorColor = MaterialTheme.appColors.error
    val percentText = percentFormat.format(item.percent / PercentBase)
    val text = stringResource(R.string.provider_overspend_detail, percentText, item.extraAmount)
    return remember(text, percentText, errorColor) {
        buildAnnotatedString {
            append(text)
            val start = text.indexOf(percentText)
            if (start >= 0) {
                addStyle(SpanStyle(color = errorColor), start, start + percentText.length)
            }
        }
    }
}

/**
 * The gap between two rows with the divider centered in it. The line is decorative, so it has no
 * semantics.
 */
@Composable
private fun ProviderDivider(modifier: Modifier = Modifier) {
    val colors = MaterialTheme.appColors
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(AppSpacing.Xs),
        contentAlignment = Alignment.CenterStart,
    ) {
        Box(
            modifier = Modifier
                .padding(start = AppDimensions.ProviderDividerStartInset)
                .width(AppDimensions.ProviderDividerWidth)
                .height(AppDimensions.ProviderDividerHeight)
                .background(colors.brandPrimary.copy(alpha = AppOpacity.ProviderDivider)),
        )
    }
}

/** Most rows the card shows. Specified by the owner. */
private const val MaxItems = 3

/** Lines the text under the title may use before it is cut, so large font scales never overflow. */
private const val DetailMaxLines = 2

/** Divisor that turns a whole percent (14) into the fraction the percent formatter expects (0.14). */
private const val PercentBase = 100.0
