package com.appeks.duevox.features.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.appeks.duevox.R
import com.appeks.duevox.core.design.components.AppCurrencyShare
import com.appeks.duevox.core.design.components.AppCurrencyShareBar
import com.appeks.duevox.core.design.theme.AppSpacing

/**
 * TODO: temporary showcase of the currency share bar: three, two and one currency. The codes
 * are the same strings as the currency rows of the selectable list.
 */
@Composable
fun CurrencyShareBarScreen(modifier: Modifier = Modifier) {
    val eur = AppCurrencyShare(stringResource(R.string.list_sample_eur), percent = 70, amount = "€345")
    val usd = AppCurrencyShare(stringResource(R.string.list_sample_usd), percent = 25, amount = "\$45")
    val gbp = AppCurrencyShare(stringResource(R.string.list_sample_gbp), percent = 5, amount = "£12")

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(AppSpacing.Lg),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.Md),
    ) {
        AppCurrencyShareBar(items = listOf(eur, usd, gbp))
        AppCurrencyShareBar(items = listOf(eur.copy(percent = 60), usd.copy(percent = 40)))
        AppCurrencyShareBar(items = listOf(eur.copy(percent = 100)))
    }
}