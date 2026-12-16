package com.appeks.duevox.features.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import com.appeks.duevox.core.design.components.AppSelectableListItem
import com.appeks.duevox.core.design.theme.AppSpacing

/** TODO: temporary showcase of the selectable list item (language and currency rows). */
@Composable
fun SelectableListScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(AppSpacing.Xs),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.Md),
    ) {
        SampleGroup(samples = languageSamples, spacing = AppSpacing.Xxs)
        SampleGroup(samples = currencySamples)
    }
}

/** A single-choice group; each group keeps its own selection. */
@Composable
private fun SampleGroup(
    samples: List<SelectableListSample>,
    spacing: Dp = Arrangement.Top.spacing,
) {
    var selectedIndex by rememberSaveable { mutableIntStateOf(0) }

    Column(
        modifier = Modifier.selectableGroup(),
        verticalArrangement = Arrangement.spacedBy(spacing),
    ) {
        samples.forEachIndexed { index, sample ->
            AppSelectableListItem(
                image = sample.flag,
                title = stringResource(sample.title),
                subtitle = stringResource(sample.subtitle),
                selected = index == selectedIndex,
                onClick = { selectedIndex = index },
            )
        }
    }
}
