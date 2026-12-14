package com.appeks.duevox.features.components

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.appeks.duevox.R
import com.appeks.duevox.core.design.components.AppSelectorChip
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography
import com.appeks.duevox.core.design.theme.AppSpacing

/**
 * TODO: temporary showcase of the selector chip, for visual checks.
 *
 * 1. The four chips of the design reference (static).
 * 2. Chip that opens a dropdown (sample).
 * 3. Chip that opens a bottom sheet (sample).
 */
@Composable
fun ChipsScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(AppSpacing.Lg),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.Sm),
    ) {
        // Design reference variants. The flag is a placeholder asset.
        AppSelectorChip(
            text = stringResource(R.string.chip_usd),
            onClick = {},
            leadingImage = R.drawable.img_flag_us,
        )
        AppSelectorChip(text = stringResource(R.string.chip_monthly), onClick = {})
        AppSelectorChip(text = stringResource(R.string.chip_change), onClick = {})
        AppSelectorChip(text = stringResource(R.string.chip_eur), onClick = {})

        CurrencyDropdownSample()
        PeriodBottomSheetSample()
    }
}

private class CurrencyOption(
    @StringRes val label: Int,
    @DrawableRes val flag: Int?,
)

/** Sample 1: tapping the chip opens a dropdown menu anchored to it. */
@Composable
private fun CurrencyDropdownSample() {
    val colors = MaterialTheme.appColors
    val options = remember {
        listOf(
            CurrencyOption(R.string.chip_usd, R.drawable.img_flag_us),
            CurrencyOption(R.string.chip_eur, flag = null), // no EUR flag asset yet
        )
    }
    var selected by remember { mutableStateOf(options.first()) }
    var expanded by remember { mutableStateOf(false) }

    Box {
        AppSelectorChip(
            text = stringResource(selected.label),
            onClick = { expanded = true },
            leadingImage = selected.flag,
        )
        // This material3 version has no `containerColor` on DropdownMenu, so the menu surface
        // (and its tonal-elevation tint) is mapped to the page background through the scheme.
        MaterialTheme(
            colorScheme = MaterialTheme.colorScheme.copy(
                surface = colors.backgroundPrimary,
                surfaceTint = colors.backgroundPrimary,
            ),
        ) {
            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
            ) {
                options.forEach { option ->
                    DropdownMenuItem(
                        text = {
                            Text(
                                text = stringResource(option.label),
                                style = MaterialTheme.appTypography.buttonLabel,
                                color = colors.contentPrimary,
                            )
                        },
                        onClick = {
                            selected = option
                            expanded = false
                        },
                    )
                }
            }
        }
    }
}

/** Sample 2: tapping the chip opens a modal bottom sheet. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PeriodBottomSheetSample() {
    val colors = MaterialTheme.appColors
    val typography = MaterialTheme.appTypography
    val options = remember {
        listOf(R.string.chip_monthly, R.string.chip_weekly, R.string.chip_yearly)
    }
    var selected by remember { mutableStateOf(options.first()) }
    var showSheet by remember { mutableStateOf(false) }

    AppSelectorChip(
        text = stringResource(selected),
        onClick = { showSheet = true },
    )

    if (showSheet) {
        ModalBottomSheet(
            onDismissRequest = { showSheet = false },
            // The Color System uses the page background for bottom sheets.
            containerColor = colors.backgroundPrimary,
        ) {
            Column(
                modifier = Modifier.padding(start = AppSpacing.Lg, end = AppSpacing.Lg, bottom = AppSpacing.Xl),
            ) {
                Text(
                    text = stringResource(R.string.chip_sheet_period_title),
                    style = typography.screenTitle,
                    color = colors.contentPrimary,
                    modifier = Modifier.padding(bottom = AppSpacing.Xs),
                )
                options.forEach { option ->
                    Text(
                        text = stringResource(option),
                        style = typography.buttonLabel,
                        color = colors.contentPrimary,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                selected = option
                                showSheet = false
                            }
                            .padding(vertical = AppSpacing.Sm),
                    )
                }
            }
        }
    }
}
