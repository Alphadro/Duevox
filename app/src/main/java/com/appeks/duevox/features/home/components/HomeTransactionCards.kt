package com.appeks.duevox.features.home.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.appeks.duevox.core.design.components.AppTag
import com.appeks.duevox.core.design.components.AppTransactionCard
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.features.home.HomeTransaction

/**
 * The transaction list of Home: one [AppTransactionCard] per item, [AppDimensions.TransactionCardSpacing] apart.
 *
 * TODO: the cards have no destination in the agreed scope yet, so they do not take callbacks.
 */
@Composable
fun HomeTransactionCards(
    transactions: List<HomeTransaction>,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(AppDimensions.TransactionCardSpacing),
    ) {
        transactions.forEach { transaction ->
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
