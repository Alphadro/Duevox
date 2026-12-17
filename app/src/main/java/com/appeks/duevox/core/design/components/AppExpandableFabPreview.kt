package com.appeks.duevox.core.design.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.appeks.duevox.R
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.AppTheme
import com.appeks.duevox.core.design.theme.ThemeMode
import com.appeks.duevox.core.design.theme.appColors

// The menu actions are samples; screens pass their own.

@Preview(name = "Light", widthDp = 360)
@Composable
private fun AppExpandableFabLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { AppExpandableFabGallery() }
}

@Preview(name = "Dark", widthDp = 360)
@Composable
private fun AppExpandableFabDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { AppExpandableFabGallery() }
}

/** Closed and open, one above the other. Interactive in an interactive preview. */
@Composable
private fun AppExpandableFabGallery() {
    var interactiveExpanded by rememberSaveable { mutableStateOf(false) }

    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppSpacing.Lg),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.Xl),
            horizontalAlignment = Alignment.End,
        ) {
            AppExpandableFab(
                expanded = false,
                onExpandedChange = {},
                items = previewItems(),
            )
            AppExpandableFab(
                expanded = true,
                onExpandedChange = {},
                items = previewItems(),
            )
            AppExpandableFab(
                expanded = interactiveExpanded,
                onExpandedChange = { interactiveExpanded = it },
                items = previewItems(),
            )
        }
    }
}

@Composable
private fun previewItems(): List<AppFabMenuItem> = listOf(
    AppFabMenuItem(
        icon = R.drawable.ic_fab_menu_mic,
        contentDescription = stringResource(R.string.home_fab_add_by_voice),
        onClick = {},
    ),
    AppFabMenuItem(
        icon = R.drawable.ic_fab_menu_add,
        contentDescription = stringResource(R.string.home_fab_add_manually),
        onClick = {},
    ),
)
