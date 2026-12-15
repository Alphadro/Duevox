package com.appeks.duevox.core.design.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import com.appeks.duevox.R
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppOpacity
import com.appeks.duevox.core.design.theme.AppShapes
import com.appeks.duevox.core.design.theme.appColors

/**
 * Page indicator: one dot per page of a pager or carousel. It is display-only and has no
 * click action.
 *
 * The dot of [currentPage] is `brandPrimary`; the others are `contentPrimary` at the shared
 * tonal opacity ([AppOpacity.TonalFill]). The color change between the two is animated.
 * Width follows the content.
 *
 * Screen readers get one description for the whole indicator ("Page 2 of 3") instead of one
 * node per dot.
 *
 * @param pageCount total number of pages.
 * @param currentPage zero-based index of the selected page.
 */
@Composable
fun AppPageIndicator(
    pageCount: Int,
    currentPage: Int,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.appColors
    val description = stringResource(
        R.string.page_indicator_description,
        currentPage + 1,
        pageCount,
    )

    Row(
        modifier = modifier.semantics(mergeDescendants = true) {
            contentDescription = description
        },
        horizontalArrangement = Arrangement.spacedBy(AppDimensions.PageIndicatorDotSpacing),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        repeat(pageCount) { index ->
            val dotColor by animateColorAsState(
                targetValue = if (index == currentPage) {
                    colors.brandPrimary
                } else {
                    colors.contentPrimary.copy(alpha = AppOpacity.TonalFill)
                },
                label = "pageIndicatorDotColor",
            )
            Box(
                modifier = Modifier
                    .size(AppDimensions.PageIndicatorDotSize)
                    .background(dotColor, AppShapes.PageIndicatorDot),
            )
        }
    }
}
