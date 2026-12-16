package com.appeks.duevox.core.design.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.appeks.duevox.R
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppOpacity
import com.appeks.duevox.core.design.theme.AppShapes
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography
import com.appeks.duevox.core.design.theme.calendarDayGradient
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.time.format.TextStyle
import java.util.Locale

private const val DaysPerWeek = 7
private const val MaxMarkers = 3

/**
 * Month calendar with a header, weekday names (Sunday first) and the days of [month].
 *
 * Stateless: the caller owns the month and the selection.
 *
 * @param onDayClick called for every tapped day.
 * @param markers colored dots under a day; at most three are shown.
 */
@Composable
fun AppCalendar(
    month: YearMonth,
    onMonthChange: (YearMonth) -> Unit,
    selection: CalendarSelection,
    onDayClick: (LocalDate) -> Unit,
    modifier: Modifier = Modifier,
    markers: Map<LocalDate, List<Color>> = emptyMap(),
) {
    // Empty cells before day 1; Sunday is the first column.
    val leading = month.atDay(1).dayOfWeek.value % DaysPerWeek
    val cells: List<LocalDate?> =
        List(leading) { null } + List(month.lengthOfMonth()) { month.atDay(it + 1) }
    // Decided for the whole calendar, not per day, so the selected circle sits at the same
    // height whichever day is selected and next to neighbours that show markers.
    val showsMarkers = remember(markers) { markers.values.any { it.isNotEmpty() } }

    Column(modifier = modifier.fillMaxWidth()) {
        CalendarHeader(month = month, onMonthChange = onMonthChange)
        WeekdayRow()
        cells.chunked(DaysPerWeek).forEach { week ->
            Row(Modifier.fillMaxWidth()) {
                repeat(DaysPerWeek) { column ->
                    val date = week.getOrNull(column)
                    if (date == null) {
                        Spacer(Modifier.weight(1f))
                    } else {
                        CalendarDay(
                            date = date,
                            column = column,
                            selection = selection,
                            markers = markers[date].orEmpty(),
                            showsMarkers = showsMarkers,
                            onClick = { onDayClick(date) },
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CalendarHeader(month: YearMonth, onMonthChange: (YearMonth) -> Unit) {
    // The app is English-only, so dates are not formatted with the device locale.
    val title = month.format(DateTimeFormatter.ofPattern("MMMM yyyy", Locale.ENGLISH))

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = AppSpacing.Xs, vertical = AppSpacing.Xs),
        horizontalArrangement = Arrangement.spacedBy(AppSpacing.Sm),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = title,
            style = MaterialTheme.appTypography.cardTitle,
            color = MaterialTheme.appColors.contentPrimary,
            modifier = Modifier.weight(1f),
        )
        // No extra spacing: the touch targets of the chips already keep them apart.
        Row {
            AppIconChip(
                icon = R.drawable.ic_chip_chevron_back,
                contentDescription = stringResource(R.string.calendar_previous_month),
                onClick = { onMonthChange(month.minusMonths(1)) },
                iconSize = AppDimensions.IconChipCompactIconSize,
            )
            AppIconChip(
                icon = R.drawable.ic_chevron_right,
                contentDescription = stringResource(R.string.calendar_next_month),
                onClick = { onMonthChange(month.plusMonths(1)) },
                iconSize = AppDimensions.IconChipCompactIconSize,
            )
        }
    }
}

@Composable
private fun WeekdayRow() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = AppSpacing.Xs),
    ) {
        repeat(DaysPerWeek) { column ->
            Text(
                text = DayOfWeek.SUNDAY.plus(column.toLong())
                    .getDisplayName(TextStyle.SHORT, Locale.ENGLISH),
                style = MaterialTheme.appTypography.setCardSubtitle,
                color = MaterialTheme.appColors.contentPrimary,
                textAlign = TextAlign.Center,
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun CalendarDay(
    date: LocalDate,
    column: Int,
    selection: CalendarSelection,
    markers: List<Color>,
    showsMarkers: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.appColors
    val range = selection as? CalendarSelection.Range
    val start = range?.start
    val end = range?.end
    val isEndpoint = when (selection) {
        is CalendarSelection.Single -> date == selection.date
        is CalendarSelection.Range -> date == start || date == end
    }
    val inRange = start != null && end != null && start != end && date in start..end
    val bandColor = colors.brandPrimary.copy(alpha = AppOpacity.CalendarRangeFill)
    val description = date.format(
        DateTimeFormatter.ofLocalizedDate(FormatStyle.FULL).withLocale(Locale.ENGLISH),
    )

    Box(
        modifier = modifier
            .height(AppDimensions.CalendarDayHeight)
            .drawBehind {
                if (!inRange) return@drawBehind
                val bandHeight = AppDimensions.CalendarRangeBandHeight.toPx()
                val top = (size.height - bandHeight) / 2
                // The band is a pill at both ends of the range and of each week row.
                val inset = (size.width - bandHeight) / 2
                val roundStart = date == start || column == 0
                val roundEnd = date == end || column == DaysPerWeek - 1
                val startInset = if (date == start) inset else 0f
                val endInset = if (date == end) inset else 0f
                val rtl = layoutDirection == LayoutDirection.Rtl
                val radius = CornerRadius(bandHeight / 2)
                val leftRadius =
                    if (if (rtl) roundEnd else roundStart) radius else CornerRadius.Zero
                val rightRadius =
                    if (if (rtl) roundStart else roundEnd) radius else CornerRadius.Zero
                val rect = Rect(
                    offset = Offset(if (rtl) endInset else startInset, top),
                    size = Size(
                        size.width - startInset - endInset,
                        bandHeight,
                    ),
                )
                val band = Path().apply {
                    addRoundRect(
                        RoundRect(
                            rect = rect,
                            topLeft = leftRadius,
                            topRight = rightRadius,
                            bottomRight = rightRadius,
                            bottomLeft = leftRadius,
                        ),
                    )
                }
                drawPath(band, bandColor)
            }
            // No indication: the design has no hover or press halo on the days.
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                role = Role.Button,
                onClick = onClick,
            )
            .semantics {
                contentDescription = description
                selected = isEndpoint || inRange
            },
    ) {
        Box(
            modifier = Modifier
                .align(Alignment.Center)
                .then(
                    when {
                        // Single day: the circle has a ring around it.
                        isEndpoint && selection is CalendarSelection.Single -> Modifier
                            .offset(
                                // Moves down whenever the calendar shows markers, even if this
                                // day has none, to line up with the days around it.
                                y = if (showsMarkers) {
                                    AppDimensions.CalendarSelectedMarkerDayOffset
                                } else {
                                    0.dp
                                },
                            )
                            .size(
                                AppDimensions.CalendarDayCircleSize +
                                        AppDimensions.CalendarSelectedStrokeWidth * 2,
                            )
                            .border(
                                width = AppDimensions.CalendarSelectedStrokeWidth,
                                color = colors.contentPrimary.copy(
                                    alpha = AppOpacity.CalendarSelectedStroke,
                                ),
                                shape = AppShapes.CalendarDay,
                            )
                            .padding(AppDimensions.CalendarSelectedStrokeWidth)
                            .clip(AppShapes.CalendarDay)
                            .background(colors.calendarDayGradient)

                        // Start and end of a range: the circle only.
                        isEndpoint -> Modifier
                            .size(AppDimensions.CalendarDayCircleSize)
                            .clip(AppShapes.CalendarDay)
                            .background(colors.calendarDayGradient)

                        else -> Modifier.size(AppDimensions.CalendarDayCircleSize)
                    },
                ),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = date.dayOfMonth.toString(),
                style = MaterialTheme.appTypography.spendingItemTitle,
                color = if (isEndpoint) colors.onBrand else colors.contentPrimary,
            )
        }
        // A selected day shows only its circle.
        val visibleMarkers = if (isEndpoint) emptyList() else markers.take(MaxMarkers)
        if (visibleMarkers.isNotEmpty()) {
            // The dots overlap: each one sits on top of the previous one.
            val markerStep = AppDimensions.CalendarMarkerSize - AppDimensions.CalendarMarkerOverlap
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .width(AppDimensions.CalendarMarkerSize + markerStep * (visibleMarkers.size - 1)),
            ) {
                visibleMarkers.forEachIndexed { index, color ->
                    Box(
                        Modifier
                            .offset(x = markerStep * index)
                            .size(AppDimensions.CalendarMarkerSize)
                            .clip(AppShapes.Badge)
                            .background(color),
                    )
                }
            }
        }
    }
}