package com.appeks.duevox.features.home.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.text.TextStyle
import com.appeks.duevox.R
import com.appeks.duevox.core.design.components.AppActionChip
import com.appeks.duevox.core.design.components.AppActionChipFill
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppShapes
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography
import com.appeks.duevox.core.design.theme.softShadow

/**
 * Home card with the estimated monthly expenses, an amount visibility toggle and a shortcut
 * to Analytics. The illustration is drawn behind the content, aligned to the end.
 *
 * The height is a minimum, so the card can grow with large font scales.
 *
 * @param amount formatted amount. While [isAmountVisible] is false the digits are replaced by one
 * mask character per digit (no separators), spread over the width of the visible number. The
 * currency symbol stays, and the row keeps its width, so the visibility icon never moves.
 */
@Composable
fun MonthlyExpensesCard(
    amount: String,
    isAmountVisible: Boolean,
    onToggleAmountVisibility: () -> Unit,
    onViewAnalytics: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.appColors
    val typography = MaterialTheme.appTypography

    Box(
        modifier = modifier
            .fillMaxWidth()
            .softShadow(AppShapes.Card, colors.contentPrimary)
            .clip(AppShapes.Card)
            .background(colors.backgroundPrimary)
            .border(AppDimensions.ChipBorderWidth, colors.border, AppShapes.Card),
    ) {
        Image(
            painter = painterResource(R.drawable.img_home_expenses),
            contentDescription = null,
            // Follows the card size without influencing it.
            modifier = Modifier.matchParentSize(),
            alignment = Alignment.CenterEnd,
            contentScale = ContentScale.FillHeight,
        )
        Column(
            modifier = Modifier
                .heightIn(min = AppDimensions.ExpensesCardHeight)
                .padding(
                    start = AppSpacing.Sm,
                    end = AppSpacing.Sm,
                    top = AppSpacing.Md,
                    bottom = AppSpacing.Sm,
                ),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.Xs)) {
                Text(
                    text = stringResource(R.string.home_monthly_expenses_title),
                    style = typography.setCardSubtitle,
                    color = colors.contentPrimary,
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(AppSpacing.Sm),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    MaskableAmount(
                        amount = amount,
                        isVisible = isAmountVisible,
                        style = typography.screenTitle,
                        color = colors.contentPrimary,
                    )
                    // Compose extends the touch area of a small clickable to the minimum target.
                    // No indication: the icon shows no ripple or hover/press feedback.
                    Icon(
                        painter = painterResource(
                            if (isAmountVisible) R.drawable.ic_eye_off else R.drawable.ic_eye,
                        ),
                        contentDescription = stringResource(
                            if (isAmountVisible) {
                                R.string.home_hide_amount
                            } else {
                                R.string.home_show_amount
                            },
                        ),
                        tint = colors.contentPrimary,
                        modifier = Modifier
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                                role = Role.Button,
                                onClick = onToggleAmountVisibility,
                            )
                            .size(AppDimensions.ExpensesVisibilityIconSize),
                    )
                }
            }
            AppActionChip(
                text = stringResource(R.string.chip_view_analytics),
                onClick = onViewAnalytics,
                // Translucent: the card illustration shows through the chip.
                fill = AppActionChipFill.Translucent,
                textStyle = typography.setItemSubtitle,
                leadingIcon = R.drawable.ic_analytics_bars,
                trailingIcon = R.drawable.ic_chevron_right,
            )
        }
    }
}

/**
 * Amount text that can be masked without changing its size. The currency prefix (everything
 * before the first digit) is always drawn. The number is always laid out, so it decides the
 * width; while hidden it is transparent and one mask character per digit is spread evenly over
 * that width.
 */
@Composable
private fun MaskableAmount(
    amount: String,
    isVisible: Boolean,
    style: TextStyle,
    color: Color,
    modifier: Modifier = Modifier,
) {
    val prefix = amount.takeWhile { !it.isDigit() }
    val number = amount.substring(prefix.length)

    Row(modifier = modifier, verticalAlignment = Alignment.CenterVertically) {
        Text(text = prefix, style = style, color = color)
        Box {
            Text(
                text = number,
                style = style,
                color = if (isVisible) color else Color.Transparent,
                // The visibility icon already describes the hidden state to screen readers.
                modifier = if (isVisible) Modifier else Modifier.clearAndSetSemantics {},
            )
            if (!isVisible) {
                Row(
                    modifier = Modifier
                        .matchParentSize()
                        .clearAndSetSemantics {},
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    repeat(number.count { it.isDigit() }) {
                        Text(text = AmountMaskChar, style = style, color = color)
                    }
                }
            }
        }
    }
}

/**
 * Mask character of a hidden amount: the asterisk operator (U+2217), which sits on the vertical
 * center of the line, unlike the regular asterisk that is drawn near the top.
 */
private const val AmountMaskChar = "\u2217"
