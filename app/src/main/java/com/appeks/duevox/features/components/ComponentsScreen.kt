package com.appeks.duevox.features.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.appeks.duevox.R
import com.appeks.duevox.core.design.components.AppButton
import com.appeks.duevox.core.design.theme.AppSpacing

/** TODO: temporary index of shared components. */
@Composable
fun ComponentsScreen(
    onOpenButtons: () -> Unit,
    onOpenChips: () -> Unit,
    onOpenActionChips: () -> Unit,
    onOpenIconChips: () -> Unit,
    onOpenCircleChips: () -> Unit,
    onOpenTags: () -> Unit,
    onOpenIconBadges: () -> Unit,
    onOpenNumberCircles: () -> Unit,
    onOpenAppLogo: () -> Unit,
    onOpenInfoBanner: () -> Unit,
    onOpenDateLabel: () -> Unit,
    onOpenRadioButton: () -> Unit,
    onOpenCheckCircle: () -> Unit,
    onOpenSearchField: () -> Unit,
    onOpenToggle: () -> Unit,
    onOpenSegmentedSwitch: () -> Unit,
    onOpenTabs: () -> Unit,
    onOpenHeaders: () -> Unit,
    onOpenSelectableList: () -> Unit,
    onOpenOptionSelector: () -> Unit,
    onOpenCalendar: () -> Unit,
    onOpenTransactionCards: () -> Unit,
    onOpenSectionHeader: () -> Unit,
    onOpenCurrencyShareBar: () -> Unit,
    onOpenProviderCard: () -> Unit,
    onOpenHeavyPaymentDaysCard: () -> Unit,
    onOpenTimelineDaySection: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(AppSpacing.Lg),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.Sm, Alignment.CenterVertically),
    ) {
        AppButton(
            text = stringResource(R.string.button_open_buttons),
            onClick = onOpenButtons,
            modifier = Modifier.fillMaxWidth(),
        )
        AppButton(
            text = stringResource(R.string.button_open_chips),
            onClick = onOpenChips,
            modifier = Modifier.fillMaxWidth(),
        )
        AppButton(
            text = stringResource(R.string.button_open_action_chips),
            onClick = onOpenActionChips,
            modifier = Modifier.fillMaxWidth(),
        )
        AppButton(
            text = stringResource(R.string.button_open_icon_chips),
            onClick = onOpenIconChips,
            modifier = Modifier.fillMaxWidth(),
        )
        AppButton(
            text = stringResource(R.string.button_open_circle_chips),
            onClick = onOpenCircleChips,
            modifier = Modifier.fillMaxWidth(),
        )
        AppButton(
            text = stringResource(R.string.button_open_tags),
            onClick = onOpenTags,
            modifier = Modifier.fillMaxWidth(),
        )
        AppButton(
            text = stringResource(R.string.button_open_icon_badges),
            onClick = onOpenIconBadges,
            modifier = Modifier.fillMaxWidth(),
        )
        AppButton(
            text = stringResource(R.string.button_open_number_circles),
            onClick = onOpenNumberCircles,
            modifier = Modifier.fillMaxWidth(),
        )
        AppButton(
            text = stringResource(R.string.button_open_app_logo),
            onClick = onOpenAppLogo,
            modifier = Modifier.fillMaxWidth(),
        )
        AppButton(
            text = stringResource(R.string.button_open_info_banner),
            onClick = onOpenInfoBanner,
            modifier = Modifier.fillMaxWidth(),
        )
        AppButton(
            text = stringResource(R.string.button_open_date_label),
            onClick = onOpenDateLabel,
            modifier = Modifier.fillMaxWidth(),
        )
        AppButton(
            text = stringResource(R.string.button_open_radio_button),
            onClick = onOpenRadioButton,
            modifier = Modifier.fillMaxWidth(),
        )
        AppButton(
            text = stringResource(R.string.button_open_check_circle),
            onClick = onOpenCheckCircle,
            modifier = Modifier.fillMaxWidth(),
        )
        AppButton(
            text = stringResource(R.string.button_open_search_field),
            onClick = onOpenSearchField,
            modifier = Modifier.fillMaxWidth(),
        )
        AppButton(
            text = stringResource(R.string.button_open_toggle),
            onClick = onOpenToggle,
            modifier = Modifier.fillMaxWidth(),
        )
        AppButton(
            text = stringResource(R.string.button_open_segmented_switch),
            onClick = onOpenSegmentedSwitch,
            modifier = Modifier.fillMaxWidth(),
        )
        AppButton(
            text = stringResource(R.string.button_open_tabs),
            onClick = onOpenTabs,
            modifier = Modifier.fillMaxWidth(),
        )
        AppButton(
            text = stringResource(R.string.button_open_headers),
            onClick = onOpenHeaders,
            modifier = Modifier.fillMaxWidth(),
        )
        AppButton(
            text = stringResource(R.string.button_open_selectable_list),
            onClick = onOpenSelectableList,
            modifier = Modifier.fillMaxWidth(),
        )
        AppButton(
            text = stringResource(R.string.button_open_option_selector),
            onClick = onOpenOptionSelector,
            modifier = Modifier.fillMaxWidth(),
        )
        AppButton(
            text = stringResource(R.string.button_open_calendar),
            onClick = onOpenCalendar,
            modifier = Modifier.fillMaxWidth(),
        )
        AppButton(
            text = stringResource(R.string.button_open_transaction_cards),
            onClick = onOpenTransactionCards,
            modifier = Modifier.fillMaxWidth(),
        )
        AppButton(
            text = stringResource(R.string.button_open_section_header),
            onClick = onOpenSectionHeader,
            modifier = Modifier.fillMaxWidth(),
        )
        AppButton(
            text = stringResource(R.string.button_open_currency_share_bar),
            onClick = onOpenCurrencyShareBar,
            modifier = Modifier.fillMaxWidth(),
        )
        AppButton(
            text = stringResource(R.string.button_open_provider_card),
            onClick = onOpenProviderCard,
            modifier = Modifier.fillMaxWidth(),
        )
        AppButton(
            text = stringResource(R.string.button_open_heavy_payment_days_card),
            onClick = onOpenHeavyPaymentDaysCard,
            modifier = Modifier.fillMaxWidth(),
        )
        AppButton(
            text = stringResource(R.string.button_open_timeline_day_section),
            onClick = onOpenTimelineDaySection,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}