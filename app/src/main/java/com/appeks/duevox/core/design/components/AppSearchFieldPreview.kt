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

@Preview(name = "Light", widthDp = 360)
@Composable
private fun AppSearchFieldLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { AppSearchFieldGallery() }
}

@Preview(name = "Dark", widthDp = 360)
@Composable
private fun AppSearchFieldDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { AppSearchFieldGallery() }
}

@Composable
private fun AppSearchFieldGallery() {
    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        Column(
            modifier = Modifier.padding(AppSpacing.Lg),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.Md),
        ) {
            // Empty: shows the hint.
            AppSearchField(
                value = "",
                onValueChange = {},
                hint = stringResource(R.string.search_hint_currency),
            )
            // With text: the hint is hidden.
            AppSearchField(
                value = stringResource(R.string.search_sample_query),
                onValueChange = {},
                hint = stringResource(R.string.search_hint_currency),
            )
        }
    }
}
