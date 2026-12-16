package com.appeks.duevox.core.design.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.appeks.duevox.R
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.AppTheme
import com.appeks.duevox.core.design.theme.ThemeMode
import com.appeks.duevox.core.design.theme.appColors

@Preview(name = "Light", widthDp = 220)
@Composable
private fun AppSegmentedSwitchLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { AppSegmentedSwitchGallery() }
}

@Preview(name = "Dark", widthDp = 220)
@Composable
private fun AppSegmentedSwitchDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { AppSegmentedSwitchGallery() }
}

@Composable
private fun AppSegmentedSwitchGallery() {
    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        Column(
            modifier = Modifier.padding(AppSpacing.Lg),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.Lg),
        ) {
            AppSegmentedSwitch(
                startText = stringResource(R.string.segmented_switch_month),
                endText = stringResource(R.string.segmented_switch_timeline),
                selectedIndex = 0,
                onSelectedIndexChange = {},
            )
            AppSegmentedSwitch(
                startText = stringResource(R.string.segmented_switch_month),
                endText = stringResource(R.string.segmented_switch_timeline),
                selectedIndex = 1,
                onSelectedIndexChange = {},
            )
        }
    }
}
