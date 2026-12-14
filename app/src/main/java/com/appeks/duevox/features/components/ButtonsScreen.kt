package com.appeks.duevox.features.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.appeks.duevox.R
import com.appeks.duevox.core.design.components.AppButton
import com.appeks.duevox.core.design.components.AppButtonVariant
import com.appeks.duevox.core.design.theme.AppSpacing

/** TODO: temporary showcase of every button sample, for visual checks. */
@Composable
fun ButtonsScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(AppSpacing.Lg),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.Sm),
    ) {
        // Icons are placeholders (navigation icons) until the real button icons are wired.
        AppButton(
            text = stringResource(R.string.button_save),
            onClick = {},
            variant = AppButtonVariant.Gradient,
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = R.drawable.ic_nav_home,
        )
        AppButton(
            text = stringResource(R.string.button_pay_now),
            onClick = {},
            variant = AppButtonVariant.Accent,
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = R.drawable.ic_nav_analytics,
        )
        AppButton(
            text = stringResource(R.string.button_next),
            onClick = {},
            variant = AppButtonVariant.Gradient,
            modifier = Modifier.fillMaxWidth(),
            trailingIcon = R.drawable.ic_nav_calendar,
        )
        AppButton(
            text = stringResource(R.string.button_confirm),
            onClick = {},
            variant = AppButtonVariant.Primary,
            modifier = Modifier.fillMaxWidth(),
        )
        AppButton(
            text = stringResource(R.string.button_apply),
            onClick = {},
            variant = AppButtonVariant.Gradient,
            modifier = Modifier.fillMaxWidth(),
        )
        AppButton(
            text = stringResource(R.string.button_add_transaction),
            onClick = {},
            variant = AppButtonVariant.Primary,
            modifier = Modifier.width(191.dp),
            leadingIcon = R.drawable.ic_nav_analytics,
        )
        AppButton(
            text = stringResource(R.string.button_apply),
            onClick = {},
            variant = AppButtonVariant.Accent,
            modifier = Modifier.width(167.dp),
            leadingIcon = R.drawable.ic_nav_analytics,
        )
        AppButton(
            text = stringResource(R.string.button_great),
            onClick = {},
            variant = AppButtonVariant.Primary,
            modifier = Modifier.width(170.dp),
        )
        AppButton(
            text = stringResource(R.string.button_view_all_notifications),
            onClick = {},
            variant = AppButtonVariant.PrimaryTonal,
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = R.drawable.ic_nav_home,
            trailingIcon = R.drawable.ic_nav_calendar,
        )
        AppButton(
            text = stringResource(R.string.button_share_transactions),
            onClick = {},
            variant = AppButtonVariant.AccentTonal,
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = R.drawable.ic_nav_analytics,
        )
        AppButton(
            text = stringResource(R.string.button_keep_subscription),
            onClick = {},
            variant = AppButtonVariant.AccentTonal,
            modifier = Modifier.fillMaxWidth(),
        )
        AppButton(
            text = stringResource(R.string.button_use_keyboard),
            onClick = {},
            variant = AppButtonVariant.PrimaryTonal,
            modifier = Modifier.width(161.dp),
            leadingIcon = R.drawable.ic_nav_calendar,
        )
        AppButton(
            text = stringResource(R.string.button_cancel),
            onClick = {},
            variant = AppButtonVariant.AccentTonal,
            modifier = Modifier.width(166.dp),
        )
        AppButton(
            text = stringResource(R.string.button_edit),
            onClick = {},
            variant = AppButtonVariant.PrimaryTonal,
            modifier = Modifier.width(106.dp),
            leadingIcon = R.drawable.ic_nav_settings,
        )
        AppButton(
            text = stringResource(R.string.button_cancel_subscription),
            onClick = {},
            variant = AppButtonVariant.Destructive,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}
