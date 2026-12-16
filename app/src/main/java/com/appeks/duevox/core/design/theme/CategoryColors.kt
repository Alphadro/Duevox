package com.appeks.duevox.core.design.theme

import androidx.compose.ui.graphics.Color

/** Spending categories that have their own color, for example as calendar markers. */
enum class SpendingCategory {
    Entertainment,
    Utilities,
    Finance,
    Insurance,
    Health,
    Living,
}

fun AppColors.categoryColor(category: SpendingCategory): Color = when (category) {
    SpendingCategory.Entertainment -> chartPink
    SpendingCategory.Utilities -> info
    SpendingCategory.Finance -> brandPrimary
    SpendingCategory.Insurance -> warning
    SpendingCategory.Health -> success
    SpendingCategory.Living -> accent
}
