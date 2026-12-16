package com.appeks.duevox.core.design.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.appeks.duevox.R
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppOpacity
import com.appeks.duevox.core.design.theme.AppShapes
import com.appeks.duevox.core.design.theme.appColors

/** Height of an [AppIconChip] and the size of its icon. */
enum class AppIconChipSize(val diameter: Dp, val iconSize: Dp) {
    Small(AppDimensions.IconChipSize, AppDimensions.IconChipIconSize),
    Medium(AppDimensions.IconChipMediumSize, AppDimensions.IconChipMediumIconSize),
}

enum class AppIconChipStyle {
    /** `backgroundPrimary` fill, `border` stroke and shadow, like the other chips. */
    Outlined,

    /** White `surface` fill and shadow, no border. */
    Surface,

    /** `brandPrimary` at low opacity; no border, no shadow. */
    Tonal,
}

/**
 * Icon chip: a small round tappable card with a centered [icon] and an optional [badge].
 *
 * Built on [AppChipContainer], so it shares the card style of the other chips.
 * Back and next chevrons are shifted toward their tip automatically (see [opticalOffsetX]).
 *
 * @param contentDescription what the chip does, read by screen readers.
 * @param contentColor tint of the icon.
 * @param iconSize the default follows [size]; pass
 * [AppDimensions.IconChipCompactIconSize] for chevrons and the close cross.
 * @param width the default makes a round chip; a larger value makes a pill.
 * @param badge any content drawn over the card; align it with `Modifier.align`.
 * See [AppStatusDot] and [AppCountBadge].
 */
@Composable
fun AppIconChip(
    @DrawableRes icon: Int,
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    size: AppIconChipSize = AppIconChipSize.Small,
    style: AppIconChipStyle = AppIconChipStyle.Outlined,
    contentColor: Color = MaterialTheme.appColors.contentPrimary,
    width: Dp = size.diameter,
    iconSize: Dp = size.iconSize,
    badge: @Composable BoxScope.() -> Unit = {},
) {
    val colors = MaterialTheme.appColors

    AppChipContainer(
        onClick = onClick,
        contentColor = contentColor,
        modifier = modifier,
        minWidth = width,
        minHeight = size.diameter,
        // No side padding: the icon is centered in the fixed width ([width]).
        horizontalPadding = 0.dp,
        shape = AppShapes.IconChip,
        containerColor = when (style) {
            AppIconChipStyle.Outlined -> colors.backgroundPrimary
            AppIconChipStyle.Surface -> colors.surface
            AppIconChipStyle.Tonal -> colors.brandPrimary.copy(alpha = AppOpacity.TonalFill)
        },
        showBorder = style == AppIconChipStyle.Outlined,
        showShadow = style != AppIconChipStyle.Tonal,
        overlay = badge,
    ) {
        Icon(
            painter = painterResource(icon),
            contentDescription = contentDescription,
            modifier = Modifier
                .offset(x = opticalOffsetX(icon))
                .size(iconSize),
        )
    }
}

/**
 * A chevron looks off-center when it is centered by its bounds, because its visual weight is on
 * the open side. This moves it toward the tip. Every other icon stays in place.
 */
private fun opticalOffsetX(@DrawableRes icon: Int): Dp = when (icon) {
    R.drawable.ic_chip_chevron_back -> -AppDimensions.ChevronOpticalOffset
    R.drawable.ic_chevron_right -> AppDimensions.ChevronOpticalOffset
    // No shift: the icon is already optically centered.
    else -> 0.dp
}