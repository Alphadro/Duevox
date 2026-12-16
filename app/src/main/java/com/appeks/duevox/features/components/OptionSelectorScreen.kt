package com.appeks.duevox.features.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.appeks.duevox.R
import com.appeks.duevox.core.design.components.AppOptionSelector
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.appTypography

/** TODO: temporary showcase of the option selector. */
@Composable
fun OptionSelectorScreen(modifier: Modifier = Modifier) {
    var durationIndex by rememberSaveable { mutableIntStateOf(0) }
    var sizeIndex by rememberSaveable { mutableIntStateOf(0) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(AppSpacing.Xs),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.Md, Alignment.CenterVertically),
    ) {
        AppOptionSelector(
            options = listOf(
                stringResource(R.string.option_1_hour),
                stringResource(R.string.option_6_hours),
                stringResource(R.string.option_12_hours),
                stringResource(R.string.option_1_day),
            ),
            selectedIndex = durationIndex,
            onSelectedIndexChange = { durationIndex = it },
        )
        AppOptionSelector(
            options = listOf(
                stringResource(R.string.option_compact),
                stringResource(R.string.option_medium),
                stringResource(R.string.option_large),
            ),
            selectedIndex = sizeIndex,
            onSelectedIndexChange = { sizeIndex = it },
            textStyle = MaterialTheme.appTypography.spendingItemTitle,
        )
    }
}
