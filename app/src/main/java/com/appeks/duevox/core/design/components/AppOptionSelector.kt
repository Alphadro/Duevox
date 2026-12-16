package com.appeks.duevox.core.design.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppOpacity
import com.appeks.duevox.core.design.theme.AppShapes
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography
import com.appeks.duevox.core.design.theme.optionSelectorGradient
import com.appeks.duevox.core.design.theme.softShadow

/**
 * A row of equal-width pills of which one is selected. It fills the available width and is
 * stateless: the caller owns [selectedIndex].
 *
 * @param options labels, in display order.
 * @param textStyle style of every label; the color is set by the selection state.
 */
@Composable
fun AppOptionSelector(
    options: List<String>,
    selectedIndex: Int,
    onSelectedIndexChange: (Int) -> Unit,
    modifier: Modifier = Modifier,
    textStyle: TextStyle = MaterialTheme.appTypography.setItemSubtitle,
) {
    val colors = MaterialTheme.appColors
    val shape = AppShapes.OptionSelectorItem

    Row(
        modifier = modifier
            .fillMaxWidth()
            .selectableGroup(),
        horizontalArrangement = Arrangement.spacedBy(AppSpacing.Xxs),
    ) {
        options.forEachIndexed { index, option ->
            val selected = index == selectedIndex
            val container = if (selected) {
                Modifier
                    .softShadow(shape, colors.brandPrimary)
                    .clip(shape)
                    .background(colors.optionSelectorGradient)
            } else {
                Modifier
                    .clip(shape)
                    .background(
                        colors.contentPrimary.copy(alpha = AppOpacity.OptionSelectorUnselectedFill),
                    )
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .then(container)
                    .selectable(
                        selected = selected,
                        role = Role.RadioButton,
                        onClick = { onSelectedIndexChange(index) },
                    )
                    // A minimum, so the pill can grow with a large font scale.
                    .heightIn(min = AppDimensions.OptionSelectorHeight)
                    .padding(horizontal = AppSpacing.Xxs),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = option,
                    style = textStyle,
                    color = if (selected) colors.onBrand else colors.contentPrimary,
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}
