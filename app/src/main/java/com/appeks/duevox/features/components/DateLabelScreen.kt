package com.appeks.duevox.features.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.appeks.duevox.core.design.components.AppDateLabel
import com.appeks.duevox.core.design.theme.AppSpacing
import java.time.LocalDate

/**
 * TODO: temporary showcase of the date label (the sample of the design reference). It uses the
 * component defaults: `textButton` text, a 10dp icon, `contentPrimary` at 50% for both colors.
 */
@Composable
fun DateLabelScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(AppSpacing.Lg),
    ) {
        AppDateLabel(date = LocalDate.of(2026, 6, 18))
    }
}
