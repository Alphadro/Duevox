package com.appeks.duevox.core.design.theme

import androidx.compose.ui.unit.dp

/** Central dimension tokens. */
object AppDimensions {
    val ButtonHeight = 45.dp
    val ButtonHeightLarge = 50.dp
    val ButtonHorizontalPadding = 20.dp
    val ButtonIconSpacing = 8.dp
    val ButtonBorderWidth = 1.dp
    val ButtonIconSize = 16.dp

    // ---- Selector chip: specified by the design ----
    val ChipHeight = 35.dp
    val ChipBorderWidth = 1.dp

    // ---- Selector chip: NOT specified, estimated from the reference image ----
    // TODO(designer): confirm or replace each of these.
    val ChipHorizontalPadding = 16.dp
    val ChipContentSpacing = 6.dp
    val ChipImageSize = 16.dp
    val ChipIconSize = 16.dp
}

/** Central opacity tokens. */
object AppOpacity {
    const val TonalFill = 0.10f
    const val AccentTonalFill = 0.05f
    const val TonalBorder = 0.30f
}
