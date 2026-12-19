package com.appeks.duevox.features.home.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.appeks.duevox.core.design.components.AppSwipeAction
import com.appeks.duevox.core.design.components.AppSwipeActionType
import com.appeks.duevox.core.design.components.AppSwipeableCard
import com.appeks.duevox.core.design.components.AppTag
import com.appeks.duevox.core.design.components.AppTransactionCard
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.features.home.HomeTransaction

/**
 * The transaction list of Home: one [AppTransactionCard] per item, [AppDimensions.TransactionCardSpacing] apart.
 *
 * Each card is dragged toward the start edge to reveal the buttons of [swipeActionTypes]: Pay
 * only by default (Home has no Cancel); the Calendar timeline adds Cancel.
 *
 * TODO: the cards and the Pay action have no destination in the agreed scope yet, so they do not
 *  take callbacks.
 */
@Composable
fun HomeTransactionCards(
    transactions: List<HomeTransaction>,
    modifier: Modifier = Modifier,
    swipeActionTypes: List<AppSwipeActionType> = listOf(AppSwipeActionType.Pay),
) {
    val actions = remember(swipeActionTypes) {
        swipeActionTypes.map { type -> AppSwipeAction(type, onClick = {}) }
    }
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(AppDimensions.TransactionCardSpacing),
    ) {
        transactions.forEach { transaction ->
            AppSwipeableCard(actions = actions) {
                AppTransactionCard(
                    title = transaction.title,
                    amount = transaction.amount,
                    leading = transaction.leading,
                    subtitle = transaction.subtitle?.let { stringResource(it) },
                    subtitleTone = transaction.subtitleTone,
                    date = transaction.date,
                    progress = transaction.progress,
                    tag = transaction.tag?.let { tag ->
                        {
                            AppTag(
                                text = stringResource(tag.text),
                                tone = tag.tone,
                                size = tag.size,
                                icon = tag.icon,
                            )
                        }
                    },
                    onClick = {},
                )
            }
        }
    }
}