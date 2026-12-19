package com.appeks.duevox.core.navigation

import com.appeks.duevox.R
import com.appeks.duevox.core.design.components.BottomNavigationItem

/**
 * All navigation destinations of the app.
 *
 * Main tabs are shown in the bottom navigation; internal routes (everything else) hide it.
 * To add a destination: add an object here, register it in `AppNavHost`, and, only if it is
 * a main tab, add it to [bottomNavigationItems].
 */
sealed class AppRoute(val route: String) {

    // ---- Main tabs ----
    data object Home : AppRoute("home")
    data object Analytics : AppRoute("analytics")
    data object Calendar : AppRoute("calendar")
    data object Settings : AppRoute("settings")

    // ---- Internal routes (no bottom navigation) ----
    /** TODO: temporary test destination for verifying back stack and bar visibility. */
    data object SettingsDetails : AppRoute("settings/details")

    /** TODO: temporary component showcase destinations. */
    data object Components : AppRoute("components")
    data object Buttons : AppRoute("components/buttons")
    data object Chips : AppRoute("components/chips")
    data object ActionChips : AppRoute("components/action-chips")
    data object IconChips : AppRoute("components/icon-chips")
    data object CircleChips : AppRoute("components/circle-chips")
    data object Tags : AppRoute("components/tags")
    data object IconBadges : AppRoute("components/icon-badges")
    data object NumberCircles : AppRoute("components/number-circles")
    data object AppLogo : AppRoute("components/app-logo")
    data object InfoBanner : AppRoute("components/info-banner")
    data object DateLabel : AppRoute("components/date-label")
    data object RadioButton : AppRoute("components/radio-button")
    data object CheckCircle : AppRoute("components/check-circle")
    data object SearchField : AppRoute("components/search-field")
    data object Toggle : AppRoute("components/toggle")
    data object SegmentedSwitch : AppRoute("components/segmented-switch")
    data object Tabs : AppRoute("components/tabs")
    data object Headers : AppRoute("components/headers")
    data object SelectableList : AppRoute("components/selectable-list")
    data object OptionSelector : AppRoute("components/option-selector")
    data object CalendarShowcase : AppRoute("components/calendar")
    data object TransactionCards : AppRoute("components/transaction-cards")
    data object SectionHeader : AppRoute("components/section-header")
    data object CurrencyShareBar : AppRoute("components/currency-share-bar")
    data object ProviderCard : AppRoute("components/provider-card")
    data object HeavyPaymentDaysCard : AppRoute("components/heavy-payment-days-card")
    data object TimelineDaySection : AppRoute("components/timeline-day-section")
}

/** Start destination of the app. */
val startRoute: String = AppRoute.Home.route

/**
 * Main tabs in logical (LTR) order. The bar is shown only on these routes; in RTL the
 * layout direction mirrors the order automatically.
 */
val bottomNavigationItems: List<BottomNavigationItem> = listOf(
    BottomNavigationItem(
        AppRoute.Home.route,
        R.string.nav_home,
        R.drawable.ic_nav_home,
        R.drawable.ic_nav_home_ac,
    ),
    BottomNavigationItem(
        AppRoute.Analytics.route,
        R.string.nav_analytics,
        R.drawable.ic_nav_analytics,
        R.drawable.ic_nav_analytics_ac,
    ),
    BottomNavigationItem(
        AppRoute.Calendar.route,
        R.string.nav_calendar,
        R.drawable.ic_nav_calendar,
        R.drawable.ic_nav_calendar_ac,
    ),
    BottomNavigationItem(
        AppRoute.Settings.route,
        R.string.nav_settings,
        R.drawable.ic_nav_settings,
        R.drawable.ic_nav_settings_ac,
    ),
)