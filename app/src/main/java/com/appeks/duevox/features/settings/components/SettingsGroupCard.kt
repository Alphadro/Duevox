package com.appeks.duevox.features.settings.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import com.appeks.duevox.core.design.components.AppSettingCard
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppShapes
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography
import com.appeks.duevox.core.design.theme.softShadow

/**
 * Settings group card: a large card made of a header and one [AppSettingCard] per item in
 * [items]. It is used for each group of settings, for example "Language & Voice".
 *
 * - **Card:** `backgroundPrimary` fill with the `border` outline, [AppShapes.Card] corners and
 *   the shared soft shadow, like the Home expenses card. With two items it is 262dp
 *   tall; every extra item makes it taller.
 * - **Header:** at least [AppDimensions.SettingsGroupCardHeaderHeight] tall. The [title] sits
 *   at the start and the illustration at the top end, behind the title. The illustration is
 *   clipped to the header, so it never goes under the setting cards.
 * - **Title:** `screenTitle` in `contentPrimary`. Put a line break in the string to get two lines.
 * - **Items:** [AppDimensions.SettingsGroupCardContentInset] from the start and end edges,
 *   [AppDimensions.SettingsGroupCardItemSpacing] between children and
 *   [AppDimensions.SettingsGroupCardBottomInset] from the bottom edge.
 *
 * @param title name of the group; it is a string resource value passed by the caller.
 * @param illustration decorative image at the top end of the header, scaled to the header height.
 * @param items the rows, from top to bottom.
 */
@Composable
fun SettingsGroupCard(
    title: String,
    @DrawableRes illustration: Int,
    items: List<SettingsGroupItem>,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.appColors

    Column(
        modifier = modifier
            .fillMaxWidth()
            .softShadow(AppShapes.Card, colors.contentPrimary)
            .clip(AppShapes.Card)
            .background(colors.backgroundPrimary)
            .border(AppDimensions.ChipBorderWidth, colors.border, AppShapes.Card),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = AppDimensions.SettingsGroupCardHeaderHeight)
                // Safety net: nothing of the header is drawn over the setting cards.
                .clipToBounds(),
        ) {
            Image(
                painter = painterResource(illustration),
                // Decorative: the title already names the group.
                contentDescription = null,
                // Fills the header without influencing its height; the image is scaled to the
                // header height and kept at the end.
                modifier = Modifier.matchParentSize(),
                alignment = Alignment.TopEnd,
                contentScale = ContentScale.FillHeight,
            )
            Text(
                text = title,
                style = MaterialTheme.appTypography.screenTitle,
                color = colors.contentPrimary,
                modifier = Modifier
                    .semantics { heading() }
                    // TODO(designer): the title margins are not specified; measured from the reference.
                    .padding(start = AppSpacing.Xl, top = AppSpacing.Xxl),
            )
        }
        Column(
            modifier = Modifier.padding(
                start = AppDimensions.SettingsGroupCardContentInset,
                end = AppDimensions.SettingsGroupCardContentInset,
                bottom = AppDimensions.SettingsGroupCardBottomInset,
            ),
            verticalArrangement = Arrangement.spacedBy(AppDimensions.SettingsGroupCardItemSpacing),
        ) {
            items.forEach { item ->
                AppSettingCard(
                    title = item.title,
                    subtitle = item.subtitle,
                    icon = item.icon,
                    onClick = item.onClick,
                    tagText = item.tagText,
                    tagTone = item.tagTone,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }
    }
}