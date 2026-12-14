package com.appeks.duevox.core.design.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.Dp
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppOpacity
import com.appeks.duevox.core.design.theme.AppShapes
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.dropShadow

/**
 * Shared card style of every chip ([AppSelectorChip], [AppActionChip], [AppIconChip]): `backgroundPrimary`
 * fill, inside `border` stroke, [AppShapes.Chip] corners, minimum height
 * [AppDimensions.ChipHeight] and a soft two-layer shadow (`contentPrimary`).
 * Width follows the content, but is never below [minWidth].
 * [overlay] is drawn above the card, in the bounds of the visible card, and is not clipped by it.
 *
 * Internal on purpose: screens use the concrete chips, which decide the content and the
 * [contentColor]. Add a new chip by composing this container instead of copying its style.
 *
 * The shadow is drawn by `dropShadow` and looks the same on every API level. The chip is not a
 * `Surface`, because `Surface(onClick)` adds the 48dp touch target after the caller's modifier,
 * which would size the shadow to the touch target instead of the visible chip.
 */
@Composable
internal fun AppChipContainer(
    onClick: () -> Unit,
    contentColor: Color,
    modifier: Modifier = Modifier,
    minWidth: Dp = Dp.Unspecified,
    minHeight: Dp = AppDimensions.ChipHeight,
    horizontalPadding: Dp = AppDimensions.ChipHorizontalPadding,
    shape: Shape = AppShapes.Chip,
    containerColor: Color = MaterialTheme.appColors.backgroundPrimary,
    showBorder: Boolean = true,
    // Turn off for translucent fills: the shadow would show through them.
    showShadow: Boolean = true,
    overlay: @Composable BoxScope.() -> Unit = {},
    content: @Composable RowScope.() -> Unit,
) {
    val colors = MaterialTheme.appColors

    // Outer box: the 48dp touch target. Inner box: the visible card, so overlays align to it.
    Box(
        modifier = modifier.minimumInteractiveComponentSize(),
        contentAlignment = Alignment.Center,
        propagateMinConstraints = true,
    ) {
        Box(propagateMinConstraints = true) {
            CompositionLocalProvider(LocalContentColor provides contentColor) {
                Row(
                    modifier = Modifier
                        .sizeIn(minWidth = minWidth, minHeight = minHeight)
                        .then(
                            if (showShadow) {
                                Modifier
                                    .dropShadow(
                                        shape = shape,
                                        color = colors.contentPrimary.copy(alpha = AppOpacity.ChipShadowAmbient),
                                        blur = AppDimensions.ChipShadowAmbientBlur,
                                        offsetY = AppDimensions.ChipShadowAmbientOffsetY,
                                    )
                                    .dropShadow(
                                        shape = shape,
                                        color = colors.contentPrimary.copy(alpha = AppOpacity.ChipShadowContact),
                                        blur = AppDimensions.ChipShadowContactBlur,
                                        offsetY = AppDimensions.ChipShadowContactOffsetY,
                                    )
                            } else {
                                Modifier
                            },
                        )
                        .clip(shape)
                        .background(containerColor)
                        // Modifier.border draws inside the shape bounds, as the design asks.
                        .then(
                            if (showBorder) {
                                Modifier.border(AppDimensions.ChipBorderWidth, colors.border, shape)
                            } else {
                                Modifier
                            },
                        )
                        .clickable(role = Role.Button, onClick = onClick)
                        .padding(horizontal = horizontalPadding),
                    horizontalArrangement = Arrangement.spacedBy(
                        AppDimensions.ChipContentSpacing,
                        Alignment.CenterHorizontally,
                    ),
                    verticalAlignment = Alignment.CenterVertically,
                    content = content,
                )
            }
            overlay()
        }
    }
}
