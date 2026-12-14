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
import com.appeks.duevox.R
import com.appeks.duevox.core.design.components.AppButton
import com.appeks.duevox.core.design.theme.AppSpacing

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
    onOpenNumberCircles: () -> Unit,
    onOpenAppLogo: () -> Unit,
    onOpenInfoBanner: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(AppSpacing.Lg),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.Sm, Alignment.CenterVertically),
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
        AppButton(
            text = stringResource(R.string.button_open_number_circles),
            onClick = onOpenNumberCircles,
            modifier = Modifier.fillMaxWidth(),
        )
        AppButton(
            text = stringResource(R.string.button_open_app_logo),
            onClick = onOpenAppLogo,
            modifier = Modifier.fillMaxWidth(),
        )
        AppButton(
            text = stringResource(R.string.button_open_info_banner),
            onClick = onOpenInfoBanner,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}