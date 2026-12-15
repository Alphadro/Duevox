package com.appeks.duevox.core.design.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import com.appeks.duevox.R
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppOpacity
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

// Three-letter month, day, a comma with no space, then the year: "Jun 18,2026". The format is
// fixed to English because the app is English-only in this release.
private val DateLabelFormatter: DateTimeFormatter =
    DateTimeFormatter.ofPattern("MMM d,yyyy", Locale.ENGLISH)

/**
 * Display-only date label: a calendar icon followed by the [date] as "Jun 18,2026".
 *
 * Only the look is configurable: the text size and weight through [textStyle], the text color,
 * the icon size and the icon color. The defaults are the design values: `textButton` text, a
 * [AppDimensions.DateLabelIconSize] icon, and `contentPrimary` at [AppOpacity.DateLabelContent]
 * for both colors. The icon is fixed.
 *
 * The icon is decorative; the text carries the meaning for screen readers. The text stays on
 * one line.
 *
 * @param date the date to show.
 * @param textStyle typography of the text (its size is the text size).
 * @param textColor color of the text.
 * @param iconSize width and height of the icon.
 * @param iconColor tint of the icon.
 */
@Composable
fun AppDateLabel(
    date: LocalDate,
    modifier: Modifier = Modifier,
    textStyle: TextStyle = MaterialTheme.appTypography.textButton,
    textColor: Color = dateLabelDefaultColor(),
    iconSize: Dp = AppDimensions.DateLabelIconSize,
    iconColor: Color = dateLabelDefaultColor(),
) {
    val text = remember(date) { DateLabelFormatter.format(date) }

    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(AppSpacing.Xxs),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_badge_calendar),
            contentDescription = null,
            tint = iconColor,
            modifier = Modifier.size(iconSize),
        )
        Text(
            text = text,
            style = textStyle,
            color = textColor,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
private fun dateLabelDefaultColor(): Color =
    MaterialTheme.appColors.contentPrimary.copy(alpha = AppOpacity.DateLabelContent)
