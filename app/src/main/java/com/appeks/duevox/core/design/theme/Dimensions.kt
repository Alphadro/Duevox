package com.appeks.duevox.core.design.theme

import androidx.compose.ui.unit.dp

/** Central dimension tokens. */
object AppDimensions {
    /**
     * Minimum touch target of the platform (48dp). Chips and the info banner reserve it around
     * their smaller visible shape, which adds transparent space above and below them.
     */
    val MinTouchTarget = 48.dp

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

    /** Leading icon of the action chip. Reduced from 16dp (then 12dp) so it does not dominate the label. */
    val ChipIconSize = 10.dp

    /** Trailing chevron of the selector chip. */
    val ChipArrowIconSize = 10.dp

    /** Trailing chevron of the action chip. Slightly smaller than the selector chip chevron. */
    val ActionChipArrowIconSize = 8.dp

    /** Glyph of the close cross in an icon chip. */
    val IconChipCloseIconSize = 8.dp

    // ---- Soft shadow shared by chips and the segmented switch (`softShadow`, contentPrimary) ----
    // Two layers: a wide faint ambient one and a tight contact one.
    val SoftShadowAmbientBlur = 16.dp
    val SoftShadowAmbientOffsetY = 4.dp
    val SoftShadowContactBlur = 3.dp
    val SoftShadowContactOffsetY = 1.dp

    // ---- Icon chip (height specified; the rest measured from the reference image) ----
    val IconChipSize = 30.dp
    val IconChipWideWidth = 36.dp
    val IconChipIconSize = 16.dp
    val IconChipMediumSize = 35.dp
    val IconChipMediumIconSize = 18.dp

    /** Smaller glyph of an icon chip, for chevrons and the close cross (both chip sizes). */
    val IconChipCompactIconSize = 12.dp

    /** Shift of a chevron toward its tip inside a round chip, so that it looks centered. */
    val ChevronOpticalOffset = 1.dp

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
    /** Reduced from 15dp so the icon does not dominate the tag text. */
    val TagIconSize = 14.dp

    // ---- Icon badge (display-only rounded square; sizes measured from the reference) ----
    val IconBadgeSizeExtraLarge = 50.dp
    val IconBadgeSizeLarge = 45.dp
    val IconBadgeSizeMedium = 40.dp
    val IconBadgeSizeSmall = 36.dp
    val IconBadgeSizeCompact = 35.dp
    val IconBadgeSizeExtraSmall = 30.dp

    // ---- Count card (height specified by the design; icon-to-text gap specified by the owner) ----
    val CountCardHeight = 60.dp
    val CountCardContentSpacing = 10.dp

    // TODO(designer): estimated from the reference image; confirm or replace.
    val CountCardChevronSize = 10.dp

    // ---- Transaction card: height and icon-to-text gap specified by the owner ----
    // The 45dp leading frame reuses IconBadgeSizeLarge.
    val TransactionCardHeight = 60.dp
    val TransactionCardContentSpacing = 10.dp

    /**
     * Space between the start edge of a transaction card and its leading frame. It equals the
     * space above and below the frame, (card height - frame) / 2, so the frame keeps the same
     * margin on the top, bottom and start sides.
     */
    val TransactionCardLeadingInset = (TransactionCardHeight - IconBadgeSizeLarge) / 2

    /** Gap between two stacked transaction cards (Home list, showcase, preview). */
    val TransactionCardSpacing = 10.dp

    // TODO(designer): estimated from the reference image; confirm or replace each of these.
    val TransactionCardProgressHeight = 4.dp
    val TransactionCardChevronSize = 10.dp

    // ---- Swipe action buttons (Pay, Cancel) revealed by dragging a card ----
    /** Width of one swipe action button. Specified by the owner; the height follows the card. */
    val SwipeActionWidth = 60.dp

    /**
     * Gap between a card and its first swipe action button, and between two buttons. Specified
     * by the owner as 5dp, which is not on the [AppSpacing] scale.
     */
    val SwipeActionSpacing = 5.dp

    // TODO(designer): estimated from the reference image; confirm or replace.
    val SwipeActionIconSize = 14.dp

    // TODO(designer): estimated; the owner asked for the icon to sit closer to the label.
    val SwipeActionContentSpacing = 2.dp

    // ---- Section header ----
    // TODO(designer): estimated from the reference image; confirm or replace.
    val SectionHeaderChevronSize = 10.dp

    // ---- Floating action button: sizes specified by the design ----
    // The menu is as tall as the button, so both use FabSize.
    val FabSize = 54.dp
    val FabMenuDividerHeight = 22.dp
    val FabMenuDividerWidth = 1.dp

    /** Total width of the open button: the menu and the button together. */
    val FabExpandedWidth = 175.dp

    /**
     * Width of one menu item. The two items and the divider fill the open width left of the
     * button, so a change of [FabExpandedWidth] spreads the items out or in.
     */
    val FabMenuItemWidth = (FabExpandedWidth - FabSize - FabMenuDividerWidth) / 2

    // TODO(designer): estimated; confirm or replace each of these.
    val FabIconSize = 20.dp
    val FabMenuIconSize = 18.dp

    // ---- Monthly expenses card: height specified by the design ----
    val ExpensesCardHeight = 138.dp

    // TODO(designer): estimated from the reference image; confirm or replace.
    val ExpensesVisibilityIconSize = 20.dp

    // ---- Number circle: specified by the design ----
    val NumberCircleSize = 30.dp

    // ---- Check circle: specified by the design ----
    val CheckCircleSize = 20.dp
    // ---- Check circle: NOT specified, estimated from the reference image ----
// TODO(designer): confirm or replace.
    val CheckCircleIconSize = 10.dp
    // ---- Selectable list item (language, currency): specified by the design ----
    val ListItemHeight = 40.dp
    val ListItemImageSize = 25.dp

    // ---- Option selector: specified by the design ----
    val OptionSelectorHeight = 35.dp

    // ---- Calendar: NOT specified, measured from the reference image ----
    val CalendarDayHeight = 40.dp
    val CalendarDayCircleSize = 28.dp
    val CalendarRangeBandHeight = 33.dp
    val CalendarMarkerSize = 5.dp

    /** Ring around the selected day, outside its circle. The width is an estimate. */
    val CalendarSelectedStrokeWidth = 3.dp

    /** How far the circle of a selected single day moves down in a calendar that shows markers. An estimate. */
    val CalendarSelectedMarkerDayOffset = 3.dp

    /** How much each marker dot of a day covers the previous one. An estimate. */
    val CalendarMarkerOverlap = 1.dp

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

    // ---- Toggle: size and thumb specified by the design ----
    val ToggleWidth = 35.dp
    val ToggleHeight = 20.dp
    val ToggleThumbSize = 15.dp

    /** Gap between the thumb and the track edge, derived so the thumb is vertically centered. */
    val ToggleThumbInset = (ToggleHeight - ToggleThumbSize) / 2

    // ---- Segmented switch: size and stroke specified by the design ----
    val SegmentedSwitchWidth = 140.dp
    val SegmentedSwitchHeight = 35.dp
    val SegmentedSwitchBorderWidth = 1.dp

    // ---- Segmented switch: NOT specified, measured from the reference image ----
    // TODO(designer): confirm or replace. Horizontal padding between the selected pill's edge
    // and its text; the pill grows to its text plus this padding on both sides.
    val SegmentedSwitchPillHorizontalPadding = 11.dp

    // ---- Tabs: height and text spacing specified by the design ----
    val TabHeight = 35.dp

    /** 10dp on each side of the text, so the texts of neighbouring tabs are 20dp apart. */
    val TabHorizontalPadding = 10.dp

    /**
     * Corner radius of every tab piece. It is larger than half of [TabHeight], so the pieces
     * are full pills (the effective radius is half the height).
     */
    val TabCornerRadius = 20.dp

    // ---- Tabs: NOT specified, estimated ----
    // TODO(designer): confirm or replace each of these.
    val TabContentSpacing = 6.dp
    val TabIconSize = 16.dp

    /** Width of the edge hint (fade and chevron) of a scrolling tab strip. */
    val TabArrowSize = 35.dp

    /** Chevron of the edge hint; it is only a hint, so it is small. */
    val TabArrowIconSize = 10.dp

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

    /** Vertical divider between the two items of the floating action button menu (`brandPrimary`). */
    const val FabMenuDivider = 0.20f

    /**
     * Fill of a translucent action chip (`backgroundPrimary`), for chips drawn over an
     * illustration, such as "View Analytics" on the Home expenses card.
     */
    const val ActionChipTranslucentFill = 0.70f
    const val TonalBorder = 0.30f

    /** Title and chevron of the count card (`contentPrimary`). */
    const val CountCardSecondaryContent = 0.5f

    /** Subtitle and chevron of the transaction card (`contentPrimary`). */
    const val TransactionCardSecondaryContent = 0.5f

    /** Empty part of the installment progress bar of the transaction card (`contentPrimary`). */
    const val TransactionProgressTrack = 0.10f

    /** Icon and label of an unselected bottom navigation item (`contentPrimary`). */
    const val InactiveContent = 0.5f

    /**
     * Icon and text of the date label (`contentPrimary`). Same value as [InactiveContent], kept
     * separate because the two roles may be tuned independently.
     */
    const val DateLabelContent = 0.5f

    /** Opacities of the two soft shadow layers; about half is visible at the element edge. */
    const val SoftShadowAmbient = 0.09f
    const val SoftShadowContact = 0.06f

    /** Background of a selected list item (`brandPrimary`). */
    const val ListItemSelectedFill = 0.10f

    /** Secondary text of a list item (`contentPrimary`). */
    const val ListItemSecondaryContent = 0.80f

    /** Unselected item of the option selector (`contentPrimary`). */
    const val OptionSelectorUnselectedFill = 0.05f

    /** Band behind the selected range of the calendar (`brandPrimary`). */
    const val CalendarRangeFill = 0.10f

    /** Ring around the selected day of the calendar (`contentPrimary`). */
    const val CalendarSelectedStroke = 0.05f

    /** Track of the segmented switch (`contentPrimary`). */
    const val SegmentedSwitchTrack = 0.10f

    /** Info banner fill (`brandPrimary`), horizontal fade from start to end. */
    const val InfoBannerFillStart = 0.10f
    const val InfoBannerFillEnd = 0.05f

    /** Info banner stroke (`brandPrimary`). */
    const val InfoBannerBorder = 0.10f

    /** Divider line between the icon and the text of the info banner (`brandPrimary`). */
    const val InfoBannerDivider = 0.20f

    /** Ring of an unselected radio button (`contentPrimary`). */
    const val RadioButtonInactiveBorder = 0.20f

    /** Track of an inactive toggle (`contentPrimary`). */
    const val ToggleInactiveTrack = 0.30f

    /** Fill of the search field (`contentPrimary`). */
    const val SearchFieldFill = 0.05f

    /** Hint text of the search field (`contentPrimary`). */
    const val SearchFieldHint = 0.5f

    /** Tinted background of the unselected tabs (`contentPrimary`). */
    const val TabsGroupFill = 0.05f

    /** Outer end of the edge hint of a scrolling tab strip fades out to this. */
    const val TabEdgeFadeEnd = 0f

    /** Both ends of the selected bottom navigation indicator line fade out to this (`brandPrimary`). */
    const val BottomBarIndicatorEdge = 0f
}