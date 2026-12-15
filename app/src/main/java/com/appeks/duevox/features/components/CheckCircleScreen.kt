package com.appeks.duevox.features.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.appeks.duevox.core.design.components.AppCheckCircle
import com.appeks.duevox.core.design.theme.AppSpacing

/** TODO: temporary showcase of the check circle (the sample of the design reference). */
@Composable
fun CheckCircleScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(AppSpacing.Lg),
    ) {
        AppCheckCircle()
    }
}
