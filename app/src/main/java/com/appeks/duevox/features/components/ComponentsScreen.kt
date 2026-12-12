package com.appeks.duevox.features.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.appeks.duevox.R
import com.appeks.duevox.core.design.components.AppButton

/** TODO: temporary index of shared components. */
@Composable
fun ComponentsScreen(
    onOpenButtons: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp),
        contentAlignment = Alignment.Center,
    ) {
        AppButton(
            text = stringResource(R.string.button_open_buttons),
            onClick = onOpenButtons,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}
