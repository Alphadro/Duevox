package com.appeks.duevox.core.design.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.appeks.duevox.R
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppOpacity
import com.appeks.duevox.core.design.theme.AppShapes
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography

/**
 * Warning banner: a display-only pill that states a warning in one line, for example
 * "Battery Optimization: Restricted". A warning icon sits at the start, followed by the [text].
 *
 * - **Card:** [AppDimensions.WarningBannerHeight] tall (a minimum, so it can grow with large
 *   font scales), [AppShapes.WarningBanner] corners, `warning` fill at
 *   [AppOpacity.TonalFill] and a `contentPrimary` stroke at [AppOpacity.WarningBannerBorder].
 * - **Icon:** `ic_alert_triangle`, drawn with its own colors.
 * - **Text:** `textButton` in `warning`. It wraps on large font scales and is never cut off.
 *
 * Give it a width through [modifier] (usually `fillMaxWidth()`); without one it follows the
 * content. It has no click action. The icon is decorative: the text carries the meaning.
 */
@Composable
fun AppWarningBanner(
    text: String,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.appColors

    Row(
        modifier = modifier
            .heightIn(min = AppDimensions.WarningBannerHeight)
            .background(colors.warning.copy(alpha = AppOpacity.TonalFill), AppShapes.WarningBanner)
            // Modifier.border draws inside the shape bounds, above the content.
            .border(
                AppDimensions.ChipBorderWidth,
                colors.contentPrimary.copy(alpha = AppOpacity.WarningBannerBorder),
                AppShapes.WarningBanner,
            )
            // TODO(designer): the margins are not specified; measured from the reference.
            .padding(horizontal = AppSpacing.Sm, vertical = AppSpacing.Xxs),
        horizontalArrangement = Arrangement.spacedBy(AppSpacing.Xs),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Image(
            painter = painterResource(R.drawable.ic_alert_triangle),
            contentDescription = null,
            modifier = Modifier.size(AppDimensions.WarningBannerIconSize),
        )
        Text(
            text = text,
            style = MaterialTheme.appTypography.textButton,
            color = colors.warning,
        )
    }
}
