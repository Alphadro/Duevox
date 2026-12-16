package com.appeks.duevox.core.design.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppOpacity
import com.appeks.duevox.core.design.theme.AppShapes
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography

/**
 * One row of a single-choice list: an image, a [title], a [subtitle] and, when [selected], a
 * tinted background with an [AppCheckCircle] at the end. Used for languages and currencies.
 *
 * The selection is owned by the caller. Put the rows in a container with
 * `Modifier.selectableGroup()`.
 *
 * @param image drawable shown as-is (not tinted), for example a flag.
 */
@Composable
fun AppSelectableListItem(
    @DrawableRes image: Int,
    title: String,
    subtitle: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.appColors
    val containerColor = if (selected) {
        colors.brandPrimary.copy(alpha = AppOpacity.ListItemSelectedFill)
    } else {
        Color.Transparent
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(AppShapes.ListItem)
            .background(containerColor)
            .selectable(selected = selected, role = Role.RadioButton, onClick = onClick)
            // A minimum, so the row can grow with a large font scale.
            .heightIn(min = AppDimensions.ListItemHeight)
            .padding(horizontal = AppSpacing.Md),
        horizontalArrangement = Arrangement.spacedBy(AppSpacing.Md),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Image(
            painter = painterResource(image),
            // Decorative: the texts already name the option.
            contentDescription = null,
            modifier = Modifier.size(AppDimensions.ListItemImageSize),
        )
        Text(
            text = title,
            style = MaterialTheme.appTypography.spendingItemTitle,
            color = colors.contentPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        // The weight keeps the check circle at the end of the row.
        Text(
            text = subtitle,
            style = MaterialTheme.appTypography.buttonLabel,
            color = colors.contentPrimary.copy(alpha = AppOpacity.ListItemSecondaryContent),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f),
        )
        if (selected) {
            AppCheckCircle()
        }
    }
}
