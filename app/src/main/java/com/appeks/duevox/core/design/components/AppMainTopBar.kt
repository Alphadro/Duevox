package com.appeks.duevox.core.design.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.appeks.duevox.R

/**
 * Header of the main screens (Home, Analytics, Calendar, Settings): the [AppBrandTopBar] with the
 * currency selector and the notification chip, in the same arrangement as the Home header.
 *
 * The bar adds no outer padding; the screen applies its own margin. Both chips reserve a 48dp
 * touch target around their 35dp shape, so content placed under the bar uses
 * `AppDimensions.MainHeaderContentPadding` as its top padding to get the shared visible gap.
 *
 * TODO: the currency is fixed to USD and the chips have no destination in the agreed scope yet,
 *  so the callbacks default to no-ops. Replace them when the destinations exist.
 *
 * @param notificationCount number shown on the notification chip badge.
 */
@Composable
fun AppMainTopBar(
    notificationCount: Int,
    modifier: Modifier = Modifier,
    onCurrencyClick: () -> Unit = {},
    onNotificationsClick: () -> Unit = {},
) {
    AppBrandTopBar(modifier = modifier) {
        AppSelectorChip(
            text = stringResource(R.string.chip_usd),
            onClick = onCurrencyClick,
            leadingImage = R.drawable.img_flag_us,
        )
        AppIconChip(
            icon = R.drawable.ic_chip_notification,
            contentDescription = stringResource(R.string.icon_chip_reminders),
            onClick = onNotificationsClick,
            size = AppIconChipSize.Medium,
        ) { AppCountBadge(count = notificationCount) }
    }
}