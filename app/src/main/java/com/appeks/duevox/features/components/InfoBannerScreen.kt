package com.appeks.duevox.features.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.appeks.duevox.R
import com.appeks.duevox.core.design.components.AppInfoBanner
import com.appeks.duevox.core.design.theme.AppSpacing

/** TODO: temporary showcase of the info banner (the sample of the design reference). */
@Composable
fun InfoBannerScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(AppSpacing.Lg),
    ) {
        AppInfoBanner(
            text = stringResource(R.string.banner_update_available),
            onClick = {},
            icon = R.drawable.ic_banner_megaphone,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}
