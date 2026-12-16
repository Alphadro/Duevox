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

@Preview(name = "Light", widthDp = 400)
@Composable
private fun AppSelectorChipLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { AppSelectorChipGallery() }
}

@Preview(name = "Dark", widthDp = 400)
@Composable
private fun AppSelectorChipDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { AppSelectorChipGallery() }
}

@Composable
private fun AppSelectorChipGallery() {
    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        Column(
            modifier = Modifier.padding(AppSpacing.Lg),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.Sm),
        ) {
            AppSelectorChip(
                text = stringResource(R.string.chip_usd),
                onClick = {},
                leadingImage = R.drawable.img_flag_us,
            )
            AppSelectorChip(text = stringResource(R.string.chip_monthly), onClick = {})
            AppSelectorChip(text = stringResource(R.string.chip_change), onClick = {})
            AppSelectorChip(text = stringResource(R.string.chip_eur), onClick = {})
        }
    }
}
