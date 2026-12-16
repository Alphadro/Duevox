package com.appeks.duevox.core.design.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.appeks.duevox.core.design.theme.AppSpacing

/**
 * Brand header: the [AppLogo] at the start and the [actions] side by side at the end.
 *
 * The bar adds no outer padding; the screen applies its own margin.
 *
 * @param actions elements at the end, in logical order.
 */
@Composable
fun AppBrandTopBar(
    modifier: Modifier = Modifier,
    actions: @Composable RowScope.() -> Unit = {},
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        // The weight pushes the actions to the end and lets them be measured first.
        AppLogo(modifier = Modifier.weight(1f))
        Row(
            // The chips already reserve 48dp touch targets, so a small gap is enough.
            horizontalArrangement = Arrangement.spacedBy(AppSpacing.Xxs),
            verticalAlignment = Alignment.CenterVertically,
            content = actions,
        )
    }
}