package com.appeks.duevox.features.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.appeks.duevox.core.design.components.AppRadioButton
import com.appeks.duevox.core.design.theme.AppSpacing

/**
 * TODO: temporary showcase of the radio button, for visual checks.
 *
 * 1. The two states of the design reference (static).
 * 2. A sample group of three where tapping selects that one.
 */
@Composable
fun RadioButtonScreen(modifier: Modifier = Modifier) {
    var selectedIndex by remember { mutableIntStateOf(0) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(AppSpacing.Lg),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.Lg),
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(AppSpacing.Lg)) {
            AppRadioButton(selected = false, onClick = {})
            AppRadioButton(selected = true, onClick = {})
        }
        Row(horizontalArrangement = Arrangement.spacedBy(AppSpacing.Lg)) {
            repeat(3) { index ->
                AppRadioButton(
                    selected = selectedIndex == index,
                    onClick = { selectedIndex = index },
                )
            }
        }
    }
}
