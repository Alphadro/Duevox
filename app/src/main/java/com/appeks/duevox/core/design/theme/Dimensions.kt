package com.appeks.duevox.core.design.theme

import androidx.compose.ui.unit.dp

/** Central dimension tokens. */
object AppDimensions {
    val ButtonHeight = 45.dp
    val ButtonHeightLarge = 50.dp
    val ButtonHorizontalPadding = 20.dp
    val ButtonIconSpacing = 8.dp
    val ButtonBorderWidth = 1.dp
    val ButtonIconSize = 16.dp

    // ---- Selector chip: specified by the design ----
    val ChipHeight = 35.dp
    val ChipBorderWidth = 1.dp

    // ---- Selector chip: NOT specified, estimated from the reference image ----
    // TODO(designer): confirm or replace each of these.
    val ChipHorizontalPadding = 16.dp
    val ChipContentSpacing = 6.dp
    val ChipImageSize = 16.dp
    val ChipIconSize = 16.dp

    // Chip shadow (contentPrimary), two layers: a wide faint ambient one and a tight contact one.
    val ChipShadowAmbientBlur = 16.dp
    val ChipShadowAmbientOffsetY = 4.dp
    val ChipShadowContactBlur = 3.dp
    val ChipShadowContactOffsetY = 1.dp

    // ---- Icon chip (height specified; the rest measured from the reference image) ----
    val IconChipSize = 30.dp
    val IconChipWideWidth = 36.dp
    val IconChipIconSize = 16.dp
    val IconChipMediumSize = 35.dp
    val IconChipMediumIconSize = 18.dp

    val StatusDotSize = 7.dp
    val StatusDotTopInset = 4.dp
    val StatusDotEndInset = 5.5.dp

    val CountBadgeSize = 12.dp
    val CountBadgeTopInset = 3.5.dp
    val CountBadgeHorizontalPadding = 2.dp

    // ---- Tag (heights specified; the rest measured from the reference image) ----
    val TagHeightSmall = 20.dp
    val TagHeightMedium = 22.dp
    val TagHeightLarge = 23.dp
    val TagHorizontalPadding = 5.dp
    val TagContentSpacing = 5.dp
    val TagIconSize = 15.dp

    // ---- Icon badge (display-only rounded square; sizes measured from the reference) ----
    val IconBadgeSizeExtraLarge = 50.dp
    val IconBadgeSizeLarge = 45.dp
    val IconBadgeSizeMedium = 40.dp
    val IconBadgeSizeSmall = 36.dp
    val IconBadgeSizeCompact = 35.dp
    val IconBadgeSizeExtraSmall = 30.dp

    // ---- Number circle: specified by the design ----
    val NumberCircleSize = 30.dp

    // ---- Check circle: specified by the design ----
    val CheckCircleSize = 20.dp
    // ---- Check circle: NOT specified, estimated from the reference image ----
// TODO(designer): confirm or replace.
    val CheckCircleIconSize = 10.dp
    // ---- App logo (icon + app name): specified by the design ----
    val AppLogoHeight = 35.dp

    // ---- Info banner: specified by the design ----
    val InfoBannerHeight = 35.dp
    val InfoBannerDividerHeight = 23.dp

    // ---- Info banner: NOT specified, estimated from the reference image ----
    // TODO(designer): confirm or replace each of these.
    val InfoBannerBorderWidth = 1.dp
    val InfoBannerDividerWidth = 1.dp
    val InfoBannerIconSize = 16.dp
    val InfoBannerChevronSize = 8.dp

    // ---- Page indicator: dot size specified by the design, spacing estimated from the reference ----
    // TODO(designer): confirm the spacing.
    val PageIndicatorDotSize = 15.dp
    val PageIndicatorDotSpacing = 20.dp

    // ---- Date label: specified by the design ----
    val DateLabelIconSize = 10.dp

    // ---- Search field: height specified by the design, the icon measured from the reference ----
    val SearchFieldHeight = 38.dp
    val SearchFieldIconSize = 16.dp

    // ---- Radio button: size specified by the design, the rest measured from the reference ----
    val RadioButtonSize = 25.dp
    val RadioButtonBorderWidth = 2.dp
    val RadioButtonInnerSize = 17.dp

    // ---- Bottom navigation bar: specified by the design ----
    val BottomBarHeight = 84.dp
    val BottomBarCornerRadius = 20.dp
    val BottomBarIconSize = 20.dp
    val BottomBarIndicatorWidth = 50.dp
    val BottomBarIndicatorHeight = 2.dp
    val BottomBarLabelIndicatorSpacing = 6.dp

    // ---- Bottom navigation bar: NOT specified (design says only "subtle soft shadow" and
    // "very subtle line") ----
    // TODO(designer): confirm or replace each of these.
    val BottomBarShadowElevation = 8.dp
    val BottomBarTopEdgeLineWidth = 1.dp
}

/** Central opacity tokens. */
object AppOpacity {
    /**
     * Background opacity of every tonal fill (chips, tags, icon badges, tonal buttons): the
     * base color at 15%.
     */
    const val TonalFill = 0.15f

    /**
     * Fill of the accent tonal button.
     * TODO(designer): still 5%; confirm whether it should use [TonalFill] too.
     */
    const val AccentTonalFill = 0.05f
    const val TonalBorder = 0.30f

    /** Icon and label of an unselected bottom navigation item (`contentPrimary`). */
    const val InactiveContent = 0.5f

    /**
     * Icon and text of the date label (`contentPrimary`). Same value as [InactiveContent], kept
     * separate because the two roles may be tuned independently.
     */
    const val DateLabelContent = 0.5f

    /** Opacities of the two chip shadow layers; about half is visible at the chip edge. */
    const val ChipShadowAmbient = 0.09f
    const val ChipShadowContact = 0.06f

    /** Info banner fill (`brandPrimary`), horizontal fade from start to end. */
    const val InfoBannerFillStart = 0.10f
    const val InfoBannerFillEnd = 0.05f

    /** Info banner stroke (`brandPrimary`). */
    const val InfoBannerBorder = 0.10f

    /** Divider line between the icon and the text of the info banner (`brandPrimary`). */
    const val InfoBannerDivider = 0.20f

    /** Ring of an unselected radio button (`contentPrimary`). */
    const val RadioButtonInactiveBorder = 0.20f

    /** Fill of the search field (`contentPrimary`). */
    const val SearchFieldFill = 0.05f

    /** Hint text of the search field (`contentPrimary`). */
    const val SearchFieldHint = 0.5f
}