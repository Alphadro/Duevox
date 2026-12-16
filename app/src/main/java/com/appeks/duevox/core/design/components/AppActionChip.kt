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
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography

/**
 * Action chip: a tappable pill that triggers an action or navigation ("View Analytics >",
 * "Skip"). Content is text only, or text with a [leadingIcon] and/or a [trailingIcon].
 *
 * Card style (fill, border, shadow, height) comes from [AppChipContainer]; text and icons use
 * `brandPrimary`.
 *
 * @param textStyle approved styles: `setItemSubtitle` when the chip has icons, `setCardTitle`
 * for a text-only chip (the default).
 * @param leadingIcon icon before the text, tinted with the content color.
 * @param trailingIcon arrow after the text, tinted with the content color and drawn at
 * [AppDimensions.ChipArrowIconSize].
 */
@Composable
fun AppActionChip(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    textStyle: TextStyle = MaterialTheme.appTypography.setCardTitle,
    @DrawableRes leadingIcon: Int? = null,
    @DrawableRes trailingIcon: Int? = null,
) {
    AppChipContainer(
        onClick = onClick,
        contentColor = MaterialTheme.appColors.brandPrimary,
        modifier = modifier,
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
                modifier = Modifier.size(AppDimensions.ChipArrowIconSize),
            )
        }
    }
}
