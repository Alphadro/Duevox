package com.appeks.duevox.core.design.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.appeks.duevox.R
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.AppTheme
import com.appeks.duevox.core.design.theme.ThemeMode
import com.appeks.duevox.core.design.theme.appColors

@Preview(name = "Light", widthDp = 360)
@Composable
private fun AppTabsLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { AppTabsGallery() }
}

@Preview(name = "Dark", widthDp = 360)
@Composable
private fun AppTabsDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { AppTabsGallery() }
}

@Composable
private fun AppTabsGallery() {
    val icons = listOf(
        R.drawable.ic_badge_home,
        R.drawable.ic_badge_cart,
        R.drawable.ic_badge_car,
        R.drawable.ic_badge_bill,
        R.drawable.ic_badge_calendar,
        R.drawable.ic_badge_globe,
        R.drawable.ic_badge_share,
        R.drawable.ic_badge_update,
    )
    val labels = listOf(
        stringResource(R.string.tab_sample_home),
        stringResource(R.string.tab_sample_shopping),
        stringResource(R.string.tab_sample_car),
        stringResource(R.string.tab_sample_bills),
        stringResource(R.string.tab_sample_calendar),
        stringResource(R.string.tab_sample_travel),
        stringResource(R.string.tab_sample_shared),
        stringResource(R.string.tab_sample_updates),
    )
    val few = labels.take(4).mapIndexed { i, label -> AppTabItem(label, icons[i]) }
    val many = labels.mapIndexed { i, label -> AppTabItem(label, icons[i]) }

    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        Column(
            modifier = Modifier.padding(AppSpacing.Lg),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.Xl),
        ) {
            AppTabs(
                items = few,
                selectedIndex = 1,
                onSelectedIndexChange = {},
                modifier = Modifier.fillMaxWidth(),
            )
            AppTabs(
                items = few,
                selectedIndex = 0,
                onSelectedIndexChange = {},
                unselectedBackground = AppTabsBackground.Surface,
                modifier = Modifier.fillMaxWidth(),
            )
            AppTabs(
                items = few,
                selectedIndex = 3,
                onSelectedIndexChange = {},
                unselectedBackground = AppTabsBackground.Surface,
                showSelectedIcon = false,
                modifier = Modifier.fillMaxWidth(),
            )
            AppTabs(
                items = many,
                selectedIndex = 4,
                onSelectedIndexChange = {},
                unselectedBackground = AppTabsBackground.Surface,
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}
