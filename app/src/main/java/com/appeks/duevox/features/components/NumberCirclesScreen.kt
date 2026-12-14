package com.appeks.duevox.features.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.appeks.duevox.core.design.components.AppNumberCircle
import com.appeks.duevox.core.design.theme.AppSpacing

/** TODO: temporary showcase of the number circle (the sample of the design reference and a few more numbers). */
@Composable
fun NumberCirclesScreen(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxSize()
            .padding(AppSpacing.Lg),
        horizontalArrangement = Arrangement.spacedBy(AppSpacing.Sm),
    ) {
        AppNumberCircle(number = 1)
        AppNumberCircle(number = 2)
        AppNumberCircle(number = 3)
        AppNumberCircle(number = 12)
    }
}
