package com.appeks.duevox.core.navigation

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.appeks.duevox.core.design.components.BottomNavigationBar
import com.appeks.duevox.features.analytics.AnalyticsScreen
import com.appeks.duevox.features.calendar.CalendarTabScreen
import com.appeks.duevox.features.components.ActionChipsScreen
import com.appeks.duevox.features.components.AppLogoScreen
import com.appeks.duevox.features.components.ButtonsScreen
import com.appeks.duevox.features.components.CheckCircleScreen
import com.appeks.duevox.features.components.ChipsScreen
import com.appeks.duevox.features.components.CircleChipsScreen
import com.appeks.duevox.features.components.CurrencyShareBarScreen
import com.appeks.duevox.features.components.ComponentsScreen
import com.appeks.duevox.features.components.DateLabelScreen
import com.appeks.duevox.features.components.HeadersScreen
import com.appeks.duevox.features.components.HeavyPaymentDaysCardScreen
import com.appeks.duevox.features.components.IconBadgesScreen
import com.appeks.duevox.features.components.IconChipsScreen
import com.appeks.duevox.features.components.InfoBannerScreen
import com.appeks.duevox.features.components.NumberCirclesScreen
import com.appeks.duevox.features.components.RadioButtonScreen
import com.appeks.duevox.features.components.SearchFieldScreen
import com.appeks.duevox.features.components.SegmentedSwitchScreen
import com.appeks.duevox.features.components.CalendarScreen
import com.appeks.duevox.features.components.SectionHeaderScreen
import com.appeks.duevox.features.components.SelectableListScreen
import com.appeks.duevox.features.components.OptionSelectorScreen
import com.appeks.duevox.features.components.ProviderCardScreen
import com.appeks.duevox.features.components.TabsScreen
import com.appeks.duevox.features.components.TagsScreen
import com.appeks.duevox.features.components.TimelineDaySectionScreen
import com.appeks.duevox.features.components.ToggleScreen
import com.appeks.duevox.features.components.TransactionCardsScreen
import com.appeks.duevox.features.home.HomeScreen
import com.appeks.duevox.features.settings.SettingsDetailsScreen
import com.appeks.duevox.features.settings.SettingsScreen

/**
 * App-level scaffold + navigation host.
 *
 * The bottom bar is owned here (not by screens) and is visible only while the current
 * destination is one of [bottomNavigationItems].
 */
@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    // Before the graph is attached there is no entry yet; the start route is the right fallback.
    val currentRoute = backStackEntry?.destination?.route ?: startRoute
    val showBottomBar = bottomNavigationItems.any { it.route == currentRoute }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        // System bars are hidden; only keep content clear of the camera cutout.
        contentWindowInsets = WindowInsets.displayCutout,
        bottomBar = {
            if (showBottomBar) {
                BottomNavigationBar(
                    items = bottomNavigationItems,
                    selectedRoute = currentRoute,
                    onItemClick = { item -> navController.navigateToTab(item.route) },
                )
            }
        },
    ) { innerPadding ->
        AppNavHost(
            navController = navController,
            modifier = Modifier.padding(innerPadding),
        )
    }
}

@Composable
private fun AppNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier,
) {
    NavHost(
        navController = navController,
        startDestination = startRoute,
        modifier = modifier,
    ) {
        composable(AppRoute.Home.route) {
            HomeScreen(
                onViewAnalytics = { navController.navigateToTab(AppRoute.Analytics.route) },
            )
        }
        composable(AppRoute.Components.route) {
            ComponentsScreen(
                onOpenButtons = {
                    navController.navigate(AppRoute.Buttons.route) { launchSingleTop = true }
                },
                onOpenChips = {
                    navController.navigate(AppRoute.Chips.route) { launchSingleTop = true }
                },
                onOpenActionChips = {
                    navController.navigate(AppRoute.ActionChips.route) { launchSingleTop = true }
                },
                onOpenIconChips = {
                    navController.navigate(AppRoute.IconChips.route) { launchSingleTop = true }
                },
                onOpenCircleChips = {
                    navController.navigate(AppRoute.CircleChips.route) { launchSingleTop = true }
                },
                onOpenTags = {
                    navController.navigate(AppRoute.Tags.route) { launchSingleTop = true }
                },
                onOpenIconBadges = {
                    navController.navigate(AppRoute.IconBadges.route) { launchSingleTop = true }
                },
                onOpenNumberCircles = {
                    navController.navigate(AppRoute.NumberCircles.route) { launchSingleTop = true }
                },
                onOpenAppLogo = {
                    navController.navigate(AppRoute.AppLogo.route) { launchSingleTop = true }
                },
                onOpenInfoBanner = {
                    navController.navigate(AppRoute.InfoBanner.route) { launchSingleTop = true }
                },
                onOpenDateLabel = {
                    navController.navigate(AppRoute.DateLabel.route) { launchSingleTop = true }
                },
                onOpenRadioButton = {
                    navController.navigate(AppRoute.RadioButton.route) { launchSingleTop = true }
                },
                onOpenCheckCircle = {
                    navController.navigate(AppRoute.CheckCircle.route) { launchSingleTop = true }
                },
                onOpenSearchField = {
                    navController.navigate(AppRoute.SearchField.route) { launchSingleTop = true }
                },
                onOpenToggle = {
                    navController.navigate(AppRoute.Toggle.route) { launchSingleTop = true }
                },
                onOpenSegmentedSwitch = {
                    navController.navigate(AppRoute.SegmentedSwitch.route) { launchSingleTop = true }
                },
                onOpenTabs = {
                    navController.navigate(AppRoute.Tabs.route) { launchSingleTop = true }
                },
                onOpenHeaders = {
                    navController.navigate(AppRoute.Headers.route) { launchSingleTop = true }
                },
                onOpenSelectableList = {
                    navController.navigate(AppRoute.SelectableList.route) { launchSingleTop = true }
                },
                onOpenOptionSelector = {
                    navController.navigate(AppRoute.OptionSelector.route) { launchSingleTop = true }
                },
                onOpenCalendar = {
                    navController.navigate(AppRoute.CalendarShowcase.route) { launchSingleTop = true }
                },
                onOpenTransactionCards = {
                    navController.navigate(AppRoute.TransactionCards.route) { launchSingleTop = true }
                },
                onOpenSectionHeader = {
                    navController.navigate(AppRoute.SectionHeader.route) { launchSingleTop = true }
                },
                onOpenCurrencyShareBar = {
                    navController.navigate(AppRoute.CurrencyShareBar.route) { launchSingleTop = true }
                },
                onOpenProviderCard = {
                    navController.navigate(AppRoute.ProviderCard.route) { launchSingleTop = true }
                },
                onOpenHeavyPaymentDaysCard = {
                    navController.navigate(AppRoute.HeavyPaymentDaysCard.route) { launchSingleTop = true }
                },
                onOpenTimelineDaySection = {
                    navController.navigate(AppRoute.TimelineDaySection.route) { launchSingleTop = true }
                },
            )
        }
        composable(AppRoute.Buttons.route) { ButtonsScreen() }
        composable(AppRoute.Chips.route) { ChipsScreen() }
        composable(AppRoute.ActionChips.route) { ActionChipsScreen() }
        composable(AppRoute.IconChips.route) { IconChipsScreen() }
        composable(AppRoute.CircleChips.route) { CircleChipsScreen() }
        composable(AppRoute.Tags.route) { TagsScreen() }
        composable(AppRoute.IconBadges.route) { IconBadgesScreen() }
        composable(AppRoute.NumberCircles.route) { NumberCirclesScreen() }
        composable(AppRoute.AppLogo.route) { AppLogoScreen() }
        composable(AppRoute.InfoBanner.route) { InfoBannerScreen() }
        composable(AppRoute.DateLabel.route) { DateLabelScreen() }
        composable(AppRoute.RadioButton.route) { RadioButtonScreen() }
        composable(AppRoute.CheckCircle.route) { CheckCircleScreen() }
        composable(AppRoute.SearchField.route) { SearchFieldScreen() }
        composable(AppRoute.Toggle.route) { ToggleScreen() }
        composable(AppRoute.SegmentedSwitch.route) { SegmentedSwitchScreen() }
        composable(AppRoute.Tabs.route) { TabsScreen() }
        composable(AppRoute.Headers.route) { HeadersScreen() }
        composable(AppRoute.SelectableList.route) { SelectableListScreen() }
        composable(AppRoute.OptionSelector.route) { OptionSelectorScreen() }
        composable(AppRoute.CalendarShowcase.route) { CalendarScreen() }
        composable(AppRoute.TransactionCards.route) { TransactionCardsScreen() }
        composable(AppRoute.SectionHeader.route) { SectionHeaderScreen() }
        composable(AppRoute.CurrencyShareBar.route) { CurrencyShareBarScreen() }
        composable(AppRoute.ProviderCard.route) { ProviderCardScreen() }
        composable(AppRoute.HeavyPaymentDaysCard.route) { HeavyPaymentDaysCardScreen() }
        composable(AppRoute.TimelineDaySection.route) { TimelineDaySectionScreen() }
        composable(AppRoute.Analytics.route) { AnalyticsScreen() }
        composable(AppRoute.Calendar.route) { CalendarTabScreen() }
        composable(AppRoute.Settings.route) {
            SettingsScreen(
                onOpenComponents = {
                    navController.navigate(AppRoute.Components.route) { launchSingleTop = true }
                },
            )
        }
        composable(AppRoute.SettingsDetails.route) { SettingsDetailsScreen() }
    }
}

/**
 * Standard bottom-navigation switching: the back stack never grows beyond the start
 * destination + the selected tab, re-selecting the current tab is a no-op, and per-tab
 * state is saved/restored so independent tab back stacks can be built on top later.
 */
private fun NavHostController.navigateToTab(route: String) {
    navigate(route) {
        popUpTo(graph.findStartDestination().id) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}