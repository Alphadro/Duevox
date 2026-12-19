package com.appeks.duevox.core.design.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import com.appeks.duevox.core.design.theme.AppColors
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppOpacity
import com.appeks.duevox.core.design.theme.AppShapes
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.accentGradient
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography
import com.appeks.duevox.core.design.theme.brandGradient
import com.appeks.duevox.core.design.theme.softShadow
import com.appeks.duevox.core.design.theme.successGradient
import com.appeks.duevox.core.design.theme.warningGradient
import java.text.NumberFormat

/**
 * Color of one category of an [AppSpendingBreakdownCard]. The gradient fills the category's slice
 * of the chart; the matching flat color tints its legend badge. Each matches the Home count card
 * of that category.
 */
enum class AppSpendingTone {
    /** `brandGradient` and `brandPrimary` (Subscriptions). */
    Brand,

    /** `accentGradient` and `accent` (Bills). */
    Accent,

    /** `successGradient` and `success` (Installments). */
    Success,

    /** `warningGradient` and `warning` (Expirations). */
    Warning,
}

/** One legend row and chart slice: a [label] with its [percent] of the total. */
data class AppSpendingItem(
    val label: String,
    val percent: Int,
    @DrawableRes val icon: Int,
    val tone: AppSpendingTone,
)

/**
 * Spending breakdown card: a [title], the [total] in large type and a legend of [items] on the
 * start side, with a donut chart of the same items on the end side.
 *
 * - **Text:** the title uses `cardTitle`, the total `sheetTitleImage`, a legend label
 *   `buttonLabel` and a legend percent `spendingItemTitle`, all in `contentPrimary`.
 * - **Spacing:** [AppDimensions.SpendingTotalLegendGap] between the total and the first legend
 *   row; [AppDimensions.SpendingLegendLabelGap] between a legend badge and its label.
 * - **Legend row:** a [AppDimensions.SpendingLegendBadgeSize] square badge with
 *   [AppShapes.SpendingLegendBadge] corners, the category color at
 *   [AppOpacity.SpendingLegendBadgeFill] behind the item's icon in that color; then the label,
 *   and the percent at the end. The label and the percent are centered vertically on the badge.
 *   The chart is decorative; the legend carries the data for screen
 *   readers.
 * - **Chart:** a three-dimensional [AppDonutChart], seen from the bottom-right, with rounded
 *   slices separated by a small gap.
 * - **Surface:** `backgroundPrimary` with the thin `border` and the shared soft shadow, the same
 *   as the Home monthly expenses card, with [AppShapes.Card] corners.
 *
 * The height is a minimum of [AppDimensions.SpendingCardHeight], so the card can grow with
 * large font scales. Give it a width through [modifier].
 *
 * @param total formatted amount, for example "€345.50".
 * @param items categories in drawing order, clockwise from the top. Slices are sized by
 * [AppSpendingItem.percent] relative to the sum of all percents.
 */
@Composable
fun AppSpendingBreakdownCard(
    title: String,
    total: String,
    items: List<AppSpendingItem>,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.appColors
    val typography = MaterialTheme.appTypography
    val percentFormat = remember { NumberFormat.getPercentInstance() }
    val slices = items.map { AppDonutSlice(it.percent.toFloat(), colors.gradientOf(it.tone)) }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = AppDimensions.SpendingCardHeight)
            .softShadow(AppShapes.Card, colors.contentPrimary)
            .clip(AppShapes.Card)
            .background(colors.backgroundPrimary)
            .border(AppDimensions.ChipBorderWidth, colors.border, AppShapes.Card)
            .padding(horizontal = AppSpacing.Xl, vertical = AppSpacing.Md),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(AppSpacing.Md),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = typography.cardTitle,
                    color = colors.contentPrimary,
                )
                Text(
                    text = total,
                    style = typography.sheetTitleImage,
                    color = colors.contentPrimary,
                    maxLines = 1,
                    modifier = Modifier.padding(
                        top = AppSpacing.Xxs,
                        bottom = AppDimensions.SpendingTotalLegendGap,
                    ),
                )
                Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.Xxs)) {
                    items.forEach { item ->
                        LegendRow(
                            item = item,
                            percentText = percentFormat.format(item.percent / PercentBase),
                        )
                    }
                }
            }
            AppDonutChart(
                slices = slices,
                thickness = AppDimensions.SpendingChartThickness,
                depth = AppDimensions.SpendingChartDepth,
                sliceCornerRadius = AppDimensions.SpendingChartSliceCornerRadius,
                sliceGap = AppDimensions.SpendingChartSliceGap,
                depthColor = colors.contentPrimary,
                modifier = Modifier.size(AppDimensions.SpendingChartSize),
            )
        }
    }
}

@Composable
private fun LegendRow(
    item: AppSpendingItem,
    percentText: String,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.appColors
    val typography = MaterialTheme.appTypography
    val toneColor = colors.colorOf(item.tone)

    Row(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = AppDimensions.SpendingLegendBadgeSize)
            .semantics(mergeDescendants = true) {},
        horizontalArrangement = Arrangement.spacedBy(AppDimensions.SpendingLegendLabelGap),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(AppDimensions.SpendingLegendBadgeSize)
                .background(
                    toneColor.copy(alpha = AppOpacity.SpendingLegendBadgeFill),
                    AppShapes.SpendingLegendBadge,
                ),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                painter = painterResource(item.icon),
                contentDescription = null,
                tint = toneColor,
                modifier = Modifier.size(AppDimensions.SpendingLegendIconSize),
            )
        }
        Text(
            text = item.label,
            style = typography.buttonLabel,
            color = colors.contentPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier
                .weight(1f)
                .align(Alignment.CenterVertically),
        )
        Text(
            text = percentText,
            style = typography.spendingItemTitle,
            color = colors.contentPrimary,
            maxLines = 1,
            modifier = Modifier.align(Alignment.CenterVertically),
        )
    }
}

private fun AppColors.gradientOf(tone: AppSpendingTone): Brush = when (tone) {
    AppSpendingTone.Brand -> brandGradient
    AppSpendingTone.Accent -> accentGradient
    AppSpendingTone.Success -> successGradient
    AppSpendingTone.Warning -> warningGradient
}

private fun AppColors.colorOf(tone: AppSpendingTone): Color = when (tone) {
    AppSpendingTone.Brand -> brandPrimary
    AppSpendingTone.Accent -> accent
    AppSpendingTone.Success -> success
    AppSpendingTone.Warning -> warning
}

/** Divisor that turns a whole percent (30) into the fraction the percent formatter expects (0.30). */
private const val PercentBase = 100.0