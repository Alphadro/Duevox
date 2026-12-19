package com.appeks.duevox.features.analytics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.appeks.duevox.R
import com.appeks.duevox.core.common.MainHeaderSampleData
import com.appeks.duevox.core.design.components.AppChangeCard
import com.appeks.duevox.core.design.components.AppChangeDirection
import com.appeks.duevox.core.design.components.AppCurrencyShare
import com.appeks.duevox.core.design.components.AppCurrencyShareBar
import com.appeks.duevox.core.design.components.AppMainTopBar
import com.appeks.duevox.core.design.components.AppProviderCard
import com.appeks.duevox.core.design.components.AppSectionHeader
import com.appeks.duevox.core.design.components.AppSelectorChip
import com.appeks.duevox.core.design.components.AppSpendingBreakdownCard
import com.appeks.duevox.core.design.components.AppSpendingItem
import com.appeks.duevox.core.design.components.AppSpendingTone
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography
import com.appeks.duevox.features.analytics.components.AiProjectionCard
import com.appeks.duevox.features.analytics.components.MonthlyTrendsCard

/**
 * Analytics screen. So far it has the main header, the title row with the period selector, the
 * spending breakdown card, the top-currencies bar, the providers card, the monthly trends card,
 * the AI projection card and the "Top Expenses" section with its two change cards at the end.
 *
 * TODO: the rest of the screen is not designed yet.
 */
@Composable
fun AnalyticsScreen(modifier: Modifier = Modifier) {
    val items = listOf(
        AppSpendingItem(
            label = stringResource(R.string.spending_breakdown_subs),
            percent = AnalyticsSampleData.SubscriptionsPercent,
            icon = R.drawable.ic_badge_subscriptions,
            tone = AppSpendingTone.Brand,
        ),
        AppSpendingItem(
            label = stringResource(R.string.home_bills),
            percent = AnalyticsSampleData.BillsPercent,
            icon = R.drawable.ic_badge_bill,
            tone = AppSpendingTone.Accent,
        ),
        AppSpendingItem(
            label = stringResource(R.string.home_installments),
            percent = AnalyticsSampleData.InstallmentsPercent,
            icon = R.drawable.ic_badge_calendar,
            tone = AppSpendingTone.Success,
        ),
        AppSpendingItem(
            label = stringResource(R.string.home_expirations),
            percent = AnalyticsSampleData.ExpirationsPercent,
            icon = R.drawable.ic_tag_clock,
            tone = AppSpendingTone.Warning,
        ),
    )

    // The codes are the strings of the currency rows of the selectable list.
    val currencyShares = listOf(
        AppCurrencyShare(
            code = stringResource(R.string.list_sample_eur),
            percent = AnalyticsSampleData.EurPercent,
            amount = AnalyticsSampleData.EurAmount,
        ),
        AppCurrencyShare(
            code = stringResource(R.string.list_sample_usd),
            percent = AnalyticsSampleData.UsdPercent,
            amount = AnalyticsSampleData.UsdAmount,
        ),
        AppCurrencyShare(
            code = stringResource(R.string.list_sample_gbp),
            percent = AnalyticsSampleData.GbpPercent,
            amount = AnalyticsSampleData.GbpAmount,
        ),
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            // Same margins as Home: the header chips already add a 48dp touch target.
            .padding(
                start = AppSpacing.Lg,
                end = AppSpacing.Lg,
                top = AppSpacing.Xs,
                bottom = AppSpacing.Lg,
            ),
    ) {
        AppMainTopBar(notificationCount = MainHeaderSampleData.NotificationCount)
        AnalyticsTitleRow(
            // Same visible gap under the main header as every other main screen.
            modifier = Modifier.padding(top = AppDimensions.MainHeaderContentPadding),
        )
        AppSpendingBreakdownCard(
            title = stringResource(R.string.spending_breakdown_title),
            total = AnalyticsSampleData.TotalSpending,
            items = items,
            modifier = Modifier.padding(top = AppDimensions.MainHeaderContentPadding),
        )
        AppCurrencyShareBar(
            items = currencyShares,
            modifier = Modifier.padding(top = AnalyticsSectionSpacing),
        )
        Text(
            text = stringResource(R.string.analytics_alerts_and_spikes),
            style = MaterialTheme.appTypography.spendingItemTitle,
            color = MaterialTheme.appColors.contentPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier
                .padding(top = AnalyticsSectionSpacing)
                .semantics { heading() },
        )
        // TODO: Cancel has no destination in the agreed scope yet, so it does nothing.
        AppProviderCard(
            items = AnalyticsSampleData.Providers,
            onCancelClick = {},
            modifier = Modifier.padding(top = AnalyticsSectionSpacing),
        )
        // TODO: the position of this card on the screen is not confirmed by the design yet.
        MonthlyTrendsCard(
            title = stringResource(R.string.monthly_trends_title),
            changePercent = AnalyticsSampleData.TrendChangePercent,
            changeDirection = AnalyticsSampleData.TrendDirection,
            points = AnalyticsSampleData.TrendPoints,
            previousValues = AnalyticsSampleData.TrendPreviousValues,
            chartDescription = stringResource(R.string.monthly_trends_chart_description),
            modifier = Modifier.padding(top = AnalyticsSectionSpacing),
        )
        // TODO: the AI projection has no destination in the agreed scope yet, so it does nothing.
        AiProjectionCard(
            title = stringResource(R.string.ai_projection_title),
            body = stringResource(
                R.string.ai_projection_body,
                AnalyticsSampleData.AiProjectionEstimate,
                AnalyticsSampleData.AiProjectionDrop,
            ),
            onClick = {},
            modifier = Modifier.padding(top = AnalyticsSectionSpacing),
        )
        // TODO: "See All" has no destination in the agreed scope yet, so it does nothing.
        AppSectionHeader(
            title = stringResource(R.string.analytics_top_expenses),
            onActionClick = {},
            // Bold, like the "Alerts & Spikes" title above.
            titleStyle = MaterialTheme.appTypography.spendingItemTitle,
            modifier = Modifier.padding(
                top = AppSpacing.Md,
                bottom = AnalyticsHeaderBottomSpacing,
            ),
        )
        PriceChangeCards()
    }
}

/**
 * The last section of the screen: two change cards side by side. The first one is the category
 * whose price rose the most in the period, the second one the category whose price dropped the
 * most. They are display-only, so they have no click action.
 */
@Composable
private fun PriceChangeCards(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(AppSpacing.Sm),
    ) {
        AppChangeCard(
            title = stringResource(R.string.home_subscriptions),
            amount = AnalyticsSampleData.LargestIncreaseAmount,
            changePercent = AnalyticsSampleData.LargestIncreasePercent,
            direction = AppChangeDirection.Increase,
            leading = AnalyticsSampleData.LargestIncreaseLeading,
            modifier = Modifier.weight(1f),
        )
        AppChangeCard(
            title = stringResource(R.string.home_bills),
            amount = AnalyticsSampleData.LargestDecreaseAmount,
            changePercent = AnalyticsSampleData.LargestDecreasePercent,
            direction = AppChangeDirection.Decrease,
            leading = AnalyticsSampleData.LargestDecreaseLeading,
            modifier = Modifier.weight(1f),
        )
    }
}

/**
 * Visible gap between the stacked sections below the spending breakdown card: the currency share
 * bar, the "Alerts & Spikes" title (above and below it) and the providers card. Requested by the
 * project owner as 10dp, which is not on the [AppSpacing] scale; replace it with a token once the
 * designer confirms the value.
 */
private val AnalyticsSectionSpacing = 10.dp

/**
 * Gap between the "Top Expenses" header and the change cards under it. Requested by the project
 * owner as 5dp, which is not on the [AppSpacing] scale; replace it with a token once the designer
 * confirms the value. The gap above the header is 16dp ([AppSpacing.Md]).
 */
private val AnalyticsHeaderBottomSpacing = 5.dp

/**
 * Title of the screen at the start and the period selector at the end.
 *
 * TODO: the period chip has no destination in the agreed scope yet, so it only reports the click.
 *  The period is fixed to Monthly until the dropdown is designed.
 */
@Composable
private fun AnalyticsTitleRow(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(AppSpacing.Xs),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = stringResource(R.string.analytics_title),
            style = MaterialTheme.appTypography.screenTitle,
            color = MaterialTheme.appColors.contentPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier
                .weight(1f)
                .semantics { heading() },
        )
        AppSelectorChip(
            text = stringResource(R.string.chip_monthly),
            onClick = {},
        )
    }
}