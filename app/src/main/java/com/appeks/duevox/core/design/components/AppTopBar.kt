package com.appeks.duevox.core.design.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Constraints
import com.appeks.duevox.R
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography

/**
 * Header of an internal screen: a back button at the start, a centered [title] and an optional
 * [action] at the end.
 *
 * The title stays in the middle of the bar whatever the width of [action]: the same room is
 * kept on both sides of it. A long title is cut with an ellipsis.
 *
 * The bar adds no outer padding; the screen applies its own margin.
 *
 * @param action any single element at the end, for example an [AppIconChip].
 */
@Composable
fun AppTopBar(
    title: String,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    action: @Composable () -> Unit = {},
) {
    Layout(
        contents = listOf(
            {
                AppIconChip(
                    icon = R.drawable.ic_chip_chevron_back,
                    contentDescription = stringResource(R.string.icon_chip_back),
                    onClick = onBackClick,
                    size = AppIconChipSize.Medium,
                    iconSize = AppDimensions.IconChipCompactIconSize,
                )
            },
            {
                Text(
                    text = title,
                    style = MaterialTheme.appTypography.screenTitle,
                    color = MaterialTheme.appColors.contentPrimary,
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.semantics { heading() },
                )
            },
            // The box gives the slot one measurable, also when it is empty or has several.
            { Box { action() } },
        ),
        modifier = modifier.fillMaxWidth(),
    ) { (backMeasurables, titleMeasurables, actionMeasurables), constraints ->
        val loose = constraints.copy(minWidth = 0, minHeight = 0)
        val back = backMeasurables.first().measure(loose)
        val end = actionMeasurables.first().measure(loose)
        val side = maxOf(back.width, end.width) + AppSpacing.Xs.roundToPx()
        val width = constraints.maxWidth
        val titlePlaceable = titleMeasurables.first().measure(
            Constraints(maxWidth = (width - side * 2).coerceAtLeast(0)),
        )
        val height = maxOf(back.height, end.height, titlePlaceable.height)
            .coerceAtLeast(constraints.minHeight)

        layout(width, height) {
            // placeRelative mirrors the positions in RTL.
            back.placeRelative(0, (height - back.height) / 2)
            titlePlaceable.placeRelative(
                (width - titlePlaceable.width) / 2,
                (height - titlePlaceable.height) / 2,
            )
            end.placeRelative(width - end.width, (height - end.height) / 2)
        }
    }
}