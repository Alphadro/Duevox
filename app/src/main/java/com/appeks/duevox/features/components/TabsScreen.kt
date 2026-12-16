package com.appeks.duevox.features.components

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.appeks.duevox.R
import com.appeks.duevox.core.design.components.AppTabItem
import com.appeks.duevox.core.design.components.AppTabs
import com.appeks.duevox.core.design.components.AppTabsBackground
import com.appeks.duevox.core.design.theme.AppSpacing

/**
 * TODO: temporary showcase of the tabs, for visual checks. Every sample is changed by dragging;
 * the tabs cannot be tapped.
 *
 * 1. Tinted background (the first design sample), selected tab in the middle.
 * 2. Surface background, selected tab first.
 * 3. Surface background, selected tab last, without an icon on the selected tab.
 * 4. Tinted background, no icons at all.
 * 5. Ten tabs on a Surface background: they do not fit, so the tabs scroll under the selected
 *    piece, which stays in the middle (scroll to the end to select the first or the last tab).
 * 6. Ten tabs on a Tinted background, without an icon on the selected tab.
 */
@Composable
fun TabsScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(AppSpacing.Lg),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.Xl),
    ) {
        TabsSample(count = 4, background = AppTabsBackground.Tinted, initialIndex = 1)
        TabsSample(count = 4, background = AppTabsBackground.Surface, initialIndex = 0)
        TabsSample(
            count = 4,
            background = AppTabsBackground.Surface,
            initialIndex = 3,
            showSelectedIcon = false,
        )
        TabsSample(
            count = 4,
            background = AppTabsBackground.Tinted,
            initialIndex = 2,
            withIcons = false,
        )
        TabsSample(count = 10, background = AppTabsBackground.Surface, initialIndex = 4)
        TabsSample(
            count = 10,
            background = AppTabsBackground.Tinted,
            initialIndex = 0,
            showSelectedIcon = false,
        )
    }
}

private class SampleTab(
    @StringRes val label: Int,
    @DrawableRes val icon: Int,
)

private val sampleTabs = listOf(
    SampleTab(R.string.tab_sample_all, R.drawable.ic_badge_check),
    SampleTab(R.string.tab_sample_home, R.drawable.ic_badge_home),
    SampleTab(R.string.tab_sample_shopping, R.drawable.ic_badge_cart),
    SampleTab(R.string.tab_sample_car, R.drawable.ic_badge_car),
    SampleTab(R.string.tab_sample_bills, R.drawable.ic_badge_bill),
    SampleTab(R.string.tab_sample_calendar, R.drawable.ic_badge_calendar),
    SampleTab(R.string.tab_sample_travel, R.drawable.ic_badge_globe),
    SampleTab(R.string.tab_sample_shared, R.drawable.ic_badge_share),
    SampleTab(R.string.tab_sample_updates, R.drawable.ic_badge_update),
    SampleTab(R.string.tab_sample_fonts, R.drawable.ic_badge_font),
)

/** One draggable sample; it owns the selection, like a screen would. */
@Composable
private fun TabsSample(
    count: Int,
    background: AppTabsBackground,
    initialIndex: Int,
    modifier: Modifier = Modifier,
    withIcons: Boolean = true,
    showSelectedIcon: Boolean = true,
) {
    var selectedIndex by remember { mutableIntStateOf(initialIndex) }
    val items = sampleTabs.take(count).map { tab ->
        AppTabItem(text = stringResource(tab.label), icon = if (withIcons) tab.icon else null)
    }
    AppTabs(
        items = items,
        selectedIndex = selectedIndex,
        onSelectedIndexChange = { selectedIndex = it },
        modifier = modifier.fillMaxWidth(),
        unselectedBackground = background,
        showSelectedIcon = showSelectedIcon,
    )
}