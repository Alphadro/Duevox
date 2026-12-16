package com.appeks.duevox.core.design.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.appeks.duevox.R
import com.appeks.duevox.core.design.theme.AppTheme
import com.appeks.duevox.core.design.theme.ThemeMode
import com.appeks.duevox.core.design.theme.appColors

@Preview(name = "Light", widthDp = 360)
@Composable
private fun AppOptionSelectorLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { AppOptionSelectorSample() }
}

@Preview(name = "Dark", widthDp = 360)
@Composable
private fun AppOptionSelectorDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { AppOptionSelectorSample() }
}

@Composable
private fun AppOptionSelectorSample() {
    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        AppOptionSelector(
            options = listOf(
                stringResource(R.string.option_compact),
                stringResource(R.string.option_medium),
                stringResource(R.string.option_large),
            ),
            selectedIndex = 0,
            onSelectedIndexChange = {},
        )
    }
}
