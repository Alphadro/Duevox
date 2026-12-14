package com.appeks.duevox.core.design.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppOpacity
import com.appeks.duevox.core.design.theme.AppShapes
import com.appeks.duevox.core.design.theme.accentGradient
import com.appeks.duevox.core.design.theme.appColors

/** Color role of an [AppIconBadge]. */
enum class AppIconBadgeTone {
    /** `backgroundPrimary` fill, `brandPrimary` icon. */
    Background,

    /** `brandPrimary` at tonal opacity, `brandPrimary` icon. */
    Brand,

    /** `info` at tonal opacity, `info` icon. */
    Info,

    /** `accent` at tonal opacity, `accent` icon. */
    AccentTonal,

    /** `accentLight` to `accent` gradient, `onBrand` icon. */
    AccentGradient,

    /** `success` fill, `onBrand` icon. */
    Success,
}

/** Side length of an [AppIconBadge]. */
enum class AppIconBadgeSize(val dimension: Dp) {
    ExtraLarge(AppDimensions.IconBadgeSizeExtraLarge),
    Large(AppDimensions.IconBadgeSizeLarge),
    Medium(AppDimensions.IconBadgeSizeMedium),
    Small(AppDimensions.IconBadgeSizeSmall),
    Compact(AppDimensions.IconBadgeSizeCompact),
    ExtraSmall(AppDimensions.IconBadgeSizeExtraSmall),
}

/** Outline of an [AppIconBadge]. */
enum class AppIconBadgeShape {
    RoundedSquare,
    Circle,
}

/**
 * Display-only icon badge: a rounded square or a circle with one centered [icon]. It has no
 * click action; for a tappable icon use [AppIconChip].
 *
 * The icon is drawn at its drawable's own size and tinted with the tone's content color, the
 * same convention as [AppButton].
 *
 * @param contentDescription leave `null` when the badge is decorative (the usual case, because
 * a label sits next to it); pass text only when the icon carries meaning on its own.
 */
@Composable
fun AppIconBadge(
    @DrawableRes icon: Int,
    modifier: Modifier = Modifier,
    tone: AppIconBadgeTone = AppIconBadgeTone.Background,
    size: AppIconBadgeSize = AppIconBadgeSize.Large,
    shape: AppIconBadgeShape = AppIconBadgeShape.RoundedSquare,
    contentDescription: String? = null,
) {
    val colors = MaterialTheme.appColors
    val badgeShape = when (shape) {
        AppIconBadgeShape.RoundedSquare -> AppShapes.IconBadge
        AppIconBadgeShape.Circle -> AppShapes.IconBadgeCircle
    }
    val containerColor = when (tone) {
        AppIconBadgeTone.Background -> colors.backgroundPrimary
        AppIconBadgeTone.Brand -> colors.brandPrimary.copy(alpha = AppOpacity.TonalFill)
        AppIconBadgeTone.Info -> colors.info.copy(alpha = AppOpacity.TonalFill)
        AppIconBadgeTone.AccentTonal -> colors.accent.copy(alpha = AppOpacity.TonalFill)
        AppIconBadgeTone.Success -> colors.success
        // Not used: the gradient brush below replaces the fill.
        AppIconBadgeTone.AccentGradient -> Color.Transparent
    }
    val contentColor = when (tone) {
        AppIconBadgeTone.Background,
        AppIconBadgeTone.Brand -> colors.brandPrimary
        AppIconBadgeTone.Info -> colors.info
        AppIconBadgeTone.AccentTonal -> colors.accent
        AppIconBadgeTone.AccentGradient,
        AppIconBadgeTone.Success -> colors.onBrand
    }

    Box(
        modifier = modifier
            .size(size.dimension)
            .then(
                if (tone == AppIconBadgeTone.AccentGradient) {
                    Modifier.background(colors.accentGradient, badgeShape)
                } else {
                    Modifier.background(containerColor, badgeShape)
                },
            ),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            painter = painterResource(icon),
            contentDescription = contentDescription,
            tint = contentColor,
        )
    }
}
