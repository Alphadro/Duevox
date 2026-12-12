package com.appeks.duevox.core.design.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.sp
import com.appeks.duevox.R

/**
 * Inter, the approved DueVox typeface (static TTFs, SIL OFL 1.1 – see app/third_party/inter).
 *
 * Weights available: Normal (400), Medium (500), SemiBold (600), Bold (700), Black (900),
 * matching the weights used by the approved typography references.
 */
val InterFontFamily = FontFamily(
    Font(R.font.inter_regular, FontWeight.Normal),
    Font(R.font.inter_medium, FontWeight.Medium),
    Font(R.font.inter_semibold, FontWeight.SemiBold),
    Font(R.font.inter_bold, FontWeight.Bold),
    Font(R.font.inter_black, FontWeight.Black),
)

/**
 * DueVox semantic text styles. Names describe the usage, not the visual values, so a design
 * change only touches this file. Colors are not part of a style; take them from `appColors`.
 *
 * Read through `MaterialTheme.appTypography`.
 */
@Immutable
class AppTypography(
    /** Intro screen title. */
    val introTitle: TextStyle,
    /** Huge number; title of a bottom sheet that has an image. */
    val sheetTitleImage: TextStyle,
    /** Screen or category title; title of a bottom sheet without an image. */
    val screenTitle: TextStyle,
    /** General card title. */
    val cardTitle: TextStyle,
    /** Spending ("Sp") item title. */
    val spendingItemTitle: TextStyle,
    /** Set card title. */
    val setCardTitle: TextStyle,
    /** General button label. */
    val buttonLabel: TextStyle,
    /** Set card subtitle. */
    val setCardSubtitle: TextStyle,
    /** Set item title (source styles 9, 10 and 11 merged). */
    val setItemTitle: TextStyle,
    /** Set item subtitle. */
    val setItemSubtitle: TextStyle,
    /** Text-button label. */
    val textButton: TextStyle,
    /** Item subtitle. */
    val itemSubtitle: TextStyle,
    /** Set category title. */
    val setCategoryTitle: TextStyle,
    /** Intro screen subtitle. */
    val introSubtitle: TextStyle,
)

val DueVoxTypography = AppTypography(
    introTitle = interStyle(FontWeight.Bold, size = 30, lineHeight = 32),
    sheetTitleImage = interStyle(FontWeight.Black, size = 24, lineHeight = 29),
    screenTitle = interStyle(FontWeight.Bold, size = 20, lineHeight = 22),
    cardTitle = interStyle(FontWeight.Bold, size = 16, lineHeight = 20),
    spendingItemTitle = interStyle(FontWeight.Bold, size = 14, lineHeight = 16),
    setCardTitle = interStyle(FontWeight.SemiBold, size = 14, lineHeight = 17),
    buttonLabel = interStyle(FontWeight.Medium, size = 14, lineHeight = 16),
    setCardSubtitle = interStyle(FontWeight.Normal, size = 14, lineHeight = 16),
    setItemTitle = interStyle(FontWeight.Bold, size = 12, lineHeight = 16),
    setItemSubtitle = interStyle(FontWeight.Medium, size = 12, lineHeight = 16),
    textButton = interStyle(FontWeight.Medium, size = 10, lineHeight = 12),
    itemSubtitle = interStyle(FontWeight.Bold, size = 12, lineHeight = 17),
    setCategoryTitle = interStyle(FontWeight.Medium, size = 14, lineHeight = 16),
    introSubtitle = interStyle(FontWeight.Normal, size = 18, lineHeight = 19),
)

val LocalAppTypography = staticCompositionLocalOf { DueVoxTypography }

private fun interStyle(weight: FontWeight, size: Int, lineHeight: Int) = TextStyle(
    fontFamily = InterFontFamily,
    fontWeight = weight,
    fontSize = size.sp,
    lineHeight = lineHeight.sp,
    letterSpacing = 0.sp,
    // Without Trim.None, Compose drops the extra line height on the first and last lines.
    lineHeightStyle = LineHeightStyle(
        alignment = LineHeightStyle.Alignment.Center,
        trim = LineHeightStyle.Trim.None,
    ),
)
