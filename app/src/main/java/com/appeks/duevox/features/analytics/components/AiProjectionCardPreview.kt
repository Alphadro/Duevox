package com.appeks.duevox.features.analytics.components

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
import com.appeks.duevox.features.analytics.AnalyticsSampleData

@Preview(name = "Light", widthDp = 380)
@Composable
private fun AiProjectionCardLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { AiProjectionCardSample() }
}

@Preview(name = "Dark", widthDp = 380)
@Composable
private fun AiProjectionCardDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { AiProjectionCardSample() }
}

@Composable
private fun AiProjectionCardSample() {
    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        AiProjectionCard(
            title = stringResource(R.string.ai_projection_title),
            body = stringResource(
                R.string.ai_projection_body,
                AnalyticsSampleData.AiProjectionEstimate,
                AnalyticsSampleData.AiProjectionDrop,
            ),
            onClick = {},
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppSpacing.Lg),
        )
    }
}
