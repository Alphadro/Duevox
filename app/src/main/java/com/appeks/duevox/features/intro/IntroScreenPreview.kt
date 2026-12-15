package com.appeks.duevox.features.intro

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.appeks.duevox.core.design.theme.AppTheme
import com.appeks.duevox.core.design.theme.ThemeMode

@Preview(name = "Light - last page", widthDp = 393, heightDp = 852)
@Composable
private fun IntroScreenLastPageLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { IntroScreenPreviewContent(initialPage = 2) }
}

@Preview(name = "Dark - last page", widthDp = 393, heightDp = 852)
@Composable
private fun IntroScreenLastPageDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { IntroScreenPreviewContent(initialPage = 2) }
}

@Preview(name = "Light - first page", widthDp = 393, heightDp = 852)
@Composable
private fun IntroScreenFirstPageLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { IntroScreenPreviewContent(initialPage = 0) }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun IntroScreenPreviewContent(initialPage: Int) {
    IntroScreen(
        onFinished = {},
        onRestoreBackup = {},
        pagerState = rememberPagerState(initialPage = initialPage) { IntroPages.size },
    )
}
