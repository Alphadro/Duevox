package com.appeks.duevox.features.home.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.appeks.duevox.R
import com.appeks.duevox.core.design.components.AppCountCard
import com.appeks.duevox.core.design.components.AppIconBadgeTone
import com.appeks.duevox.core.design.theme.AppSpacing

/**
 * Two rows of two [AppCountCard]s on Home: Subscriptions and Bills, then Installments and
 * Expirations. Rows are [RowSpacing] apart, cards in a row [AppSpacing.Sm].
 *
 * TODO: the cards have no destination in the agreed scope yet, so they do not take callbacks.
 */
@Composable
fun HomeCountCards(
    subscriptionsCount: Int,
    billsCount: Int,
    installmentsCount: Int,
    expirationsCount: Int,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(RowSpacing),
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(AppSpacing.Sm)) {
            AppCountCard(
                title = stringResource(R.string.home_subscriptions),
                count = subscriptionsCount,
                icon = R.drawable.ic_badge_subscriptions,
                onClick = {},
                iconTone = AppIconBadgeTone.BrandGradient,
                modifier = Modifier.weight(1f),
            )
            AppCountCard(
                title = stringResource(R.string.home_bills),
                count = billsCount,
                icon = R.drawable.ic_badge_bill,
                onClick = {},
                iconTone = AppIconBadgeTone.AccentGradient,
                modifier = Modifier.weight(1f),
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(AppSpacing.Sm)) {
            AppCountCard(
                title = stringResource(R.string.home_installments),
                count = installmentsCount,
                icon = R.drawable.ic_badge_calendar,
                onClick = {},
                iconTone = AppIconBadgeTone.SuccessGradient,
                modifier = Modifier.weight(1f),
            )
            AppCountCard(
                title = stringResource(R.string.home_expirations),
                count = expirationsCount,
                icon = R.drawable.ic_tag_clock,
                onClick = {},
                iconTone = AppIconBadgeTone.WarningGradient,
                modifier = Modifier.weight(1f),
            )
        }
    }
}

/**
 * Gap between the two rows. Requested by the project owner as 10dp, which is not on the
 * [AppSpacing] scale; replace it with a token once the designer confirms the value.
 */
private val RowSpacing = 10.dp
