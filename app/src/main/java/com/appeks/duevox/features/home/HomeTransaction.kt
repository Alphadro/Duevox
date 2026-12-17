package com.appeks.duevox.features.home

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.appeks.duevox.core.design.components.AppTagSize
import com.appeks.duevox.core.design.components.AppTagTone
import com.appeks.duevox.core.design.components.AppTransactionLeading
import com.appeks.duevox.core.design.components.AppTransactionProgress
import com.appeks.duevox.core.design.components.AppTransactionSubtitleTone
import java.time.LocalDate

/**
 * UI state of one transaction card on Home. A real data source will map its domain model to
 * this class later; the screen only renders it.
 *
 * @param title the transaction name; it is data (typed by the user), not a UI string.
 * @param amount the already formatted price.
 * @param subtitle UI text under the title; ignored when [date] is set.
 */
data class HomeTransaction(
    val title: String,
    val amount: String,
    val leading: AppTransactionLeading,
    @StringRes val subtitle: Int? = null,
    val subtitleTone: AppTransactionSubtitleTone = AppTransactionSubtitleTone.Default,
    val date: LocalDate? = null,
    val progress: AppTransactionProgress? = null,
    val tag: HomeTransactionTag? = null,
)

/** Tag shown after the text of a [HomeTransaction]. */
data class HomeTransactionTag(
    @StringRes val text: Int,
    val tone: AppTagTone,
    val size: AppTagSize = AppTagSize.Large,
    @DrawableRes val icon: Int? = null,
)
