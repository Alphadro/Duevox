package com.appeks.duevox.core.design.theme

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush

/** Linear gradient from bottom-left to top-right: brandPrimary to brandAccent. */
val AppColors.primaryButtonGradient: Brush
    get() = Brush.linearGradient(
        colors = listOf(brandPrimary, brandAccent),
        start = Offset(0f, Float.POSITIVE_INFINITY),
        end = Offset(Float.POSITIVE_INFINITY, 0f),
    )
