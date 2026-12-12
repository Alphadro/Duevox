package com.appeks.duevox.core.design.components

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.runtime.Immutable

/**
 * Describes one entry of [BottomNavigationBar].
 *
 * The component is intentionally independent from Navigation: [route] is an opaque id that
 * the caller maps to its own destinations.
 *
 * @param labelRes string resource of the visible label.
 * @param iconRes icon shown while the item is not selected.
 * @param selectedIconRes icon shown while the item is selected.
 */
@Immutable
data class BottomNavigationItem(
    val route: String,
    @StringRes val labelRes: Int,
    @DrawableRes val iconRes: Int,
    @DrawableRes val selectedIconRes: Int,
)