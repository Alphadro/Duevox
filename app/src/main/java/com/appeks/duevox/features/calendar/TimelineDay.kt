package com.appeks.duevox.features.calendar

import androidx.annotation.StringRes
import com.appeks.duevox.R
import com.appeks.duevox.features.home.HomeTransaction
import java.time.LocalDate

/** Where a day of the Calendar timeline stands compared to today. */
enum class TimelineDayStatus(@StringRes val label: Int) {
    /** A day before today. Its dot is `error`. */
    Overdue(R.string.calendar_timeline_status_overdue),

    /** Today. Its dot is `brandPrimary`. */
    Today(R.string.calendar_timeline_status_today),

    /** A day after today. Its dot is `brandPrimary`. */
    Upcoming(R.string.calendar_timeline_status_upcoming),
}

/**
 * UI state of one day of the Calendar timeline: the [date], its [status] and the
 * [transactions] due on it, in the order to show. A real data source will map its domain model
 * to this class later; the screen only renders it.
 */
data class TimelineDay(
    val date: LocalDate,
    val status: TimelineDayStatus,
    val transactions: List<HomeTransaction>,
)