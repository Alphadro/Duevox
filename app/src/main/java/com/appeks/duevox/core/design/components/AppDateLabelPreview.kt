package com.appeks.duevox.core.design.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.AppTheme
import com.appeks.duevox.core.design.theme.ThemeMode
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography
import java.time.LocalDate

@Preview(name = "Light", widthDp = 200)
@Composable
private fun AppDateLabelLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { AppDateLabelGallery() }
}

@Preview(name = "Dark", widthDp = 200)
@Composable
private fun AppDateLabelDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { AppDateLabelGallery() }
}

@Composable
private fun AppDateLabelGallery() {
    val colors = MaterialTheme.appColors
    Surface(color = colors.backgroundPrimary) {
        Column(
            modifier = Modifier.padding(AppSpacing.Lg),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.Md),
        ) {
            // Default look.
            AppDateLabel(date = LocalDate.of(2026, 6, 18))
            // Custom text style, text color, icon size and icon color.
            AppDateLabel(
                date = LocalDate.of(2026, 9, 5),
                textStyle = MaterialTheme.appTypography.setCardTitle,
                textColor = colors.brandPrimary,
                iconSize = AppDimensions.TagIconSize,
                iconColor = colors.brandPrimary,
            )
        }
    }
}
