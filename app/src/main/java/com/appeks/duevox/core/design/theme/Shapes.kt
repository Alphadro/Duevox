package com.appeks.duevox.core.design.theme

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.dp

/** Central shape tokens. */
object AppShapes {
    val Button = RoundedCornerShape(50.dp)
    val Chip = RoundedCornerShape(20.dp)

    /** Content cards, such as the monthly expenses card. */
    val Card = RoundedCornerShape(15.dp)

    /** Swipe action buttons (Pay, Cancel) revealed behind a card. Radius specified by the owner. */
    val SwipeAction = RoundedCornerShape(15.dp)

    /** Image in the leading frame of a transaction card. */
    val ItemImage = RoundedCornerShape(15.dp)

    /** Progress bar: the track and the fill. */
    val ProgressBar = CircleShape

    /** Selectable list item (selected background and ripple). */
    val ListItem = RoundedCornerShape(10.dp)

    /** Items of the option selector: full pill. */
    val OptionSelectorItem = CircleShape

    /** Selected day of the calendar. */
    val CalendarDay = CircleShape

    /** Display-only tags. */
    val Tag = RoundedCornerShape(20.dp)

    /** Round clip for images inside a chip (e.g. a flag). */
    val ChipImage = CircleShape

    /** Icon chips; a percentage radius, so the shadow stays round as well. */
    val IconChip = CircleShape

    /** Display-only icon badge, rounded square. */
    val IconBadge = RoundedCornerShape(10.dp)

    /** Display-only icon badge, circle. */
    val IconBadgeCircle = CircleShape

    /** Status dot and count badge. */
    val Badge = CircleShape

    /** Number circle. */
    val NumberCircle = CircleShape

    /** Check circle. */
    val CheckCircle = CircleShape

    /** Info banner; a percentage radius, so it stays a full pill at any width. */
    val InfoBanner = CircleShape

    /** Dots of the page indicator. */
    val PageIndicatorDot = CircleShape

    /** Search field; the radius is larger than half its height, so it is a full pill. */
    val SearchField = RoundedCornerShape(20.dp)

    /** Radio button: the ring and the inner dot. */
    val RadioButton = CircleShape

    /** Segmented switch: the track and the selected pill. */
    val SegmentedSwitch = RoundedCornerShape(20.dp)

    /** Tabs: every piece (a group of unselected tabs, or the selected tab). */
    val Tab = RoundedCornerShape(AppDimensions.TabCornerRadius)

    /** Toggle: the track and the thumb. */
    val Toggle = CircleShape

    /** Floating action button: a circle. */
    val Fab = CircleShape

    /**
     * Menu of the floating action button: a full pill, as tall as the button.
     * TODO(designer): the corner radius is not specified; confirm.
     */
    val FabMenu = CircleShape

    /** Bottom navigation bar: rounded top corners only. */
    val BottomBar = RoundedCornerShape(
        topStart = AppDimensions.BottomBarCornerRadius,
        topEnd = AppDimensions.BottomBarCornerRadius,
    )
}