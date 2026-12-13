package com.appeks.duevox.core.design.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppShapes
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography

/** Status dot at the top end of an [AppIconChip]. */
@Composable
fun BoxScope.AppStatusDot(color: Color = MaterialTheme.appColors.success) {
    Box(
        modifier = Modifier
            .align(Alignment.TopEnd)
            .padding(
                top = AppDimensions.StatusDotTopInset,
                end = AppDimensions.StatusDotEndInset,
            )
            .size(AppDimensions.StatusDotSize)
            .background(color, AppShapes.Badge),
    )
}

/** Number badge at the top end of an [AppIconChip]; grows wider for longer numbers. */
@Composable
fun BoxScope.AppCountBadge(count: Int) {
    // Grows with the system font scale, so the number is never cut off.
    val size = AppDimensions.CountBadgeSize * LocalDensity.current.fontScale

    Box(
        modifier = Modifier
            .align(Alignment.TopEnd)
            .padding(top = AppDimensions.CountBadgeTopInset)
            .height(size)
            .widthIn(min = size)
            .background(MaterialTheme.appColors.error, AppShapes.Badge)
            .padding(horizontal = AppDimensions.CountBadgeHorizontalPadding),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = count.toString(),
            style = MaterialTheme.appTypography.textButton,
            color = MaterialTheme.appColors.onBrand,
            maxLines = 1,
            // The 12sp line is taller than the badge; let it overflow evenly.
            modifier = Modifier.wrapContentHeight(unbounded = true),
        )
    }
}
