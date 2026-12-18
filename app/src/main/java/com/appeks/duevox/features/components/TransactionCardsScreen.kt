package com.appeks.duevox.features.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.appeks.duevox.R
import com.appeks.duevox.core.design.components.AppIconBadgeTone
import com.appeks.duevox.core.design.components.AppSwipeAction
import com.appeks.duevox.core.design.components.AppSwipeActionType
import com.appeks.duevox.core.design.components.AppSwipeableCard
import com.appeks.duevox.core.design.components.AppTag
import com.appeks.duevox.core.design.components.AppTagSize
import com.appeks.duevox.core.design.components.AppTagTone
import com.appeks.duevox.core.design.components.AppTransactionCard
import com.appeks.duevox.core.design.components.AppTransactionLeading
import com.appeks.duevox.core.design.components.AppTransactionProgress
import com.appeks.duevox.core.design.components.AppTransactionSubtitleTone
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppSpacing
import java.time.LocalDate

/**
 * TODO: temporary showcase of the transaction card (the four samples of the design reference),
 *  followed by the swipeable card with Pay only (Home), Cancel only, and Pay and Cancel
 *  (Calendar).
 */
@Composable
fun TransactionCardsScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(AppSpacing.Lg),
        verticalArrangement = Arrangement.spacedBy(AppDimensions.TransactionCardSpacing),
    ) {
        AppTransactionCard(
            title = stringResource(R.string.transaction_sample_car_loan),
            amount = "$15.99",
            leading = AppTransactionLeading.Icon(R.drawable.ic_badge_car, AppIconBadgeTone.Info),
            subtitle = stringResource(R.string.transaction_sample_installment),
            progress = AppTransactionProgress(current = 4, total = 12),
            onClick = {},
        )
        AppTransactionCard(
            title = stringResource(R.string.transaction_sample_electricity_bill),
            amount = "$45.2",
            leading = AppTransactionLeading.Icon(
                R.drawable.ic_badge_flame,
                AppIconBadgeTone.WarningTonal,
            ),
            subtitle = stringResource(R.string.transaction_sample_due_soon),
            onClick = {},
        )
        AppTransactionCard(
            title = stringResource(R.string.transaction_sample_google_one),
            amount = "$15.99",
            leading = AppTransactionLeading.Image(R.drawable.img_logo_google_one),
            date = LocalDate.of(2026, 6, 18),
            tag = {
                AppTag(
                    text = stringResource(R.string.tag_due_soon),
                    tone = AppTagTone.Warning,
                    size = AppTagSize.Large,
                    icon = R.drawable.ic_tag_clock,
                )
            },
            onClick = {},
        )
        AppTransactionCard(
            title = stringResource(R.string.transaction_sample_adobe_creative_cloud),
            amount = "$0.00",
            leading = AppTransactionLeading.Image(R.drawable.img_logo_adobe_creative_cloud),
            subtitle = stringResource(R.string.transaction_sample_free_trial),
            subtitleTone = AppTransactionSubtitleTone.Accent,
            onClick = {},
        )
        // Swipeable: drag toward the start edge. Pay only, as on Home.
        AppSwipeableCard(
            actions = listOf(AppSwipeAction(AppSwipeActionType.Pay, onClick = {})),
        ) { SwipeSampleCard() }
        // Swipeable: Cancel only.
        AppSwipeableCard(
            actions = listOf(AppSwipeAction(AppSwipeActionType.Cancel, onClick = {})),
        ) { SwipeSampleCard() }
        // Swipeable: Pay and Cancel, as on Calendar.
        AppSwipeableCard(
            actions = listOf(
                AppSwipeAction(AppSwipeActionType.Pay, onClick = {}),
                AppSwipeAction(AppSwipeActionType.Cancel, onClick = {}),
            ),
        ) { SwipeSampleCard() }
    }
}

@Composable
private fun SwipeSampleCard() {
    AppTransactionCard(
        title = stringResource(R.string.transaction_sample_google_one),
        amount = "$15.99",
        leading = AppTransactionLeading.Image(R.drawable.img_logo_google_one),
        date = LocalDate.of(2026, 6, 15),
        onClick = {},
    )
}
