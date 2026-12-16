package com.appeks.duevox.core.design.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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

// Icons here are placeholders (navigation icons); screens pass their own drawables.

@Preview(name = "Light", widthDp = 400)
@Composable
private fun AppButtonLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { AppButtonGallery() }
}

@Preview(name = "Dark", widthDp = 400)
@Composable
private fun AppButtonDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { AppButtonGallery() }
}

@Composable
private fun AppButtonGallery() {
    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        Column(
            modifier = Modifier.padding(AppSpacing.Lg),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.Sm),
        ) {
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
                leadingIcon = R.drawable.ic_nav_analytics,
            )
            AppButton(
                text = stringResource(R.string.button_apply),
                onClick = {},
                variant = AppButtonVariant.Accent,
                leadingIcon = R.drawable.ic_nav_analytics,
            )
            AppButton(
                text = stringResource(R.string.button_great),
                onClick = {},
                variant = AppButtonVariant.Primary,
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
                leadingIcon = R.drawable.ic_nav_calendar,
            )
            AppButton(
                text = stringResource(R.string.button_cancel),
                onClick = {},
                variant = AppButtonVariant.AccentTonal,
            )
            AppButton(
                text = stringResource(R.string.button_edit),
                onClick = {},
                variant = AppButtonVariant.PrimaryTonal,
                leadingIcon = R.drawable.ic_nav_settings,
            )
            AppButton(
                text = stringResource(R.string.button_cancel_subscription),
                onClick = {},
                variant = AppButtonVariant.Destructive,
                modifier = Modifier.fillMaxWidth(),
            )
            AppButton(
                text = stringResource(R.string.button_long_sample),
                onClick = {},
                variant = AppButtonVariant.Primary,
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = R.drawable.ic_nav_home,
                trailingIcon = R.drawable.ic_nav_calendar,
            )
        }
    }
}
