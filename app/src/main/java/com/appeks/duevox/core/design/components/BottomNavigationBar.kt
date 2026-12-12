package com.appeks.duevox.core.design.components

import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.union
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.appeks.duevox.core.design.theme.InterFontFamily
import com.appeks.duevox.core.design.theme.appColors

// ---- Approved specification ----
private val BarHeight = 84.dp
private val BarTopCornerRadius = 20.dp
private val IconSize = 20.dp
private val IndicatorWidth = 50.dp
private val IndicatorHeight = 2.dp
private const val UnselectedContentAlpha = 0.5f

/** Gap between the label and the selected indicator line. */
private val LabelIndicatorSpacing = 6.dp

/** Label style: Inter Medium 12sp / line height 16sp / letter spacing 0 (reference T01). */
private val LabelTextStyle = TextStyle(
    fontFamily = InterFontFamily,
    fontWeight = FontWeight.Medium,
    fontSize = 12.sp,
    lineHeight = 16.sp,
    letterSpacing = 0.sp,
)

// ---- Provisional values: NOT specified by the design documents ----
// TODO(designer): confirm or replace each of these.
/** Spec says only "subtle soft shadow"; no elevation value was provided. */
private val BarShadowElevation = 8.dp

/** Gap between icon and label; no spacing tokens exist yet. */
private val IconLabelSpacing = 4.dp

/** Spec: "very subtle white line" on the top edge. Thickness not specified. */
private val TopEdgeLineWidth = 1.dp

/**
 * Spec asks for a white top-edge line but the Color System has no white token.
 * TODO(designer): add a theme token (with a Dark value) and read it from AppColors.
 */
private val TopEdgeLineColor = Color.White

/**
 * Full-width bottom navigation bar with rounded top corners.
 *
 * - Height is [BarHeight]. System bars are hidden by the app; if the system still shows the
 *   navigation bar (e.g. split screen), or there is a cutout, its inset is added and filled
 *   with the bar background.
 * - All colors come from the active theme (`MaterialTheme.appColors`).
 * - Item order follows the layout direction (LTR: first item at the left, RTL: mirrored).
 *
 * @param selectedRoute route of the selected item, or null when none is selected.
 */
@Composable
fun BottomNavigationBar(
    items: List<BottomNavigationItem>,
    selectedRoute: String?,
    onItemClick: (BottomNavigationItem) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.appColors
    val shape = RoundedCornerShape(topStart = BarTopCornerRadius, topEnd = BarTopCornerRadius)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .shadow(elevation = BarShadowElevation, shape = shape, clip = false)
            .background(color = colors.background, shape = shape)
            .topEdgeLine(
                color = TopEdgeLineColor,
                cornerRadius = BarTopCornerRadius,
                strokeWidth = TopEdgeLineWidth,
            )
            .windowInsetsPadding(
                WindowInsets.navigationBars
                    .union(WindowInsets.displayCutout)
                    .only(WindowInsetsSides.Horizontal + WindowInsetsSides.Bottom),
            ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(BarHeight)
                .selectableGroup(),
        ) {
            items.forEach { item ->
                BottomNavigationBarItem(
                    item = item,
                    selected = item.route == selectedRoute,
                    onClick = { onItemClick(item) },
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
}

@Composable
private fun BottomNavigationBarItem(
    item: BottomNavigationItem,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.appColors
    // Icon and label. Selected: opaque brandPrimary. Unselected: textPrimary at 50% alpha.
    val contentColor = if (selected) {
        colors.brandPrimary
    } else {
        colors.textPrimary.copy(alpha = UnselectedContentAlpha)
    }

    Box(
        modifier = modifier
            .fillMaxHeight()
            .selectable(
                selected = selected,
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                role = Role.Tab,
                onClick = onClick,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                painter = painterResource(
                    if (selected) item.selectedIconRes else item.iconRes,
                ),
                contentDescription = null, // the visible label already describes the tab
                modifier = Modifier.size(IconSize),
                tint = contentColor,
            )
            Spacer(modifier = Modifier.height(IconLabelSpacing))
            Text(
                text = stringResource(item.labelRes),
                style = LabelTextStyle.copy(color = contentColor),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Spacer(modifier = Modifier.height(LabelIndicatorSpacing))
            // Space is always reserved so icon/label never shift when selection changes;
            // the line itself is drawn only for the selected item.
            Box(
                modifier = Modifier
                    .width(IndicatorWidth)
                    .height(IndicatorHeight)
                    .then(
                        if (selected) {
                            Modifier.background(
                                brush = Brush.horizontalGradient(
                                    colors = listOf(
                                        colors.brandPrimary.copy(alpha = 0f),
                                        colors.brandPrimary,
                                        colors.brandPrimary.copy(alpha = 0f),
                                    ),
                                ),
                            )
                        } else {
                            Modifier
                        },
                    ),
            )
        }
    }
}

/** Draws a thin line along the top edge only, following the rounded top corners. */
private fun Modifier.topEdgeLine(
    color: Color,
    cornerRadius: Dp,
    strokeWidth: Dp,
): Modifier = drawBehind {
    val radius = cornerRadius.toPx()
    val stroke = strokeWidth.toPx()
    val half = stroke / 2f
    val path = Path().apply {
        arcTo(
            rect = Rect(half, half, half + 2 * radius, half + 2 * radius),
            startAngleDegrees = 180f,
            sweepAngleDegrees = 90f,
            forceMoveTo = true,
        )
        lineTo(size.width - half - radius, half)
        arcTo(
            rect = Rect(size.width - half - 2 * radius, half, size.width - half, half + 2 * radius),
            startAngleDegrees = 270f,
            sweepAngleDegrees = 90f,
            forceMoveTo = false,
        )
    }
    drawPath(path = path, color = color, style = Stroke(width = stroke))
}