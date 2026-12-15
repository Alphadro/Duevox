package com.appeks.duevox.core.design.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import com.appeks.duevox.R
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppOpacity
import com.appeks.duevox.core.design.theme.AppShapes
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography

/**
 * Search field: a single-line text input in a pill, with a search icon at the start.
 *
 * It is stateless: the caller owns [value] and updates it in [onValueChange]. It fills the
 * available width and is [AppDimensions.SearchFieldHeight] tall.
 *
 * Look: a `contentPrimary` fill at [AppOpacity.SearchFieldFill], a `brandPrimary` icon, and the
 * [hint] in `setItemSubtitle` and `contentPrimary` at [AppOpacity.SearchFieldHint]. The hint is
 * shown only while [value] is empty and stays on one line.
 *
 * The keyboard shows a search action, which calls [onSearch].
 *
 * TODO(designer): the design does not show the typed text or the cursor. The typed text uses
 *  `setItemSubtitle` in `contentPrimary`, and the cursor is `brandPrimary`; confirm or replace.
 *
 * @param hint placeholder text, e.g. "Search currency".
 */
@Composable
fun AppSearchField(
    value: String,
    onValueChange: (String) -> Unit,
    hint: String,
    modifier: Modifier = Modifier,
    onSearch: () -> Unit = {},
) {
    val colors = MaterialTheme.appColors
    val typography = MaterialTheme.appTypography

    BasicTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier
            .fillMaxWidth()
            .height(AppDimensions.SearchFieldHeight),
        textStyle = typography.setItemSubtitle.copy(color = colors.contentPrimary),
        singleLine = true,
        cursorBrush = SolidColor(colors.brandPrimary),
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        keyboardActions = KeyboardActions(onSearch = { onSearch() }),
        decorationBox = { innerTextField ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        colors.contentPrimary.copy(alpha = AppOpacity.SearchFieldFill),
                        AppShapes.SearchField,
                    )
                    .padding(horizontal = AppSpacing.Sm),
                horizontalArrangement = Arrangement.spacedBy(AppSpacing.Xxs),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_search),
                    // Decorative: the hint and the field already say what it is.
                    contentDescription = null,
                    tint = colors.brandPrimary,
                    modifier = Modifier.size(AppDimensions.SearchFieldIconSize),
                )
                Box(
                    modifier = Modifier.weight(1f),
                    contentAlignment = Alignment.CenterStart,
                ) {
                    if (value.isEmpty()) {
                        Text(
                            text = hint,
                            style = typography.setItemSubtitle,
                            color = colors.contentPrimary.copy(alpha = AppOpacity.SearchFieldHint),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                    innerTextField()
                }
            }
        },
    )
}
