package com.appeks.duevox.core.design.components

import java.time.LocalDate

/** What [AppCalendar] shows as selected. */
sealed interface CalendarSelection {
    data class Single(val date: LocalDate?) : CalendarSelection

    /** [end] is null while only the first day has been picked. */
    data class Range(val start: LocalDate?, val end: LocalDate?) : CalendarSelection {
        /**
         * The range after a tap on [date]. The first tap sets the start and the second one the
         * end. A tap before the start, or after a complete range, starts a new range.
         */
        fun select(date: LocalDate): Range =
            if (start == null || end != null || date.isBefore(start)) {
                Range(start = date, end = null)
            } else {
                Range(start = start, end = date)
            }
    }
}
