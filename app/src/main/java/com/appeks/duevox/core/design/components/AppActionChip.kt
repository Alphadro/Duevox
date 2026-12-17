package com.appeks.duevox.core.design.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppOpacity
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography

/** Fill of an [AppActionChip]. */
enum class AppActionChipFill {
    /** `backgroundPrimary` with the soft shadow. */
    Solid,

    /**
     * `backgroundPrimary` at [AppOpacity.ActionChipTranslucentFill], without the shadow (it
     * would show through the fill). For chips drawn over an illustration.
     */
    Translucent,
}

/**
 * Action chip: a tappable pill that triggers an action or navigation ("View Analytics >",
 * "Skip"). Content is text only, or text with a [leadingIcon] and/or a [trailingIcon].
 *
 * Card style (fill, border, shadow, height) comes from [AppChipContainer]; text and icons use
 * `brandPrimary`.
 *
 * @param fill [AppActionChipFill.Solid] by default; [AppActionChipFill.Translucent] lets the
 * content behind the chip show through. Text and icons keep full opacity in both.
 * @param textStyle approved styles: `setItemSubtitle` when the chip has icons, `setCardTitle`
 * for a text-only chip (the default).
 * @param leadingIcon icon before the text, tinted with the content color.
 * @param trailingIcon arrow after the text, tinted with the content color and drawn at
 * [AppDimensions.ActionChipArrowIconSize].
 */
@Composable
fun AppActionChip(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    fill: AppActionChipFill = AppActionChipFill.Solid,
    textStyle: TextStyle = MaterialTheme.appTypography.setCardTitle,
    @DrawableRes leadingIcon: Int? = null,
    @DrawableRes trailingIcon: Int? = null,
) {
    val colors = MaterialTheme.appColors
    val isTranslucent = fill == AppActionChipFill.Translucent

    AppChipContainer(
        onClick = onClick,
        contentColor = colors.brandPrimary,
        modifier = modifier,
        containerColor = if (isTranslucent) {
            colors.backgroundPrimary.copy(alpha = AppOpacity.ActionChipTranslucentFill)
        } else {
            colors.backgroundPrimary
        },
        showShadow = !isTranslucent,
    ) {
        leadingIcon?.let {
            Icon(
                painter = painterResource(it),
                contentDescription = null,
                modifier = Modifier.size(AppDimensions.ChipIconSize),
            )
        }
        Text(
            text = text,
            style = textStyle,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f, fill = false),
        )
        trailingIcon?.let {
            Icon(
                painter = painterResource(it),
                contentDescription = null,
                modifier = Modifier.size(AppDimensions.ActionChipArrowIconSize),
            )
        }
    }
}
