package com.appeks.duevox.features.analytics.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import com.appeks.duevox.R
import com.appeks.duevox.core.design.components.AppTrendChart
import com.appeks.duevox.core.design.components.AppTrendPoint
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppOpacity
import com.appeks.duevox.core.design.theme.AppShapes
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography
import com.appeks.duevox.core.design.theme.softShadow

/** Direction of this month's spending against the previous month. */
enum class TrendChangeDirection {
    /** Less spent: a `successLight` badge with a down arrow. */
    Decrease,

    /** More spent: an `error` badge with an up arrow. */
    Increase,
}

/**
 * Monthly trends card of the Analytics screen: the [title] and a change badge on one row,
 * and under them a trend chart of this month against the previous one.
 *
 * - **Size:** [AppDimensions.TrendsCardHeight] as a minimum, so the card can grow with large
 *   font scales. The chart keeps [AppDimensions.TrendsChartHeight].
 * - **Spacing:** [AppDimensions.TrendsCardVerticalPadding] above and below, [AppSpacing.Lg] at
 *   the sides, and [AppDimensions.TrendsHeaderChartGap] between the header row and the chart.
 * - **Surface:** `backgroundPrimary` with the thin `border` and the shared soft shadow, like the
 *   other cards, with [AppShapes.Card] corners.
 *
 * The selected circle of the chart is UI state of this card and survives rotation.
 *
 * @param changePercent formatted size of the change against the previous month, for example
 * "5.2%". The badge adds the words "less" or "more" and the matching color and arrow from
 * [changeDirection].
 * @param previousValues values of the previous month, on the same scale as the points.
 * @param chartDescription summary of the chart for screen readers.
 */
@Composable
fun MonthlyTrendsCard(
    title: String,
    changePercent: String,
    changeDirection: TrendChangeDirection,
    points: List<AppTrendPoint>,
    previousValues: List<Float>,
    chartDescription: String,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.appColors
    var selectedIndex by rememberSaveable { mutableStateOf<Int?>(null) }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = AppDimensions.TrendsCardHeight)
            .softShadow(AppShapes.Card, colors.contentPrimary)
            .clip(AppShapes.Card)
            .background(colors.backgroundPrimary)
            .border(AppDimensions.ChipBorderWidth, colors.border, AppShapes.Card)
            .padding(
                horizontal = AppSpacing.Lg,
                vertical = AppDimensions.TrendsCardVerticalPadding,
            ),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(AppSpacing.Xs),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = title,
                style = MaterialTheme.appTypography.cardTitle,
                color = colors.contentPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .weight(1f)
                    .semantics { heading() },
            )
            TrendChangeBadge(percent = changePercent, direction = changeDirection)
        }
        AppTrendChart(
            points = points,
            previousValues = previousValues,
            selectedIndex = selectedIndex,
            onSelectedIndexChange = { selectedIndex = it },
            description = chartDescription,
            modifier = Modifier
                .padding(top = AppDimensions.TrendsHeaderChartGap)
                .fillMaxWidth()
                .height(AppDimensions.TrendsChartHeight),
        )
    }
}

/**
 * Pill with an arrow and a `contentPrimary` text on a tinted background at [AppOpacity.TonalFill].
 * The arrow and the tint are `successLight` with a down arrow for [TrendChangeDirection.Decrease],
 * and `error` with an up arrow for [TrendChangeDirection.Increase]. It is not an `AppTag`,
 * because a tag colors the text and the icon alike.
 */
@Composable
private fun TrendChangeBadge(
    percent: String,
    direction: TrendChangeDirection,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.appColors
    val tone = when (direction) {
        TrendChangeDirection.Decrease -> colors.successLight
        TrendChangeDirection.Increase -> colors.error
    }
    val icon = when (direction) {
        TrendChangeDirection.Decrease -> R.drawable.ic_arrow_down
        TrendChangeDirection.Increase -> R.drawable.ic_arrow_rise
    }
    val text = stringResource(
        when (direction) {
            TrendChangeDirection.Decrease -> R.string.monthly_trends_change_less
            TrendChangeDirection.Increase -> R.string.monthly_trends_change_more
        },
        percent,
    )

    Row(
        modifier = modifier
            .heightIn(min = AppDimensions.TrendsBadgeHeight)
            .background(tone.copy(alpha = AppOpacity.TonalFill), AppShapes.Tag)
            .padding(horizontal = AppDimensions.TagHorizontalPadding),
        horizontalArrangement = Arrangement.spacedBy(AppDimensions.TagContentSpacing),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            painter = painterResource(icon),
            contentDescription = null,
            tint = tone,
            modifier = Modifier.size(AppDimensions.TrendsBadgeIconSize),
        )
        Text(
            text = text,
            style = MaterialTheme.appTypography.textButton,
            color = colors.contentPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f, fill = false),
        )
    }
}
