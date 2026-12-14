package com.appeks.duevox.core.design.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppOpacity
import com.appeks.duevox.core.design.theme.AppShapes
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography
import com.appeks.duevox.core.design.theme.primaryButtonGradient

enum class AppButtonVariant {
    /** brandPrimary to brandAccent gradient, large height. */
    Gradient,

    /** Solid brandPrimary. */
    Primary,

    /** brandPrimary at low opacity with a border. */
    PrimaryTonal,

    /** Solid accent. */
    Accent,

    /** accent at low opacity with a border. */
    AccentTonal,

    /** Solid error. */
    Destructive,
}

/**
 * The DueVox button. Width follows the content unless [modifier] sets it.
 *
 * Icons are drawn at their drawable's own size and tinted with the content color.
 */
@Composable
fun AppButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variant: AppButtonVariant = AppButtonVariant.Gradient,
    @DrawableRes leadingIcon: Int? = null,
    @DrawableRes trailingIcon: Int? = null,
) {
    val colors = MaterialTheme.appColors
    val isGradient = variant == AppButtonVariant.Gradient
    val isTonal = variant == AppButtonVariant.PrimaryTonal ||
        variant == AppButtonVariant.AccentTonal

    val baseColor = when (variant) {
        AppButtonVariant.Gradient,
        AppButtonVariant.Primary,
        AppButtonVariant.PrimaryTonal -> colors.brandPrimary
        AppButtonVariant.Accent,
        AppButtonVariant.AccentTonal -> colors.accent
        AppButtonVariant.Destructive -> colors.error
    }
    val containerColor = when {
        isGradient -> Color.Transparent
        variant == AppButtonVariant.AccentTonal ->
            baseColor.copy(alpha = AppOpacity.AccentTonalFill)
        isTonal -> baseColor.copy(alpha = AppOpacity.TonalFill)
        else -> baseColor
    }
    val hasBorder = isTonal || variant == AppButtonVariant.Accent
    val height = if (isGradient) AppDimensions.ButtonHeightLarge else AppDimensions.ButtonHeight
    // The large gradient button has its own label style (confirmed by the design).
    val textStyle = if (isGradient) {
        MaterialTheme.appTypography.spendingItemTitle
    } else {
        MaterialTheme.appTypography.buttonLabel
    }

    Surface(
        onClick = onClick,
        modifier = modifier.heightIn(min = height),
        shape = AppShapes.Button,
        color = containerColor,
        contentColor = if (isTonal) baseColor else colors.onBrand,
        border = if (hasBorder) {
            BorderStroke(
                AppDimensions.ButtonBorderWidth,
                baseColor.copy(alpha = AppOpacity.TonalBorder),
            )
        } else {
            null
        },
    ) {
        Row(
            modifier = (if (isGradient) {
                Modifier.background(colors.primaryButtonGradient)
            } else {
                Modifier
            }).padding(horizontal = AppDimensions.ButtonHorizontalPadding),
            horizontalArrangement = Arrangement.spacedBy(
                AppDimensions.ButtonIconSpacing,
                Alignment.CenterHorizontally,
            ),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            leadingIcon?.let {  Icon(
                painterResource(it),
                contentDescription = null,
                modifier = Modifier.size(AppDimensions.ButtonIconSize),
            ) }
            Text(
                text = text,
                style = textStyle,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f, fill = false),
            )
            trailingIcon?.let {   Icon(
                painterResource(it),
                contentDescription = null,
                modifier = Modifier.size(AppDimensions.ButtonIconSize),
            ) }
        }
    }
}
