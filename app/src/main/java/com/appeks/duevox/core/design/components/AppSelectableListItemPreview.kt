package com.appeks.duevox.core.design.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.appeks.duevox.R
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.AppTheme
import com.appeks.duevox.core.design.theme.ThemeMode
import com.appeks.duevox.core.design.theme.appColors

@Preview(name = "Light", widthDp = 390)
@Composable
private fun AppSelectableListItemLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { AppSelectableListItemGallery() }
}

@Preview(name = "Dark", widthDp = 390)
@Composable
private fun AppSelectableListItemDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { AppSelectableListItemGallery() }
}

@Composable
private fun AppSelectableListItemGallery() {
    var selected by remember { mutableIntStateOf(0) }
    val samples = listOf(
        R.string.list_sample_english to R.string.list_sample_english_name,
        R.string.list_sample_spanish to R.string.list_sample_spanish_name,
        R.string.list_sample_eur to R.string.list_sample_eur_name,
        R.string.list_sample_usd to R.string.list_sample_usd_name,
    )

    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        Column(
            modifier = Modifier
                .padding(AppSpacing.Xs)
                .selectableGroup(),
        ) {
            samples.forEachIndexed { index, (title, subtitle) ->
                AppSelectableListItem(
                    // The preview is about the row states, so every row uses one flag.
                    image = R.drawable.img_flag_us,
                    title = stringResource(title),
                    subtitle = stringResource(subtitle),
                    selected = index == selected,
                    onClick = { selected = index },
                )
            }
        }
    }
}
