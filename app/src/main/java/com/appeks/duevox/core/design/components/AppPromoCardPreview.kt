package com.appeks.duevox.core.design.components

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
private fun AppPromoCardLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { AppPromoCardSample() }
}

@Preview(name = "Dark", widthDp = 380)
@Composable
private fun AppPromoCardDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { AppPromoCardSample() }
}

@Composable
private fun AppPromoCardSample() {
    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        AppPromoCard(
            title = stringResource(R.string.settings_widget_customizer_title),
            body = stringResource(R.string.settings_widget_customizer_subtitle),
            background = R.drawable.img_widget_customizer_bg,
            image = R.drawable.img_widget_customizer_icon,
            onClick = {},
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppSpacing.Lg),
        )
    }
}