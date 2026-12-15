package com.appeks.duevox.core.design.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppOpacity
import com.appeks.duevox.core.design.theme.AppShapes
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.radioButtonGradient

/**
 * Radio button: a round selector of 25dp with two states. It is stateless: the caller owns
 * [selected] and decides what [onClick] changes (for a group, selecting this option and
 * unselecting the others).
 *
 * - Unselected: an empty ring in `contentPrimary` at [AppOpacity.RadioButtonInactiveBorder].
 * - Selected: a `brandPrimary` ring with a dot inside, filled with a vertical gradient from
 *   `brandAccent` (top) to `brandPrimary` (bottom). A gap of the container's own background
 *   separates the ring and the dot.
 *
 * The ring color fades and the dot scales in and out when [selected] changes.
 *
 * It is exposed to screen readers as a radio button with its selected state. It carries no
 * label: put it in a row with the text it selects and merge the semantics of the row, or
 * give the row the `selectable` behavior yourself. The touch target is at least 48dp.
 */
@Composable
fun AppRadioButton(
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.appColors
    val borderColor by animateColorAsState(
        targetValue = if (selected) {
            colors.brandPrimary
        } else {
            colors.contentPrimary.copy(alpha = AppOpacity.RadioButtonInactiveBorder)
        },
        label = "radioButtonBorderColor",
    )

    Box(
        modifier = modifier
            .minimumInteractiveComponentSize()
            .size(AppDimensions.RadioButtonSize)
            .clip(AppShapes.RadioButton)
            .selectable(
                selected = selected,
                onClick = onClick,
                role = Role.RadioButton,
            )
            .border(AppDimensions.RadioButtonBorderWidth, borderColor, AppShapes.RadioButton),
        contentAlignment = Alignment.Center,
    ) {
        AnimatedVisibility(
            visible = selected,
            enter = fadeIn() + scaleIn(),
            exit = fadeOut() + scaleOut(),
        ) {
            Box(
                modifier = Modifier
                    .size(AppDimensions.RadioButtonInnerSize)
                    .background(colors.radioButtonGradient, AppShapes.RadioButton),
            )
        }
    }
}
