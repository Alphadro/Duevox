package com.appeks.duevox.features.settings.components

import androidx.annotation.DrawableRes
import com.appeks.duevox.core.design.components.AppTagTone

/**
 * One row of a [SettingsGroupCard].
 *
 * @param title name of the setting.
 * @param subtitle current value of the setting.
 * @param icon drawable of the row's icon badge.
 * @param tagText optional text of the tag after the title; `null` shows no tag.
 * @param tagTone color role of the tag.
 * @param onClick called when the row is tapped.
 */
data class SettingsGroupItem(
    val title: String,
    val subtitle: String,
    @DrawableRes val icon: Int,
    val onClick: () -> Unit,
    val tagText: String? = null,
    val tagTone: AppTagTone = AppTagTone.Success,
)