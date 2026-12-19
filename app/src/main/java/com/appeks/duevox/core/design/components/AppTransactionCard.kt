package com.appeks.duevox.core.design.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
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
import java.time.LocalDate

/** What the 45dp leading frame of an [AppTransactionCard] shows. */
sealed interface AppTransactionLeading {

    /** An [AppIconBadge] ([AppIconBadgeSize.Large], rounded square) in the given [tone]. */
    data class Icon(
        @DrawableRes val icon: Int,
        val tone: AppIconBadgeTone = AppIconBadgeTone.Background,
    ) : AppTransactionLeading

    /**
     * A bundled image (the logo of a service the app already ships), cropped to the frame and
     * clipped with [AppShapes.ItemImage].
     */
    data class Image(@DrawableRes val image: Int) : AppTransactionLeading
}

/** Color of the subtitle of an [AppTransactionCard]. */
enum class AppTransactionSubtitleTone {
    /** `contentPrimary` at [AppOpacity.TransactionCardSecondaryContent]. */
    Default,

    /** `accentLight`. */
    Accent,
}

/** Paid and total installments of an installment transaction ("4/12"). */
data class AppTransactionProgress(val current: Int, val total: Int) {

    /** Share of paid installments from 0 to 1; 0 when [total] is not positive. */
    val fraction: Float
        get() = if (total <= 0) 0f else (current.toFloat() / total).coerceIn(0f, 1f)
}

/**
 * Transaction card: a tappable white card with a leading 45dp frame, the transaction [title]
 * and a secondary line, an [amount] at the end and a chevron.
 *
 * - **Leading:** an icon badge or a bundled image, see [AppTransactionLeading].
 * - **Title:** `setItemTitle` in `contentPrimary`. Below it the secondary line: the [date] as
 *   an [AppDateLabel] when given, otherwise the [subtitle] in `textButton` (see [subtitleTone]).
 * - **Tag:** an optional slot (usually an [AppTag]) placed right after the text.
 * - **Amount:** `spendingItemTitle` in `contentPrimary`, aligned to the end.
 * - **Progress:** for installments only. A thin bar under the text and the "4/12" count under
 *   the amount. The bar fill is `brandPrimary`, the empty part is `contentPrimary` at
 *   [AppOpacity.TransactionProgressTrack].
 * - **Card:** [AppDimensions.TransactionCardHeight] minimum height, the leading frame at
 *   [AppDimensions.TransactionCardLeadingInset] from the start edge, [AppShapes.Card] corners,
 *   `surface` fill and the shared soft shadow. The height can grow with large font scales.
 *
 * @param amount the already formatted price, for example "$15.99".
 */
@Composable
fun AppTransactionCard(
    title: String,
    amount: String,
    leading: AppTransactionLeading,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    subtitleTone: AppTransactionSubtitleTone = AppTransactionSubtitleTone.Default,
    date: LocalDate? = null,
    progress: AppTransactionProgress? = null,
    tag: (@Composable () -> Unit)? = null,
) {
    val colors = MaterialTheme.appColors
    val typography = MaterialTheme.appTypography
    val secondaryColor =
        colors.contentPrimary.copy(alpha = AppOpacity.TransactionCardSecondaryContent)

    Row(
        modifier = modifier
            .heightIn(min = AppDimensions.TransactionCardHeight)
            .softShadow(AppShapes.Card, colors.contentPrimary)
            .clip(AppShapes.Card)
            .background(colors.surface)
            .clickable(role = Role.Button, onClick = onClick)
            // Small vertical padding: keeps the text off the edges at large font scales while
            // the 45dp frame still fits the 60dp height. The start padding equals the space
            // above and below the frame, so the frame has the same margin on three sides.
            .padding(
                start = AppDimensions.TransactionCardLeadingInset,
                end = AppSpacing.Sm,
                top = AppSpacing.Xxs,
                bottom = AppSpacing.Xxs,
            ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        TransactionLeadingFrame(leading)
        Spacer(Modifier.width(AppDimensions.TransactionCardContentSpacing))
        Column(modifier = Modifier.weight(1f)) {
            Row(
                // With a progress row the amount lines up with the title; otherwise it is
                // centered against the title and the secondary line.
                verticalAlignment = if (progress == null) {
                    Alignment.CenterVertically
                } else {
                    Alignment.Top
                },
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(AppSpacing.Xs),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(
                        modifier = Modifier.weight(1f, fill = false),
                        verticalArrangement = Arrangement.spacedBy(AppSpacing.Xxs),
                    ) {
                        Text(
                            text = title,
                            style = typography.setItemTitle,
                            color = colors.contentPrimary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        when {
                            date != null -> AppDateLabel(date = date)
                            subtitle != null -> Text(
                                text = subtitle,
                                style = typography.textButton,
                                color = when (subtitleTone) {
                                    AppTransactionSubtitleTone.Default -> secondaryColor
                                    AppTransactionSubtitleTone.Accent -> colors.accentLight
                                },
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }
                    tag?.invoke()
                }
                Text(
                    text = amount,
                    style = typography.spendingItemTitle,
                    color = colors.contentPrimary,
                    maxLines = 1,
                    modifier = Modifier.padding(start = AppSpacing.Xs),
                )
            }
            if (progress != null) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = AppSpacing.Xxs),
                    horizontalArrangement = Arrangement.spacedBy(AppSpacing.Lg),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    TransactionProgressBar(
                        fraction = progress.fraction,
                        modifier = Modifier.weight(1f),
                    )
                    Text(
                        text = stringResource(
                            R.string.transaction_installment_progress,
                            progress.current,
                            progress.total,
                        ),
                        style = typography.setItemSubtitle,
                        color = colors.contentPrimary,
                        maxLines = 1,
                    )
                }
            }
        }
        Spacer(Modifier.width(AppSpacing.Xl))
        Icon(
            painter = painterResource(R.drawable.ic_chevron_right),
            contentDescription = null,
            tint = secondaryColor,
            modifier = Modifier.size(AppDimensions.TransactionCardChevronSize),
        )
    }
}

/** The 45dp leading frame (icon badge or logo image); also used by [AppProviderCard]. */
@Composable
internal fun TransactionLeadingFrame(leading: AppTransactionLeading) {
    when (leading) {
        is AppTransactionLeading.Icon -> AppIconBadge(
            icon = leading.icon,
            tone = leading.tone,
            size = AppIconBadgeSize.Large,
        )

        // Decorative: the title next to it names the transaction.
        is AppTransactionLeading.Image -> Image(
            painter = painterResource(leading.image),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(AppIconBadgeSize.Large.dimension)
                .clip(AppShapes.ItemImage),
        )
    }
}

@Composable
private fun TransactionProgressBar(fraction: Float, modifier: Modifier = Modifier) {
    val colors = MaterialTheme.appColors
    Box(
        modifier = modifier
            .height(AppDimensions.TransactionCardProgressHeight)
            .clip(AppShapes.ProgressBar)
            .background(colors.contentPrimary.copy(alpha = AppOpacity.TransactionProgressTrack)),
    ) {
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .fillMaxWidth(fraction)
                .clip(AppShapes.ProgressBar)
                .background(colors.brandPrimary),
        )
    }
}
