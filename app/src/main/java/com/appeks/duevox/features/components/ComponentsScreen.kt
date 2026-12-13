package com.appeks.duevox.features.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
    onOpenChips: () -> Unit,
    onOpenActionChips: () -> Unit,
    onOpenIconChips: () -> Unit,
    onOpenCircleChips: () -> Unit,
    onOpenTags: () -> Unit,
    onOpenIconBadges: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterVertically),
    ) {
        AppButton(
            text = stringResource(R.string.button_open_buttons),
            onClick = onOpenButtons,
            modifier = Modifier.fillMaxWidth(),
        )
        AppButton(
            text = stringResource(R.string.button_open_chips),
            onClick = onOpenChips,
            modifier = Modifier.fillMaxWidth(),
        )
        AppButton(
            text = stringResource(R.string.button_open_action_chips),
            onClick = onOpenActionChips,
            modifier = Modifier.fillMaxWidth(),
        )
        AppButton(
            text = stringResource(R.string.button_open_icon_chips),
            onClick = onOpenIconChips,
            modifier = Modifier.fillMaxWidth(),
        )
        AppButton(
            text = stringResource(R.string.button_open_circle_chips),
            onClick = onOpenCircleChips,
            modifier = Modifier.fillMaxWidth(),
        )
        AppButton(
            text = stringResource(R.string.button_open_tags),
            onClick = onOpenTags,
            modifier = Modifier.fillMaxWidth(),
        )
        AppButton(
            text = stringResource(R.string.button_open_icon_badges),
            onClick = onOpenIconBadges,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}