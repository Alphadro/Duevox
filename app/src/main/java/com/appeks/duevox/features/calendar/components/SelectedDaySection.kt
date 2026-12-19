package com.appeks.duevox.features.calendar.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.appeks.duevox.R
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography
import com.appeks.duevox.features.home.HomeTransaction
import com.appeks.duevox.features.home.components.HomeTransactionCards
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

// Three-letter month, day, a comma with no space, then the year: "Jun 18,2026". Fixed to English
// because the app is English-only in this release; the same format as the date label.
private val SelectedDayFormatter: DateTimeFormatter =
    DateTimeFormatter.ofPattern("MMM d,yyyy", Locale.ENGLISH)

/**
 * Selected day section (Calendar): the heading "Selected Day:" followed by the [date], and under
 * it the transactions of that day.
 *
 * - **Heading:** "Selected Day:" in `spendingItemTitle` and the date in `setItemSubtitle`, both
 *   `contentPrimary`, on one line and aligned on their text baseline, [AppSpacing.Xs] apart.
 *   The row is announced as one heading.
 * - **Cards:** the Home transaction cards ([HomeTransactionCards]), [HeaderCardsSpacing] under
 *   the heading. They behave as on Home, including the swipe to reveal the Pay button. A card
 *   that was dragged open does not stay open when another day is selected.
 *
 * TODO: a day without transactions shows only the heading; its empty state is not designed yet.
 *
 * @param transactions the transactions of [date], in the order to show.
 */
@Composable
fun SelectedDaySection(
    date: LocalDate,
    transactions: List<HomeTransaction>,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.appColors
    val typography = MaterialTheme.appTypography
    val dateText = remember(date) { SelectedDayFormatter.format(date) }

    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.semantics(mergeDescendants = true) { heading() },
            horizontalArrangement = Arrangement.spacedBy(AppSpacing.Xs),
            verticalAlignment = Alignment.Bottom,
        ) {
            Text(
                text = stringResource(R.string.calendar_selected_day),
                style = typography.spendingItemTitle,
                color = colors.contentPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.alignByBaseline(),
            )
            Text(
                text = dateText,
                style = typography.setItemSubtitle,
                color = colors.contentPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .weight(1f, fill = false)
                    .alignByBaseline(),
            )
        }
        if (transactions.isNotEmpty()) {
            // The key makes the swipe state of the cards start fresh for every selected day.
            key(date) {
                HomeTransactionCards(
                    transactions = transactions,
                    modifier = Modifier.padding(top = HeaderCardsSpacing),
                )
            }
        }
    }
}

/**
 * Gap between the heading and the first transaction card. Requested by the project owner as
 * 10dp, which is not on the [AppSpacing] scale; replace it with a token once the designer
 * confirms the value.
 */
private val HeaderCardsSpacing = 10.dp