package com.appeks.duevox.features.calendar.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import com.appeks.duevox.R
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppOpacity
import com.appeks.duevox.core.design.theme.AppShapes
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography
import com.appeks.duevox.core.design.theme.heavyPaymentDaysGradient
import com.appeks.duevox.core.design.theme.softShadow

/**
 * Heavy payment days card (Calendar, Timeline view): a tappable card that points out the days
 * with the most payments. From the start: a warning icon, a [title] over a [body] text, and a
 * chevron at the end.
 *
 * - **Card:** [AppDimensions.HeavyPaymentDaysCardHeight] tall (a minimum, so it can grow with
 *   large font scales), [AppShapes.Card] corners and the shared soft shadow. The fill is a
 *   left-to-right gradient from `warningLight` to `chartPink` (see `heavyPaymentDaysGradient`).
 *   It sits on an opaque `backgroundPrimary` base, because the shadow must not show through
 *   the translucent fill.
 * - **Icon:** `ic_alert_triangle`, drawn with its own colors.
 * - **Texts:** the [title] in `spendingItemTitle` and the [body] in `setItemSubtitle`, both
 *   `contentPrimary`. The title stays on one line; the body wraps and is never cut off.
 * - **Chevron:** `contentPrimary` at [AppOpacity.HeavyPaymentDaysChevron].
 *
 * The whole card is one button. The icon is decorative: the texts carry the meaning.
 *
 * @param title the heading, for example "Heavy Payment Days".
 * @param body the explanation under the heading.
 */
@Composable
fun HeavyPaymentDaysCard(
    title: String,
    body: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.appColors
    val typography = MaterialTheme.appTypography
    val layoutDirection = LocalLayoutDirection.current

    Row(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = AppDimensions.HeavyPaymentDaysCardHeight)
            .softShadow(AppShapes.Card, colors.contentPrimary)
            .clip(AppShapes.Card)
            // Opaque base first: the shadow must not show through the translucent gradient.
            .background(colors.backgroundPrimary)
            .background(colors.heavyPaymentDaysGradient(layoutDirection))
            .clickable(role = Role.Button, onClick = onClick)
            // TODO(designer): the margins are estimated from the reference; confirm.
            .padding(horizontal = AppSpacing.Md, vertical = AppSpacing.Xs),
        horizontalArrangement = Arrangement.spacedBy(AppSpacing.Sm),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Image(
            painter = painterResource(R.drawable.ic_alert_triangle),
            contentDescription = null,
            modifier = Modifier.size(AppDimensions.HeavyPaymentDaysIconSize),
        )
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.Xxs),
        ) {
            Text(
                text = title,
                style = typography.spendingItemTitle,
                color = colors.contentPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = body,
                style = typography.setItemSubtitle,
                color = colors.contentPrimary,
            )
        }
        Icon(
            painter = painterResource(R.drawable.ic_chevron_right),
            contentDescription = null,
            tint = colors.contentPrimary.copy(alpha = AppOpacity.HeavyPaymentDaysChevron),
            modifier = Modifier.size(AppDimensions.HeavyPaymentDaysChevronSize),
        )
    }
}