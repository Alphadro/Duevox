package com.appeks.duevox.features.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.appeks.duevox.R
import com.appeks.duevox.core.design.components.AppButton
import com.appeks.duevox.core.design.theme.AppSpacing

/** TODO: temporary entry point to the component showcase. */
@Composable
fun HomeScreen(
    onOpenComponents: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(AppSpacing.Lg),
        contentAlignment = Alignment.Center,
    ) {
        AppButton(
            text = stringResource(R.string.button_open_components),
            onClick = onOpenComponents,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}
