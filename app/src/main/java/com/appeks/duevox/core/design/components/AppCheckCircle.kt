package com.appeks.duevox.core.design.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.appeks.duevox.R
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppShapes
import com.appeks.duevox.core.design.theme.appColors

/**
 * Check circle: a display-only 20dp circle with a check mark. It has no click action.
 *
 * The fill is `brandPrimary` and the check is `onBrand` (white). The check is drawn at its
 * drawable's own size, the same convention as [AppIconBadge].
 *
 * @param contentDescription leave `null` when the circle is decorative (the usual case, because
 * a label sits next to it); pass text only when the check carries meaning on its own.
 */
@Composable
fun AppCheckCircle(
    modifier: Modifier = Modifier,
    contentDescription: String? = null,
) {
    val colors = MaterialTheme.appColors

    Box(
        modifier = modifier
            .size(AppDimensions.CheckCircleSize)
            .background(colors.brandPrimary, AppShapes.CheckCircle),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_badge_check),
            contentDescription = contentDescription,
            tint = colors.onBrand,
            modifier = Modifier.size(AppDimensions.CheckCircleIconSize ),
        )
    }
}
