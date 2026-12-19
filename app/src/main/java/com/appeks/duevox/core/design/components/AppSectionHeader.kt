package com.appeks.duevox.core.design.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import com.appeks.duevox.R
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography

/**
 * Section header: a [title] at the start and a tappable "See All" action at the end.
 *
 * - **Title:** [titleStyle] (`setCardTitle` by default) in `contentPrimary`, one line, takes the
 *   free width and is announced as a heading.
 * - **Action:** [actionText] in `setItemSubtitle` followed by a chevron, both `brandPrimary`.
 *   It shows no ripple or hover/press feedback. The layout stays as tall as the text; Compose
 *   extends the tap area of the small clickable to the minimum touch target by itself, so the
 *   header adds no transparent space around it.
 *
 * The component fills the width it is given; the screen decides the margins around it.
 *
 * @param actionText label of the action; defaults to "See All".
 * @param titleStyle text style of the title; pass another `appTypography` style when a screen
 *   needs a different weight, for example `spendingItemTitle` (Bold) on Analytics.
 * @param onActionClick called when the action is tapped.
 */
@Composable
fun AppSectionHeader(
    title: String,
    onActionClick: () -> Unit,
    modifier: Modifier = Modifier,
    actionText: String = stringResource(R.string.section_header_see_all),
    titleStyle: TextStyle = MaterialTheme.appTypography.setCardTitle,
) {
    val colors = MaterialTheme.appColors
    val typography = MaterialTheme.appTypography

    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(AppSpacing.Sm),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = title,
            style = titleStyle,
            color = colors.contentPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier
                .weight(1f)
                .semantics { heading() },
        )
        Row(
            // No indication: the action shows no ripple or hover/press feedback.
            modifier = Modifier.clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                role = Role.Button,
                onClick = onActionClick,
            ),
            horizontalArrangement = Arrangement.spacedBy(AppSpacing.Xs),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = actionText,
                style = typography.setItemSubtitle,
                color = colors.brandPrimary,
                maxLines = 1,
            )
            Icon(
                painter = painterResource(R.drawable.ic_chevron_right),
                contentDescription = null,
                tint = colors.brandPrimary,
                modifier = Modifier.size(AppDimensions.SectionHeaderChevronSize),
            )
        }
    }
}