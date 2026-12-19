package com.appeks.duevox.features.analytics

import com.appeks.duevox.R
import com.appeks.duevox.core.design.components.AppIconBadgeTone
import com.appeks.duevox.core.design.components.AppProviderItem
import com.appeks.duevox.core.design.components.AppTransactionLeading
import com.appeks.duevox.core.design.components.AppTrendPoint
import com.appeks.duevox.features.analytics.components.TrendChangeDirection

/** Mock data of the Analytics screen, until a real data source exists. */
internal object AnalyticsSampleData {
    const val TotalSpending = "€345.50"

    // Share of the total per category, in percent.
    const val SubscriptionsPercent = 30
    const val BillsPercent = 45
    const val InstallmentsPercent = 20
    const val ExpirationsPercent = 5

    // Top currencies: share of the total in percent, and the amount in that currency.
    const val EurPercent = 70
    const val EurAmount = "€345"
    const val UsdPercent = 25
    const val UsdAmount = "\$45"
    const val GbpPercent = 5
    const val GbpAmount = "£12"

    // Providers card: one overspend row and one inactive row (the reference). The inactive
    // sample uses the Google One logo until the Netflix logo asset is added.
    val Providers = listOf(
        AppProviderItem.Overspend(
            title = "Electricity Bill",
            leading = AppTransactionLeading.Icon(
                R.drawable.ic_badge_flame,
                AppIconBadgeTone.WarningTonal,
            ),
            percent = 14,
            extraAmount = "\$15.50",
        ),
        AppProviderItem.Inactive(
            title = "Google One",
            leading = AppTransactionLeading.Image(R.drawable.img_logo_google_one),
            savingAmount = "\$15.99",
        ),
    )

    // Monthly trends card: change against the previous month, and the samples of both months.
    // The points are shaped like the design reference: three peaks and two lows.
    const val TrendChangePercent = "5.2%"
    val TrendDirection: TrendChangeDirection = TrendChangeDirection.Decrease

    val TrendPoints = listOf(
        AppTrendPoint(value = 5.00f, amount = "\$5.00", date = "Jun 1,2025"),
        AppTrendPoint(value = 14.16f, amount = "\$14.16", date = "Jun 2,2025"),
        AppTrendPoint(value = 6.58f, amount = "\$6.58", date = "Jun 3,2025"),
        AppTrendPoint(value = 25.02f, amount = "\$25.02", date = "Jun 5,2025"),
        AppTrendPoint(value = 8.39f, amount = "\$8.39", date = "Jun 6,2025"),
        AppTrendPoint(value = 22.87f, amount = "\$22.87", date = "Jun 7,2025"),
        AppTrendPoint(value = 8.17f, amount = "\$8.17", date = "Jun 8,2025"),
    )

    val TrendPreviousValues = listOf(6.7f, 21.7f, 15.2f, 19.6f, 17.5f, 19.0f, 15.7f)

    // Change cards: the category whose price rose the most in the period and the one whose price
    // dropped the most. The percent is a whole percent and the amount is already formatted.
    // The decrease sample uses the Google One logo until the Netflix logo asset is added.
    const val LargestIncreaseAmount = "\$104.99"
    const val LargestIncreasePercent = 2
    val LargestIncreaseLeading = AppTransactionLeading.Icon(
        R.drawable.ic_badge_flame,
        AppIconBadgeTone.WarningTonal,
    )
    const val LargestDecreaseAmount = "\$156.00"
    const val LargestDecreasePercent = 4
    val LargestDecreaseLeading = AppTransactionLeading.Image(R.drawable.img_logo_google_one)

    // AI projection card: next month's estimate and the expected drop.
    const val AiProjectionEstimate = "\$310.00"
    const val AiProjectionDrop = "\$38.50"
}