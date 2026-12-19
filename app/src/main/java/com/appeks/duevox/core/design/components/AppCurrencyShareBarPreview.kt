package com.appeks.duevox.core.design.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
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

@Preview(name = "Light", widthDp = 380)
@Composable
private fun AppCurrencyShareBarLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { AppCurrencyShareBarGallery() }
}

@Preview(name = "Dark", widthDp = 380)
@Composable
private fun AppCurrencyShareBarDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { AppCurrencyShareBarGallery() }
}

@Composable
private fun AppCurrencyShareBarGallery() {
    val eur = AppCurrencyShare(stringResource(R.string.list_sample_eur), 70, "€345")
    val usd = AppCurrencyShare(stringResource(R.string.list_sample_usd), 25, "$45")
    val gbp = AppCurrencyShare(stringResource(R.string.list_sample_gbp), 5, "£12")

    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppSpacing.Lg),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.Md),
        ) {
            // Three currencies: the most the bar shows. The smallest segment is too thin for its label, so it shows none.
            AppCurrencyShareBar(items = listOf(eur, usd, gbp))
            AppCurrencyShareBar(items = listOf(eur.copy(percent = 60), usd.copy(percent = 40)))
            // One currency: the bar is a single segment.
            AppCurrencyShareBar(items = listOf(eur.copy(percent = 100)))
        }
    }
}