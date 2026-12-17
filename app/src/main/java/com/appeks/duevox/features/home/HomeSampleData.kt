package com.appeks.duevox.features.home

import com.appeks.duevox.R
import com.appeks.duevox.core.design.components.AppIconBadgeTone
import com.appeks.duevox.core.design.components.AppTagTone
import com.appeks.duevox.core.design.components.AppTransactionLeading
import com.appeks.duevox.core.design.components.AppTransactionProgress
import com.appeks.duevox.core.design.components.AppTransactionSubtitleTone
import java.time.LocalDate

/** Mock data of the Home screen, until a real data source exists. */
internal object HomeSampleData {
    const val MonthlyExpenses = "$ 1,250.00"

    /** Count shown on the notification chip badge. */
    const val NotificationCount = 5
    const val SubscriptionsCount = 3
    const val BillsCount = 2
    const val InstallmentsCount = 4
    const val ExpirationsCount = 1

    // Service logos: drawables img_logo_google_one and img_logo_adobe_creative_cloud.
    val Transactions = listOf(
        HomeTransaction(
            title = "Car Loan",
            amount = "$15.99",
            leading = AppTransactionLeading.Icon(R.drawable.ic_badge_car, AppIconBadgeTone.Info),
            subtitle = R.string.transaction_sample_installment,
            progress = AppTransactionProgress(current = 4, total = 12),
        ),
        HomeTransaction(
            title = "Electricity Bill",
            amount = "$45.2",
            leading = AppTransactionLeading.Icon(
                R.drawable.ic_badge_flame,
                AppIconBadgeTone.WarningTonal,
            ),
            subtitle = R.string.transaction_sample_due_soon,
        ),
        HomeTransaction(
            title = "Google One",
            amount = "$15.99",
            leading = AppTransactionLeading.Image(R.drawable.img_logo_google_one),
            date = LocalDate.of(2026, 6, 18),
            tag = HomeTransactionTag(
                text = R.string.tag_due_soon,
                tone = AppTagTone.Warning,
                icon = R.drawable.ic_tag_clock,
            ),
        ),
        HomeTransaction(
            title = "Adobe Creative Cloud",
            amount = "$0.00",
            leading = AppTransactionLeading.Image(R.drawable.img_logo_adobe_creative_cloud),
            subtitle = R.string.transaction_sample_free_trial,
            subtitleTone = AppTransactionSubtitleTone.Accent,
        ),
    )
}
