package com.appeks.duevox.features.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.layout
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.appeks.duevox.R
import com.appeks.duevox.core.design.components.AppBrandTopBar
import com.appeks.duevox.core.design.components.AppCountBadge
import com.appeks.duevox.core.design.components.AppExpandableFab
import com.appeks.duevox.core.design.components.AppFabMenuItem
import com.appeks.duevox.core.design.components.AppIconChip
import com.appeks.duevox.core.design.components.AppIconChipSize
import com.appeks.duevox.core.design.components.AppInfoBanner
import com.appeks.duevox.core.design.components.AppSectionHeader
import com.appeks.duevox.core.design.components.AppSelectorChip
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.features.home.components.HomeCountCards
import com.appeks.duevox.features.home.components.HomeTransactionCards
import com.appeks.duevox.features.home.components.MonthlyExpensesCard

@Composable
fun HomeScreen(
    onViewAnalytics: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var isAmountVisible by rememberSaveable { mutableStateOf(true) }
    var isFabExpanded by rememberSaveable { mutableStateOf(false) }

    Box(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                // Small top padding: the header chips already add a 48dp touch target around them.
                .padding(
                    start = AppSpacing.Lg,
                    end = AppSpacing.Lg,
                    top = AppSpacing.Xs,
                    // Room for the floating button, so the last card can scroll above it.
                    bottom = AppSpacing.Lg + FabClearance,
                ),
        ) {
            // No spacing in the arrangement: the gaps differ per section (see the constants below).
            Column {
                // TODO: the currency and notification chips have no destination in the agreed scope yet.
                AppBrandTopBar {
                    AppSelectorChip(
                        text = stringResource(R.string.chip_usd),
                        onClick = {},
                        leadingImage = R.drawable.img_flag_us,
                    )
                    AppIconChip(
                        icon = R.drawable.ic_chip_notification,
                        contentDescription = stringResource(R.string.icon_chip_reminders),
                        onClick = {},
                        size = AppIconChipSize.Medium,
                    ) { AppCountBadge(count = HomeSampleData.NotificationCount) }
                }
                // TODO: the update banner has no destination in the agreed scope yet.
                AppInfoBanner(
                    text = stringResource(R.string.banner_update_available),
                    onClick = {},
                    icon = R.drawable.ic_banner_megaphone,
                    // The header chips and the banner each reserve a 48dp touch target around a
                    // 35dp shape. Pulling the banner up makes the visible gap to the header 10dp.
                    modifier = Modifier
                        .fillMaxWidth()
                        .pullUp(TouchTargetInset * 2 - HomeTopSectionSpacing),
                )
                MonthlyExpensesCard(
                    amount = HomeSampleData.MonthlyExpenses,
                    isAmountVisible = isAmountVisible,
                    onToggleAmountVisibility = { isAmountVisible = !isAmountVisible },
                    onViewAnalytics = onViewAnalytics,
                    // The banner's own touch target already adds TouchTargetInset below it.
                    modifier = Modifier.padding(top = HomeTopSectionSpacing - TouchTargetInset),
                )
                HomeCountCards(
                    subscriptionsCount = HomeSampleData.SubscriptionsCount,
                    billsCount = HomeSampleData.BillsCount,
                    installmentsCount = HomeSampleData.InstallmentsCount,
                    expirationsCount = HomeSampleData.ExpirationsCount,
                    modifier = Modifier.padding(top = HomeTopSectionSpacing),
                )
                // TODO: "See All" has no destination in the agreed scope yet.
                AppSectionHeader(
                    title = stringResource(R.string.home_your_subscriptions),
                    onActionClick = {},
                    modifier = Modifier.padding(top = HomeTransactionsTopSpacing),
                )
                HomeTransactionCards(
                    transactions = HomeSampleData.Transactions,
                    modifier = Modifier.padding(top = HomeTopSectionSpacing),
                )
            }
        }

        // TODO: the two add actions have no destination in the agreed scope yet; they only
        //  close the menu.
        AppExpandableFab(
            expanded = isFabExpanded,
            onExpandedChange = { isFabExpanded = it },
            items = listOf(
                AppFabMenuItem(
                    icon = R.drawable.ic_fab_menu_mic,
                    contentDescription = stringResource(R.string.home_fab_add_by_voice),
                    onClick = { isFabExpanded = false },
                ),
                AppFabMenuItem(
                    icon = R.drawable.ic_fab_menu_add,
                    contentDescription = stringResource(R.string.home_fab_add_manually),
                    onClick = { isFabExpanded = false },
                ),
            ),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = AppSpacing.Lg, bottom = AppSpacing.Lg),
        )
    }
}

/**
 * Visible gap between the Home sections (header, update banner, expenses card, count cards,
 * the transactions header and its first card). Requested by the project owner as 10dp, which
 * is not on the [AppSpacing] scale; replace it with a token once the designer confirms the
 * value.
 */
private val HomeTopSectionSpacing = 10.dp

/**
 * Visible gap between the count cards and the transactions header. Requested by the project
 * owner as 25dp, which is not on the [AppSpacing] scale; replace it once the designer
 * confirms the value.
 */
private val HomeTransactionsTopSpacing = 25.dp

/** Space kept free at the bottom of the scrolling content: the floating button and a gap above it. */
private val FabClearance = AppDimensions.FabSize + AppSpacing.Md

/**
 * Transparent space the touch target adds above and below a 35dp chip or banner:
 * (48dp - 35dp) / 2.
 */
private val TouchTargetInset = (AppDimensions.MinTouchTarget - AppDimensions.ChipHeight) / 2

/**
 * Moves the element up by [by] and reports a height that is [by] smaller, so the next
 * element moves up too. Only the transparent edge of the element goes out of its bounds.
 */
private fun Modifier.pullUp(by: Dp): Modifier = layout { measurable, constraints ->
    val placeable = measurable.measure(constraints)
    val shift = by.roundToPx().coerceIn(0, placeable.height)
    layout(placeable.width, placeable.height - shift) { placeable.place(0, -shift) }
}
