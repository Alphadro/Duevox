package com.appeks.duevox.core.design.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import com.appeks.duevox.R
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography

/**
 * The DueVox brand lockup: the app logo followed by the app name. It has no click action.
 *
 * The logo is [AppDimensions.AppLogoHeight] tall and keeps its own aspect ratio. The name is
 * `screenTitle` in `contentPrimary`. Width follows the content unless [modifier] sets it.
 *
 * The logo is decorative because the app name next to it already carries the meaning for
 * screen readers.
 */
@Composable
fun AppLogo(
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(AppSpacing.Xs),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Image(
            painter = painterResource(R.drawable.img_logo_app),
            contentDescription = null,
            modifier = Modifier.height(AppDimensions.AppLogoHeight),
        )
        Text(
            text = stringResource(R.string.app_name),
            style = MaterialTheme.appTypography.screenTitle,
            color = MaterialTheme.appColors.contentPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}
