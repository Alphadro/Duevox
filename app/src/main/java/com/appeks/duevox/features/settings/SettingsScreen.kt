package com.appeks.duevox.features.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.appeks.duevox.R
import com.appeks.duevox.core.design.components.AppButton
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.appColors

/**
 * TODO: placeholder used only to verify navigation. Replace with the real screen.
 * [onOpenDetails] exists only to test internal-route behavior (hidden bar, back stack).
 * [onOpenComponents] is the temporary entry point to the component showcase.
 */
@Composable
fun SettingsScreen(
    onOpenDetails: () -> Unit,
    onOpenComponents: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(AppSpacing.Lg),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.Sm, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = stringResource(R.string.placeholder_settings),
            color = MaterialTheme.appColors.contentPrimary,
        )
        Button(onClick = onOpenDetails) {
            Text(text = stringResource(R.string.placeholder_open_details))
        }
        // TODO: temporary entry point to the component showcase.
        AppButton(
            text = stringResource(R.string.button_open_components),
            onClick = onOpenComponents,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}
