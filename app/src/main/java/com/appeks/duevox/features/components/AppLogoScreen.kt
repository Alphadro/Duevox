package com.appeks.duevox.features.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.appeks.duevox.core.design.components.AppLogo
import com.appeks.duevox.core.design.theme.AppSpacing

/** TODO: temporary showcase of the app logo (icon + app name). */
@Composable
fun AppLogoScreen(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(AppSpacing.Lg),
        contentAlignment = Alignment.TopStart,
    ) {
        AppLogo()
    }
}
