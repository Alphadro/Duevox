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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppOpacity
import com.appeks.duevox.core.design.theme.AppShapes
import com.appeks.duevox.core.design.theme.appColors

/** Color role of an [AppIconBadge]. */
enum class AppIconBadgeTone {
    /** `background` fill, `brandPrimary` icon. */
    Background,

    /** `brandPrimary` at low opacity, `brandPrimary` icon. */
    Brand,

    /** `freeTrial` at low opacity, `freeTrial` icon. */
    Blue,
}

/** Side length of an [AppIconBadge]. */
enum class AppIconBadgeSize(val dimension: Dp) {
    Large(AppDimensions.IconBadgeSizeLarge),
    Medium(AppDimensions.IconBadgeSizeMedium),
    Small(AppDimensions.IconBadgeSizeSmall),
    ExtraSmall(AppDimensions.IconBadgeSizeExtraSmall),
}

/**
 * Display-only icon badge: a rounded square with one centered [icon]. It has no click action;
 * for a tappable icon use [AppIconChip].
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
    contentDescription: String? = null,
) {
    val colors = MaterialTheme.appColors
    val containerColor = when (tone) {
        AppIconBadgeTone.Background -> colors.background
        AppIconBadgeTone.Brand -> colors.brandPrimary.copy(alpha = AppOpacity.TonalFill)
        AppIconBadgeTone.Blue -> colors.freeTrial.copy(alpha = AppOpacity.IconBadgeAccentFill)
    }
    val contentColor = when (tone) {
        AppIconBadgeTone.Background,
        AppIconBadgeTone.Brand -> colors.brandPrimary
        AppIconBadgeTone.Blue -> colors.freeTrial
    }

    Box(
        modifier = modifier
            .size(size.dimension)
            .background(containerColor, AppShapes.IconBadge),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            painter = painterResource(icon),
            contentDescription = contentDescription,
            tint = contentColor,
        )
    }
}