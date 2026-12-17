package com.appeks.duevox.core.design.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import com.appeks.duevox.core.design.theme.appTypography
import com.appeks.duevox.core.design.theme.appColors

// Icons here are placeholders; screens pass their own drawables.

@Preview(name = "Light", widthDp = 400)
@Composable
private fun AppActionChipLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { AppActionChipGallery() }
}

@Preview(name = "Dark", widthDp = 400)
@Composable
private fun AppActionChipDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { AppActionChipGallery() }
}

@Composable
private fun AppActionChipGallery() {
    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        Column(
            modifier = Modifier.padding(AppSpacing.Lg),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.Sm),
        ) {
            AppActionChip(
                text = stringResource(R.string.chip_view_analytics),
                onClick = {},
                textStyle = MaterialTheme.appTypography.setItemSubtitle,
                leadingIcon = R.drawable.ic_analytics_bars,
                trailingIcon = R.drawable.ic_chevron_right,
            )
            AppActionChip(text = stringResource(R.string.chip_skip), onClick = {})
            // Translucent fill, shown over a colored surface so the see-through is visible.
            Box(
                modifier = Modifier
                    .background(MaterialTheme.appColors.brandSecondary)
                    .padding(AppSpacing.Sm),
            ) {
                AppActionChip(
                    text = stringResource(R.string.chip_view_analytics),
                    onClick = {},
                    fill = AppActionChipFill.Translucent,
                    textStyle = MaterialTheme.appTypography.setItemSubtitle,
                    leadingIcon = R.drawable.ic_analytics_bars,
                    trailingIcon = R.drawable.ic_chevron_right,
                )
            }
        }
    }
}
