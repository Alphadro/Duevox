package com.appeks.duevox.core.design.theme

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.dp

/** Central shape tokens. */
object AppShapes {
    val Button = RoundedCornerShape(50.dp)
    val Chip = RoundedCornerShape(20.dp)

    /** Display-only tags. */
    val Tag = RoundedCornerShape(20.dp)

    /** Round clip for images inside a chip (e.g. a flag). */
    val ChipImage = CircleShape

    /** Icon chips; a percentage radius, so the shadow stays round as well. */
    val IconChip = CircleShape

    /** Display-only icon badges. */
    val IconBadge = RoundedCornerShape(10.dp)

    /** Status dot and count badge. */
    val Badge = CircleShape

    /** Bottom navigation bar: rounded top corners only. */
    val BottomBar = RoundedCornerShape(
        topStart = AppDimensions.BottomBarCornerRadius,
        topEnd = AppDimensions.BottomBarCornerRadius,
    )
}