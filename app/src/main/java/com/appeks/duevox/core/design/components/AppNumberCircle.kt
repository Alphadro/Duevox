package com.appeks.duevox.core.design.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppShapes
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography

/**
 * Number circle: a display-only round badge with one centered [number]. It has no click action.
 *
 * Fill is `brandPrimary`, the number is `cardTitle` in `onBrand`. The size is fixed at
 * [AppDimensions.NumberCircleSize]; it is meant for short numbers (one or two digits).
 *
 * The number itself is the content read by screen readers; the caller decides what it counts
 * and can add semantics around it if the number needs more context.
 */
@Composable
fun AppNumberCircle(
    number: Int,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .size(AppDimensions.NumberCircleSize)
            .background(MaterialTheme.appColors.brandPrimary, AppShapes.NumberCircle),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = number.toString(),
            style = MaterialTheme.appTypography.cardTitle,
            color = MaterialTheme.appColors.onBrand,
            maxLines = 1,
            softWrap = false,
        )
    }
}
