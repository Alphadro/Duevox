package com.appeks.duevox.core.design.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppOpacity
import com.appeks.duevox.core.design.theme.AppShapes
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography

/** Color role of an [AppTag]. */
enum class AppTagTone {
    /** `successLight` at low opacity, `success` content. */
    Success,

    /** `error` at low opacity, `error` content. */
    Error,

    /** `brandPrimary` at low opacity, `brandPrimary` content. */
    Brand,

    /** `warning` at low opacity, `warning` content. */
    Warning,
}

/** Minimum height of an [AppTag]. */
enum class AppTagSize(val height: Dp) {
    Small(AppDimensions.TagHeightSmall),
    Medium(AppDimensions.TagHeightMedium),
    Large(AppDimensions.TagHeightLarge),
}

/** Space between the start / end edge of an [AppTag] and its content. */
enum class AppTagPadding(val horizontal: Dp) {
    Default(AppDimensions.TagHorizontalPadding),
    Wide(AppDimensions.TagHorizontalPaddingWide),
}

/**
 * Display-only tag: text, or a leading [icon] and text. It has no click action.
 *
 * The height grows with the system font scale, so the text is never cut off.
 *
 * @param icon decorative, tinted with the content color; the text must carry the meaning.
 */
@Composable
fun AppTag(
    text: String,
    modifier: Modifier = Modifier,
    tone: AppTagTone = AppTagTone.Success,
    size: AppTagSize = AppTagSize.Small,
    padding: AppTagPadding = AppTagPadding.Default,
    @DrawableRes icon: Int? = null,
) {
    val colors = MaterialTheme.appColors
    val containerColor = when (tone) {
        AppTagTone.Success -> colors.successLight.copy(alpha = AppOpacity.TonalFill)
        AppTagTone.Error -> colors.error.copy(alpha = AppOpacity.TonalFill)
        AppTagTone.Brand -> colors.brandPrimary.copy(alpha = AppOpacity.TonalFill)
        AppTagTone.Warning -> colors.warning.copy(alpha = AppOpacity.TonalFill)
    }
    val contentColor = when (tone) {
        AppTagTone.Success -> colors.success
        AppTagTone.Error -> colors.error
        AppTagTone.Brand -> colors.brandPrimary
        AppTagTone.Warning -> colors.warning
    }


    Row(
        modifier = modifier
            .heightIn(min = size.height)
            .background(containerColor, AppShapes.Tag)
            .padding(horizontal = padding.horizontal),
        horizontalArrangement = Arrangement.spacedBy(AppDimensions.TagContentSpacing),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        icon?.let {
            Icon(
                painter = painterResource(it),
                contentDescription = null,
                tint = contentColor,
                modifier = Modifier.size(AppDimensions.TagIconSize),
            )
        }
        Text(
            text = text,
            style = MaterialTheme.appTypography.textButton,
            color = contentColor,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f, fill = false),
        )
    }
}