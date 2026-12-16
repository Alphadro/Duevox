package com.appeks.duevox.features.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.appeks.duevox.core.design.components.AppToggle
import com.appeks.duevox.core.design.theme.AppSpacing

/**
 * TODO: temporary showcase of the toggle, for visual checks.
 *
 * 1. The two states of the design reference (static).
 * 2. A sample that switches when tapped.
 */
@Composable
fun ToggleScreen(modifier: Modifier = Modifier) {
    var checked by remember { mutableStateOf(true) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(AppSpacing.Lg),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.Lg),
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(AppSpacing.Lg)) {
            AppToggle(checked = true, onCheckedChange = {})
            AppToggle(checked = false, onCheckedChange = {})
        }
        AppToggle(checked = checked, onCheckedChange = { checked = it })
    }
}
