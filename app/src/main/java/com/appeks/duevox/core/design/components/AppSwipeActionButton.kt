package com.appeks.duevox.core.design.components

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import com.appeks.duevox.R
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppShapes
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography
import com.appeks.duevox.core.design.theme.primaryButtonGradient
import com.appeks.duevox.core.design.theme.warningErrorGradient

/** The actions a card can reveal when it is dragged, with the label and icon of each. */
enum class AppSwipeActionType(
    @StringRes val label: Int,
    @DrawableRes val icon: Int,
) {
    /** Violet gradient (`primaryButtonGradient`), check icon. */
    Pay(R.string.swipe_action_pay, R.drawable.ic_swipe_action_pay),

    /** Orange to red gradient (`warningErrorGradient`), cross icon. */
    Cancel(R.string.swipe_action_cancel, R.drawable.ic_swipe_action_cancel),
}

/**
 * A button revealed behind a card that is dragged to the side (see [AppSwipeableCard]): an icon
 * with its label below, white on a gradient fill.
 *
 * - **Size:** [AppDimensions.SwipeActionWidth] wide with [AppShapes.SwipeAction] corners. The
 *   height is not fixed: the parent passes `fillMaxHeight()` so the button is as tall as the card.
 * - **Content:** the icon in `onBrand` and the label in `setItemTitle` in `onBrand`, placed
 *   [AppDimensions.SwipeActionContentSpacing] apart.
 *
 * The icon is decorative; the visible label names the action. By default it is the icon of
 * [type]; pass [icon] to draw another one with the same fill and label (the provider card uses
 * a trash can for Cancel).
 */
@Composable
fun AppSwipeActionButton(
    type: AppSwipeActionType,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    @DrawableRes icon: Int = type.icon,
) {
    val colors = MaterialTheme.appColors
    val fill = when (type) {
        AppSwipeActionType.Pay -> colors.primaryButtonGradient
        AppSwipeActionType.Cancel -> colors.warningErrorGradient
    }
    Column(
        modifier = modifier
            .width(AppDimensions.SwipeActionWidth)
            .clip(AppShapes.SwipeAction)
            .background(fill)
            .clickable(role = Role.Button, onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(
            AppDimensions.SwipeActionContentSpacing,
            Alignment.CenterVertically,
        ),
    ) {
        Icon(
            painter = painterResource(icon),
            contentDescription = null,
            tint = colors.onBrand,
            modifier = Modifier.size(AppDimensions.SwipeActionIconSize),
        )
        Text(
            text = stringResource(type.label),
            style = MaterialTheme.appTypography.setItemTitle,
            color = colors.onBrand,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}
