package com.appeks.duevox.features.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.appeks.duevox.R
import com.appeks.duevox.core.design.components.AppSearchField
import com.appeks.duevox.core.design.theme.AppSpacing

/** TODO: temporary showcase of the search field (the sample of the design reference). */
@Composable
fun SearchFieldScreen(modifier: Modifier = Modifier) {
    var query by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(AppSpacing.Lg),
    ) {
        AppSearchField(
            value = query,
            onValueChange = { query = it },
            hint = stringResource(R.string.search_hint_currency),
        )
    }
}
