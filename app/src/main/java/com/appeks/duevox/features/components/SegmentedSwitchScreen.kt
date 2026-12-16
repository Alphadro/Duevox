package com.appeks.duevox.features.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.appeks.duevox.R
import com.appeks.duevox.core.design.components.AppSegmentedSwitch
import com.appeks.duevox.core.design.theme.AppSpacing

/**
 * TODO: temporary showcase of the segmented switch, for visual checks.
 *
 * 1. The sample of the design reference (Month selected, static).
 * 2. The other state (Timeline selected, static).
 * 3. A sample that switches when tapped.
 */
@Composable
fun SegmentedSwitchScreen(modifier: Modifier = Modifier) {
    var selectedIndex by remember { mutableIntStateOf(0) }
    val month = stringResource(R.string.segmented_switch_month)
    val timeline = stringResource(R.string.segmented_switch_timeline)

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(AppSpacing.Lg),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.Xl),
    ) {
        AppSegmentedSwitch(
            startText = month,
            endText = timeline,
            selectedIndex = 0,
            onSelectedIndexChange = {},
        )
        AppSegmentedSwitch(
            startText = month,
            endText = timeline,
            selectedIndex = 1,
            onSelectedIndexChange = {},
        )
        AppSegmentedSwitch(
            startText = month,
            endText = timeline,
            selectedIndex = selectedIndex,
            onSelectedIndexChange = { selectedIndex = it },
        )
    }
}
