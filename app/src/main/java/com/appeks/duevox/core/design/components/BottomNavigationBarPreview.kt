package com.appeks.duevox.core.design.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.appeks.duevox.R
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.AppTheme
import com.appeks.duevox.core.design.theme.ThemeMode
import com.appeks.duevox.core.design.theme.appColors

@Preview(name = "Light", widthDp = 360)
@Composable
private fun BottomNavigationBarLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { BottomNavigationBarGallery() }
}

@Preview(name = "Dark", widthDp = 360)
@Composable
private fun BottomNavigationBarDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { BottomNavigationBarGallery() }
}

// Sample items; the component does not depend on Navigation, so neither does its preview.
private val sampleItems = listOf(
    BottomNavigationItem(
        route = "home",
        labelRes = R.string.nav_home,
        iconRes = R.drawable.ic_nav_home,
        selectedIconRes = R.drawable.ic_nav_home_ac,
    ),
    BottomNavigationItem(
        route = "analytics",
        labelRes = R.string.nav_analytics,
        iconRes = R.drawable.ic_nav_analytics,
        selectedIconRes = R.drawable.ic_nav_analytics_ac,
    ),
    BottomNavigationItem(
        route = "calendar",
        labelRes = R.string.nav_calendar,
        iconRes = R.drawable.ic_nav_calendar,
        selectedIconRes = R.drawable.ic_nav_calendar_ac,
    ),
    BottomNavigationItem(
        route = "settings",
        labelRes = R.string.nav_settings,
        iconRes = R.drawable.ic_nav_settings,
        selectedIconRes = R.drawable.ic_nav_settings_ac,
    ),
)

@Composable
private fun BottomNavigationBarGallery() {
    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        Column(
            // The top padding leaves room for the shadow above the bar.
            modifier = Modifier.padding(top = AppSpacing.Lg),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.Xl),
        ) {
            // First item selected.
            BottomNavigationBar(
                items = sampleItems,
                selectedRoute = "home",
                onItemClick = {},
            )
            // A later item selected.
            BottomNavigationBar(
                items = sampleItems,
                selectedRoute = "calendar",
                onItemClick = {},
            )
            // No item selected (an internal route).
            BottomNavigationBar(
                items = sampleItems,
                selectedRoute = null,
                onItemClick = {},
            )
        }
    }
}
