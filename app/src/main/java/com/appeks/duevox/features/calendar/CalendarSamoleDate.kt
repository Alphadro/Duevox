package com.appeks.duevox.features.calendar

import com.appeks.duevox.R
import com.appeks.duevox.core.design.components.AppIconBadgeTone
import com.appeks.duevox.core.design.components.AppTagTone
import com.appeks.duevox.core.design.components.AppTransactionLeading
import com.appeks.duevox.core.design.theme.SpendingCategory
import com.appeks.duevox.features.home.HomeSampleData
import com.appeks.duevox.features.home.HomeTransaction
import com.appeks.duevox.features.home.HomeTransactionTag
import java.time.LocalDate
import java.time.Month

/** Mock data of the Calendar screen, until a real data source exists. */
internal object CalendarSampleData {
    // Due summary card: the month, its total and how many payments are left and paid.
    val DueMonth: Month = Month.JUNE
    const val TotalDue = "€348.20"
    const val RemainingCount = 4
    const val PaidCount = 2

    // Month card: the selected day and the categories that have payments on each day of
    // June 2026. Read from the design reference, so the dots may differ slightly from it. The
    // selected day has no dot in the reference, because its circle covers them.
    val SelectedDate: LocalDate = LocalDate.of(2026, 6, 9)

    // Short names for the category colors of the reference: violet, orange, green, light blue
    // and dark blue dots. They are declared before the data that uses them, because the
    // properties of an object are initialized in order.
    private val Finance = SpendingCategory.Finance
    private val Insurance = SpendingCategory.Insurance
    private val Health = SpendingCategory.Health
    private val Utilities = SpendingCategory.Utilities
    private val Living = SpendingCategory.Living

    val DayCategories: Map<LocalDate, List<SpendingCategory>> = mapOf(
        day(1) to listOf(Finance, Insurance, Health),
        day(2) to listOf(Finance, Health),
        day(3) to listOf(Insurance, Health),
        day(4) to listOf(Insurance),
        day(5) to listOf(Finance),
        day(6) to listOf(Utilities, Health),
        day(7) to listOf(Finance),
        day(8) to listOf(Finance, Insurance, Health),
        day(9) to listOf(Finance, Health),
        day(10) to listOf(Health),
        day(11) to listOf(Utilities),
        day(12) to listOf(Finance),
        day(13) to listOf(Health),
        day(14) to listOf(Utilities, Finance),
        day(15) to listOf(Finance, Insurance, Health),
        day(16) to listOf(Utilities, Living, Health),
        day(17) to listOf(Insurance, Health),
        day(18) to listOf(Finance, Insurance),
        day(20) to listOf(Utilities, Health),
        day(21) to listOf(Health),
        day(22) to listOf(Utilities),
        day(23) to listOf(Utilities, Finance),
        day(25) to listOf(Utilities),
        day(26) to listOf(Insurance, Health),
        day(27) to listOf(Health),
        day(28) to listOf(Finance),
        day(30) to listOf(Health),
    )

    /**
     * Mock transactions of [date]: as many of the Home sample cards as the day has category dots,
     * so a day without dots has none.
     */
    fun transactionsOn(date: LocalDate): List<HomeTransaction> =
        HomeSampleData.Transactions.take(DayCategories[date].orEmpty().size)

    // Timeline view: the days that have payments, read from the design reference ("today" is
    // June 18). The cards of the Home samples are reused by their position in that list.
    // TODO: the Netflix card has no logo asset (img_logo_netflix) yet, so it shows a badge icon.
    private val CarLoan = HomeSampleData.Transactions[0]
    private val ElectricityBill = HomeSampleData.Transactions[1]
    private val GoogleOne = HomeSampleData.Transactions[2]
    private val AdobeCreativeCloud = HomeSampleData.Transactions[3]

    private val Netflix = HomeTransaction(
        title = "Netflix",
        amount = "$15.99",
        leading = AppTransactionLeading.Icon(R.drawable.ic_badge_subscriptions, AppIconBadgeTone.Brand),
        date = LocalDate.of(2026, 6, 15),
        tag = HomeTransactionTag(
            text = R.string.tag_overdue,
            tone = AppTagTone.Error,
            icon = R.drawable.ic_tag_alert,
        ),
    )

    private val GymMembership = HomeTransaction(
        title = "Gym Membership",
        amount = "$14.99",
        leading = AppTransactionLeading.Icon(R.drawable.ic_badge_subscriptions, AppIconBadgeTone.Brand),
        subtitle = R.string.transaction_sample_installment,
    )

    val TimelineDays: List<TimelineDay> = listOf(
        TimelineDay(day(15), TimelineDayStatus.Overdue, listOf(Netflix)),
        TimelineDay(day(18), TimelineDayStatus.Today, listOf(GoogleOne, AdobeCreativeCloud)),
        TimelineDay(day(24), TimelineDayStatus.Upcoming, listOf(CarLoan, ElectricityBill)),
        TimelineDay(day(28), TimelineDayStatus.Upcoming, listOf(GymMembership)),
    )

    private fun day(dayOfMonth: Int): LocalDate = LocalDate.of(2026, 6, dayOfMonth)
}