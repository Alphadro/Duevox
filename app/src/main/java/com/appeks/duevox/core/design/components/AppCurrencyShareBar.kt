package com.appeks.duevox.core.design.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.TextOverflow
import com.appeks.duevox.R
import com.appeks.duevox.core.design.theme.AppColors
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppShapes
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography
import com.appeks.duevox.core.design.theme.softShadow
import java.text.NumberFormat

/** One currency of an [AppCurrencyShareBar]: its [code], its [percent] of the total and its [amount]. */
data class AppCurrencyShare(
    /** Currency code shown in the label, for example "EUR". */
    val code: String,
    /** Share of the total. Only the ratio to the other items sizes the segment. */
    val percent: Int,
    /** Formatted amount in that currency, for example "€345". */
    val amount: String,
)

/**
 * Currency share bar: one pill split into a segment per currency, each as wide as its share, with
 * a label such as "70% EUR (€345)" inside.
 *
 * - **Items:** at least one and at most 3, in the order given (the largest share first).
 *   Items past 3 are ignored and an empty list draws nothing.
 * - **Colors:** by position, all from the active palette: `accent`, `info` and `chartPink`.
 * - **Text:** `setItemTitle` in `onBrand`, on one line. A label is shown only when all of it
 *   fits inside its segment (with [AppSpacing.Xs] on both sides); otherwise the segment keeps its
 *   color and shows no text, so a thin segment never shows a cut label. Every label is still
 *   read by screen readers.
 * - **Shape:** height [AppDimensions.CurrencyBarHeight], corners [AppShapes.CurrencyBar], and the
 *   shared soft shadow.
 *
 * Give it a width through [modifier]; it fills the width by default.
 */
@Composable
fun AppCurrencyShareBar(
    items: List<AppCurrencyShare>,
    modifier: Modifier = Modifier,
) {
    val shown = items.take(MaxItems)
    if (shown.isEmpty()) return

    val colors = MaterialTheme.appColors
    val typography = MaterialTheme.appTypography
    val percentFormat = remember { NumberFormat.getPercentInstance() }
    val textMeasurer = rememberTextMeasurer()
    val labelPaddingPx = with(LocalDensity.current) { AppSpacing.Xs.toPx() }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(AppDimensions.CurrencyBarHeight)
            .softShadow(AppShapes.CurrencyBar, colors.contentPrimary)
            .clip(AppShapes.CurrencyBar),
    ) {
        shown.forEachIndexed { index, item ->
            val label = stringResource(
                R.string.currency_share_label,
                percentFormat.format(item.percent / PercentBase),
                item.code,
                item.amount,
            )
            // Width of the whole label on one line; it only changes with the text or the style.
            val labelWidthPx = remember(label, typography.setItemTitle) {
                textMeasurer.measure(
                    text = label,
                    style = typography.setItemTitle,
                    maxLines = 1,
                    softWrap = false,
                ).size.width
            }
            BoxWithConstraints(
                modifier = Modifier
                    // A weight must be positive, so a zero share still gets the smallest one.
                    .weight(item.percent.coerceAtLeast(1).toFloat())
                    .fillMaxHeight()
                    .background(colors.segmentColor(index))
                    // The label is read even when the segment is too thin to draw it.
                    .clearAndSetSemantics { contentDescription = label },
                contentAlignment = Alignment.Center,
            ) {
                if (labelWidthPx + 2 * labelPaddingPx <= constraints.maxWidth) {
                    Text(
                        text = label,
                        style = typography.setItemTitle,
                        color = colors.onBrand,
                        maxLines = 1,
                        softWrap = false,
                        overflow = TextOverflow.Clip,
                        modifier = Modifier.padding(horizontal = AppSpacing.Xs),
                    )
                }
            }
        }
    }
}

/** Most currencies the bar shows. Specified by the owner. */
private const val MaxItems = 3

private fun AppColors.segmentColor(index: Int): Color = when (index) {
    0 -> accent
    1 -> info
    else -> chartPink
}

/** Divisor that turns a whole percent (70) into the fraction the percent formatter expects (0.70). */
private const val PercentBase = 100.0