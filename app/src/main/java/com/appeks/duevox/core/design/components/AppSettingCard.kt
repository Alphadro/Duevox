package com.appeks.duevox.core.design.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import com.appeks.duevox.R
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppOpacity
import com.appeks.duevox.core.design.theme.AppShapes
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography
import com.appeks.duevox.core.design.theme.softShadow

/**
 * Setting card (Settings): a tappable card that shows an icon badge, a [title], the current
 * value as a subtitle and a chevron, for example "App Language / English (US)".
 *
 * - **Card:** [AppDimensions.SettingCardHeight] tall (a minimum, so it can grow with large
 *   font scales), `surface` fill, [AppShapes.Card] corners and the shared soft shadow, like
 *   [AppCountCard]. It takes its width from [modifier].
 * - **Icon badge:** the rounded square [AppIconBadge] (`Large` size, tone from [iconTone],
 *   `Background` by default), [AppDimensions.SettingCardLeadingInset] from the start edge.
 * - **Texts**, [AppDimensions.SettingCardContentSpacing] after the badge: the [title] in
 *   `setItemTitle` above the [subtitle] in `setItemSubtitle`. The title is `contentPrimary`;
 *   the subtitle is `contentPrimary` at [AppOpacity.SettingCardSubtitle].
 * - **Tag:** when [tagText] is set, an [AppTag] follows the title on the same line, with a
 *   leading icon when [tagIcon] is set.
 * - **Chevron:** at the end of the card, chosen with [chevron]: [AppSettingCardChevron.Down]
 *   is `brandPrimary`; [AppSettingCardChevron.Forward] is `contentPrimary` at
 *   [AppOpacity.SettingCardForwardChevron]. Both are [AppDimensions.SettingCardChevronSize].
 * - **Subtitle length:** the title stays on one line; the subtitle may use a second line
 *   before it is cut off, so a longer description still fits the card.
 *
 * The card only reports the click through [onClick]. Whatever it opens (a list, a sheet, a
 * screen) belongs to the caller.
 *
 * @param title name of the setting.
 * @param subtitle the current value of the setting.
 * @param icon drawable inside the badge, tinted with the content color of [iconTone] unless
 * [isIconTinted] is `false`.
 * @param iconTone color role of the icon badge.
 * @param isIconTinted `false` draws [icon] in its own colors, for a multicolor drawable.
 * @param tagText optional text of the tag after the title; `null` shows no tag.
 * @param tagTone color role of the tag.
 * @param tagIcon optional leading icon of the tag.
 * @param tagPadding horizontal padding of the tag.
 * @param chevron the chevron at the end of the card.
 */
@Composable
fun AppSettingCard(
    title: String,
    subtitle: String,
    @DrawableRes icon: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    iconTone: AppIconBadgeTone = AppIconBadgeTone.Background,
    isIconTinted: Boolean = true,
    tagText: String? = null,
    tagTone: AppTagTone = AppTagTone.Success,
    @DrawableRes tagIcon: Int? = null,
    tagPadding: AppTagPadding = AppTagPadding.Default,
    chevron: AppSettingCardChevron = AppSettingCardChevron.Down,
) {
    val colors = MaterialTheme.appColors
    val typography = MaterialTheme.appTypography

    Row(
        modifier = modifier
            .heightIn(min = AppDimensions.SettingCardHeight)
            .softShadow(AppShapes.Card, colors.contentPrimary)
            .clip(AppShapes.Card)
            .background(colors.surface)
            .clickable(role = Role.Button, onClick = onClick)
            .padding(
                start = AppDimensions.SettingCardLeadingInset,
                // TODO(designer): the end margin is not specified; measured from the reference.
                end = AppSpacing.Md,
            ),
        horizontalArrangement = Arrangement.spacedBy(AppDimensions.SettingCardContentSpacing),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        AppIconBadge(
            icon = icon,
            tone = iconTone,
            size = AppIconBadgeSize.Large,
            tintIcon = isIconTinted,
        )
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.Center,
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(AppSpacing.Lg),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = title,
                    style = typography.setItemTitle,
                    color = colors.contentPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    // Keeps the tag visible when the title is long.
                    modifier = Modifier.weight(1f, fill = false),
                )
                tagText?.let { AppTag(text = it, tone = tagTone, padding = tagPadding, icon = tagIcon) }
            }
            Text(
                text = subtitle,
                style = typography.setItemSubtitle,
                color = colors.contentPrimary.copy(alpha = AppOpacity.SettingCardSubtitle),
                maxLines = SubtitleMaxLines,
                overflow = TextOverflow.Ellipsis,
            )
        }
        when (chevron) {
            AppSettingCardChevron.Down -> Icon(
                // The shared right chevron, turned a quarter to point down. No separate asset needed.
                painter = painterResource(R.drawable.ic_chevron_right),
                contentDescription = null,
                tint = colors.brandPrimary,
                modifier = Modifier
                    .size(AppDimensions.SettingCardChevronSize)
                    .rotate(ChevronDownRotation),
            )
            AppSettingCardChevron.Forward -> Icon(
                painter = painterResource(R.drawable.ic_chevron_right),
                contentDescription = null,
                tint = colors.contentPrimary.copy(alpha = AppOpacity.SettingCardForwardChevron),
                modifier = Modifier.size(AppDimensions.SettingCardChevronSize),
            )
        }
    }
}

/** The chevron at the end of an [AppSettingCard]. */
enum class AppSettingCardChevron {
    /** Points down, in `brandPrimary`. */
    Down,

    /** Points to the end, in `contentPrimary` at 50%. */
    Forward,
}

/** Lines the subtitle may use before it is cut off with an ellipsis. */
private const val SubtitleMaxLines = 2

/** Degrees that turn the right-pointing chevron into a down-pointing one. */
private const val ChevronDownRotation = 90f