package com.appeks.duevox.features.calendar.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppOpacity
import com.appeks.duevox.core.design.theme.AppShapes
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography
import com.appeks.duevox.core.design.theme.softShadow

/**
 * Due summary card (Calendar): a display-only card that shows what is due in a month, for
 * example "Total Due in June:", "€348.20" and "4 Remaining • 2 Paid", with an illustration at
 * the end.
 *
 * - **Card:** [AppDimensions.DueSummaryCardHeight] tall (a minimum, so it can grow with large
 *   font scales), [AppShapes.Card] corners and the shared soft shadow. The fill is
 *   `brandPrimary` at [AppOpacity.DueSummaryFill] and the border is `brandPrimary` at
 *   [AppOpacity.DueSummaryBorder]. The fill sits on an opaque `backgroundPrimary` base,
 *   because the shadow must not show through a translucent fill.
 * - **Texts:** the [title] in `buttonLabel` over the [amount] in `screenTitle`. The [summary]
 *   in `setItemSubtitle` sits on the amount line, centered in the space the amount leaves free.
 *   All of them are `contentPrimary`.
 * - **Illustration:** [image], [AppDimensions.DueSummaryImageSize] wide and high, at the end.
 *
 * The card has no click action. Its texts are read by screen readers as one item.
 *
 * @param title the already formatted heading, for example "Total Due in June:".
 * @param amount the already formatted total, for example "€348.20".
 * @param summary the already formatted counts line, for example "4 Remaining • 2 Paid".
 * @param image a bundled illustration; decorative, so it has no content description.
 */
@Composable
fun DueSummaryCard(
    title: String,
    amount: String,
    summary: String,
    @DrawableRes image: Int,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.appColors
    val typography = MaterialTheme.appTypography

    Row(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = AppDimensions.DueSummaryCardHeight)
            .softShadow(AppShapes.Card, colors.contentPrimary)
            .clip(AppShapes.Card)
            // Opaque base first: the shadow must not show through the translucent fill.
            .background(colors.backgroundPrimary)
            .background(colors.brandPrimary.copy(alpha = AppOpacity.DueSummaryFill))
            .border(
                width = AppDimensions.ChipBorderWidth,
                color = colors.brandPrimary.copy(alpha = AppOpacity.DueSummaryBorder),
                shape = AppShapes.Card,
            )
            .semantics(mergeDescendants = true) {}
            // TODO(designer): the horizontal margin is estimated from the reference; confirm.
            .padding(horizontal = AppSpacing.Lg),
        horizontalArrangement = Arrangement.spacedBy(AppSpacing.Xs),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = typography.buttonLabel,
                color = colors.contentPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Row(verticalAlignment = Alignment.Bottom) {
                Text(
                    text = amount,
                    style = typography.screenTitle,
                    color = colors.contentPrimary,
                    maxLines = 1,
                    modifier = Modifier.alignByBaseline(),
                )
                Text(
                    text = summary,
                    style = typography.setItemSubtitle,
                    color = colors.contentPrimary,
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = AppSpacing.Xs)
                        .alignByBaseline(),
                )
            }
        }
        // Decorative: the texts next to it say everything.
        Image(
            painter = painterResource(image),
            contentDescription = null,
            contentScale = ContentScale.FillHeight,
            modifier = Modifier.size(AppDimensions.DueSummaryImageSize),
        )
    }
}