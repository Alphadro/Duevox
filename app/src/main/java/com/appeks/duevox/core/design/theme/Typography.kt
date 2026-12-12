package com.appeks.duevox.core.design.theme

import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.appeks.duevox.R

/**
 * Inter, the approved DueVox typeface (static TTFs, SIL OFL 1.1 – see app/third_party/inter).
 *
 * Weights available: Normal (400), Medium (500), SemiBold (600), Bold (700), Black (900),
 * matching the weights used by the approved typography references.
 *
 * TODO(designer): the semantic text styles (introTitle, screenTitle, cardTitle, …) are NOT
 *  defined yet. The mapping of semantic names to references T01–T16 is awaiting final
 *  confirmation, so no size / line height / letter spacing is defined here.
 */
val InterFontFamily = FontFamily(
    Font(R.font.inter_regular, FontWeight.Normal),
    Font(R.font.inter_medium, FontWeight.Medium),
    Font(R.font.inter_semibold, FontWeight.SemiBold),
    Font(R.font.inter_bold, FontWeight.Bold),
    Font(R.font.inter_black, FontWeight.Black),
)
