package com.appeks.duevox.core.design.theme

import androidx.compose.ui.unit.Dp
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

    /**
     * Wider horizontal padding for a short text-only tag such as "Fix". Requested by the
     * project owner as "a bit more"; 8dp is an estimate. TODO(designer): confirm or replace.
     */
    val TagHorizontalPaddingWide = 8.dp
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

    /** Gap between the icon and the label of a swipe action button. Set by the owner. */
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

    // ---- Main screen header ----
    /**
     * Visible gap between the main header and the content under it. Requested by the project
     * owner as 10dp (the Home section gap), which is not on the [AppSpacing] scale; replace it
     * with a token once the designer confirms the value.
     */
    val MainHeaderContentGap = 10.dp

    /**
     * Top padding for content placed right under the main header. The header chips reserve a
     * 48dp touch target around a 35dp shape, so this is the visible gap minus that transparent
     * inset below the chips.
     */
    val MainHeaderContentPadding: Dp
        get() = MainHeaderContentGap - (MinTouchTarget - ChipHeight) / 2

    // ---- Spending breakdown card ----
    /** Minimum height of the card. Specified by the design. */
    val SpendingCardHeight = 188.dp

    /** Side of the legend badge (icon square). Specified by the design: 20 x 20. */
    val SpendingLegendBadgeSize = 20.dp

    /** Gap between the legend badge and its label. Specified by the owner. */
    val SpendingLegendLabelGap = 5.dp

    /** Gap between the total amount and the first legend row. Specified by the owner. */
    val SpendingTotalLegendGap = 15.dp

    // TODO(designer): estimated from the reference image; confirm or replace each of these.
    val SpendingChartSize = 125.dp
    val SpendingChartThickness = 31.dp
    val SpendingChartDepth = 3.dp
    val SpendingLegendIconSize = 12.dp

    /**
     * Largest corner radius of a donut slice. The chart lowers it for every slice when a thin slice
     * cannot fit it, so all slices keep the same radius.
     */
    val SpendingChartSliceCornerRadius = 5.dp

    /** Gap between two neighbouring donut slices, measured along the middle of the ring. */
    val SpendingChartSliceGap = 3.dp

    // ---- Currency share bar ----
    /** Height of the bar. Specified by the owner. */
    val CurrencyBarHeight = 25.dp

    // ---- Provider card (Analytics) ----
    // The 45dp leading frame and the 45dp Cancel button height reuse IconBadgeSizeLarge.

    /**
     * Space between the card edge and its rows, on all four sides. TODO(designer): measured
     * from the reference image; it is not on the [AppSpacing] scale. Confirm or replace.
     */
    val ProviderCardPadding = 14.dp

    /** Gap between the leading frame of a provider row and its text. Specified by the owner. */
    val ProviderItemContentSpacing = 10.dp

    /** Width of the Cancel button of an inactive provider row. Specified by the owner. */
    val ProviderCancelButtonWidth = 62.dp

    /** Divider between two provider rows: width and height. Specified by the owner. */
    val ProviderDividerWidth = 280.dp
    val ProviderDividerHeight = 1.dp

    /**
     * Space between the start edge of the rows and the start of the divider: it begins a little
     * after the leading frame. TODO(designer): the 4dp past the frame is measured from the
     * reference image. Confirm or replace.
     */
    val ProviderDividerStartInset = IconBadgeSizeLarge + 4.dp

    /** Rise arrow before the percent of an overspend row. TODO(designer): estimated; confirm. */
    val ProviderRiseIconSize = 8.dp

    /**
     * Gap between the rise arrow and the percent. TODO(designer): about 2dp measured from the
     * reference image, which is below the [AppSpacing] scale. Confirm or replace.
     */
    val ProviderRiseIconGap = 2.dp

    // ---- Change card (Analytics): height, margins and text gap specified by the owner ----
    // The reference width is 176dp; the card takes its real width from its parent.

    /** Height of the change card. Specified by the owner. */
    val ChangeCardHeight = 70.dp

    /**
     * Space between the start edge of a change card and its leading square. It equals the space
     * above and below the square, so the square keeps the same margin on the start, top and
     * bottom sides. Specified by the owner as 12dp ([AppSpacing.Sm]).
     */
    val ChangeCardLeadingInset = AppSpacing.Sm

    /** Side of the leading square: the card height minus the margin above and below it (46dp). */
    val ChangeCardLeadingSize = ChangeCardHeight - ChangeCardLeadingInset * 2

    /** Gap between the leading square and the texts. Specified by the owner. */
    val ChangeCardContentSpacing = 10.dp

    /** Arrow before the change text. TODO(designer): estimated from the reference; confirm. */
    val ChangeCardArrowSize = 8.dp

    /**
     * Gap between the arrow and the change text. TODO(designer): about 2dp measured from the
     * reference image, which is below the [AppSpacing] scale. Confirm or replace.
     */
    val ChangeCardArrowGap = 2.dp

    // ---- Due summary card (Calendar): height specified by the owner ----

    /** Height of the due summary card. Specified by the owner; a minimum, so it can grow with font scale. */
    val DueSummaryCardHeight = 76.dp

    /** Side of the illustration at the end of the card. TODO(designer): estimated from the reference; confirm. */
    val DueSummaryImageSize = 64.dp

    // ---- Heavy payment days card (Calendar timeline): height specified by the owner ----

    /** Height of the heavy payment days card. Specified by the owner; a minimum, so it can grow with font scale. */
    val HeavyPaymentDaysCardHeight = 76.dp

    // TODO(designer): estimated from the reference image; confirm or replace each of these.
    val HeavyPaymentDaysIconSize = 24.dp
    val HeavyPaymentDaysChevronSize = 10.dp

    // ---- Timeline (Calendar): NOT specified, measured from the reference image ----
    // TODO(designer): confirm or replace each of these.

    /** Dot that starts every day of the timeline. */
    val TimelineDotSize = 10.dp

    /** Vertical line that runs beside the cards of a day, under its dot. */
    val TimelineLineWidth = 2.dp

    /**
     * Gap between the heading of a day (dot and date text) and its first card. Specified by the
     * owner as 5dp, which is not on the [AppSpacing] scale; replace it with a token once the
     * designer confirms the value. The gap between two cards stays [TransactionCardSpacing].
     */
    val TimelineHeaderCardsGap = 5.dp

    /**
     * Gap between the last card of a day and the heading of the next day. Specified by the owner
     * as 5dp, which is not on the [AppSpacing] scale; replace it with a token once the designer
     * confirms the value.
     */
    val TimelineDaysGap = 5.dp

    // ---- Calendar month card (Calendar): height specified by the owner ----

    /**
     * Height of the card around the month calendar. Specified by the owner; a minimum, because a
     * month that spans six weeks is 40dp taller than the five-week month the 312dp is made for.
     */
    val CalendarCardHeight = 312.dp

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
     * Space on each side of the text inside the selected piece. It is wider than
     * [TabHorizontalPadding], so the selected tab is roomier than the others.
     * TODO(designer): requested by the owner as "more padding", the value is an estimate.
     */
    val TabSelectedHorizontalPadding = 16.dp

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

    // ---- Monthly trends card: specified by the owner ----
    val TrendsCardHeight = 162.dp
    val TrendsCardVerticalPadding = 15.dp
    val TrendsBadgeHeight = 24.dp
    val TrendsHeaderChartGap = 30.dp

    /** Plot height derived from the card height, so the card stays 162dp tall at the default font scale. */
    val TrendsChartHeight =
        TrendsCardHeight - TrendsCardVerticalPadding * 2 - TrendsBadgeHeight - TrendsHeaderChartGap

    // ---- Trend chart: specified by the owner ----
    val TrendPreviousLineWidth = 2.dp
    val TrendTooltipHeight = 35.dp

    /** Space between the tooltip text and the tooltip edge, on each side. The width follows the text. */
    val TrendTooltipHorizontalPadding = 10.dp

    // ---- Trend chart: NOT specified, measured from the reference image ----
    // TODO(designer): confirm or replace each of these.
    val TrendLineWidth = 2.5.dp
    val TrendPreviousDashLength = 6.dp
    val TrendPreviousDashGap = 4.dp
    val TrendPointSize = 8.dp
    val TrendPointRingWidth = 2.dp

    /** Down arrow of the change badge; smaller than the standard tag icon. */
    val TrendsBadgeIconSize = 10.dp

    /** The tooltip starts this far to the end of the point's center. */
    val TrendTooltipAnchorGap = 7.dp

    /** The tooltip's top edge sits this far above the point's center (when it opens downward). */
    val TrendTooltipAnchorOverlap = 3.dp
    // ---- AI projection card: specified by the owner ----
    val AiProjectionCardHeight = 76.dp
    val AiProjectionIconSize = 50.dp

    /** Space between the card edge and the icon, at the start, top and bottom (76 = 13 + 50 + 13). */
    val AiProjectionCardPadding = 13.dp

    // ---- AI projection card: NOT specified, measured from the reference image ----
    // TODO(designer): confirm or replace.
    val AiProjectionChevronSize = 8.dp

    // ---- Setting card (Settings): height, margins and text gap specified by the owner ----

    /** Height of the setting card; a minimum, so it can grow with large font scales. */
    val SettingCardHeight = 70.dp

    /** Space between the start edge of a setting card and its icon badge. */
    val SettingCardLeadingInset = 13.dp

    /** Gap between the icon badge and the texts. */
    val SettingCardContentSpacing = 10.dp

    // ---- Setting card: NOT specified, measured from the reference image ----
    // TODO(designer): confirm or replace.
    /** Size of every chevron on the Settings screen: down, forward and the promo card's. */
    val SettingCardChevronSize = 10.dp

    // ---- Settings group card (Language & Voice): size and margins specified by the owner ----

    /** Space between the start / end edge of the group card and the setting cards inside it. */
    val SettingsGroupCardContentInset = 15.dp

    /** Gap between two setting cards inside a group card. */
    val SettingsGroupCardItemSpacing = 5.dp

    /** Space between the last setting card and the bottom edge of the group card. */
    val SettingsGroupCardBottomInset = 10.dp

    /**
     * Minimum height of the group card header (title and illustration). With two setting cards
     * the whole card is 262dp: 107 + 70 + 5 + 70 + 10. A group with more cards grows. The
     * illustration is clipped to the header and never goes behind the setting cards.
     */
    val SettingsGroupCardHeaderHeight = 107.dp

    /**
     * Visible gap between two group cards on the Settings screen. Requested by the project
     * owner as 10dp, which is not on the [AppSpacing] scale; replace it with a token once the
     * designer confirms the value.
     */
    val SettingsGroupSpacing = 10.dp

    /**
     * Visible gap between the last card above a section title and the title itself on the
     * Settings screen (for example "Personal Cloud Backup"). Specified by the owner as 25dp,
     * which is not on the [AppSpacing] scale; replace it with a token once the designer
     * confirms the value.
     */
    val SettingsSectionTitleSpacing = 25.dp

    // ---- Promo card (Settings, Widget Customizer Studio): height and margins specified by the owner ----

    /** Height of the promo card; a minimum, so it can grow with large font scales. */
    val PromoCardHeight = 76.dp

    /** Space between the start edge of the promo card and its image, and between the texts and the end edge. */
    val PromoCardHorizontalInset = 15.dp

    /** Gap between the image and the texts. */
    val PromoCardContentSpacing = 10.dp

    // ---- Promo card: NOT specified, measured from the reference image ----
    // TODO(designer): confirm or replace.
    val PromoCardImageSize = 50.dp

    // ---- Warning banner (Settings, Battery Optimization): height specified by the owner ----

    /** Height of the warning banner; a minimum, so it can grow with large font scales. */
    val WarningBannerHeight = 35.dp

    // ---- Warning banner: NOT specified, measured from the reference image ----
    // TODO(designer): confirm or replace.
    val WarningBannerIconSize = 16.dp

    // ---- Settings links card (Privacy & About): height specified by the owner ----

    /**
     * Height of the settings links card with four rows; a minimum, so it can grow with large
     * font scales. The rows are spread evenly between the [AppSpacing.Lg] insets.
     */
    val SettingsLinksCardHeight = 214.dp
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

    /** Background of a spending breakdown legend badge (the category color). Specified by the design. */
    const val SpendingLegendBadgeFill = 0.10f

    /** Divider between the rows of the provider card (`brandPrimary`). Specified by the owner. */
    const val ProviderDivider = 0.10f

    /** Darkening of the side wall of the 3D donut chart (`contentPrimary`). TODO(designer): estimated. */
    const val SpendingChartSideShade = 0.25f

    /** Dashed line of the previous month in the trend chart (`contentPrimary`). Specified by the owner. */
    const val TrendPreviousLine = 0.10f

    /** Area under the current month line: fades from the line down to nothing (`brandPrimary`). Specified by the owner. */
    const val TrendAreaTop = 0.20f
    const val TrendAreaBottom = 0f

    /** Chevron of the AI projection card (`onBrand`). TODO(designer): estimated from the reference. */
    const val AiProjectionChevron = 0.5f

    /** Fill of the due summary card (`brandPrimary`). Specified by the owner. */
    const val DueSummaryFill = 0.10f

    /** Border of the due summary card (`brandPrimary`). Specified by the owner. */
    const val DueSummaryBorder = 0.20f

    /**
     * Fill of the heavy payment days card, left to right: `warningLight` at the start and
     * `chartPink` at the end. Specified by the owner.
     */
    const val HeavyPaymentDaysFillStart = 0.50f
    const val HeavyPaymentDaysFillEnd = 0.30f

    /** Chevron of the heavy payment days card (`contentPrimary`). Specified by the owner. */
    const val HeavyPaymentDaysChevron = 0.5f

    /** Vertical line of the timeline (`contentPrimary`). TODO(designer): estimated from the reference. */
    const val TimelineLine = 0.20f

    /** Subtitle of the setting card (`contentPrimary`). Specified by the owner. */
    const val SettingCardSubtitle = 0.5f

    /** Forward chevron of the setting card (`contentPrimary`). Specified by the owner. */
    const val SettingCardForwardChevron = 0.5f

    /** Stroke of the warning banner (`contentPrimary`). Specified by the owner. */
    const val WarningBannerBorder = 0.05f
}