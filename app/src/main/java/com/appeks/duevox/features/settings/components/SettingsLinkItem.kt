package com.appeks.duevox.features.settings.components

import androidx.annotation.DrawableRes

/**
 * One row of a [SettingsLinksCard].
 *
 * @param title name of the row.
 * @param icon drawable of the row's icon badge.
 * @param onClick called when the row is tapped.
 */
data class SettingsLinkItem(
    val title: String,
    @DrawableRes val icon: Int,
    val onClick: () -> Unit,
)
