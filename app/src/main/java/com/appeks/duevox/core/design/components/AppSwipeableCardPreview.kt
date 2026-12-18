package com.appeks.duevox.core.design.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.appeks.duevox.R
import com.appeks.duevox.core.design.theme.AppDimensions
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.AppTheme
import com.appeks.duevox.core.design.theme.ThemeMode
import com.appeks.duevox.core.design.theme.appColors
import java.time.LocalDate

@Preview(name = "Light", widthDp = 380)
@Composable
private fun AppSwipeableCardLightPreview() {
    AppTheme(themeMode = ThemeMode.Light) { AppSwipeableCardGallery() }
}

@Preview(name = "Dark", widthDp = 380)
@Composable
private fun AppSwipeableCardDarkPreview() {
    AppTheme(themeMode = ThemeMode.Dark) { AppSwipeableCardGallery() }
}

@Composable
private fun AppSwipeableCardGallery() {
    Surface(color = MaterialTheme.appColors.backgroundPrimary) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppSpacing.Lg),
            verticalArrangement = Arrangement.spacedBy(AppDimensions.TransactionCardSpacing),
        ) {
            // The two buttons on their own, at the card height.
            Row(
                modifier = Modifier.height(AppDimensions.TransactionCardHeight),
                horizontalArrangement = Arrangement.spacedBy(AppDimensions.SwipeActionSpacing),
            ) {
                AppSwipeActionButton(
                    type = AppSwipeActionType.Pay,
                    onClick = {},
                    modifier = Modifier.fillMaxHeight(),
                )
                AppSwipeActionButton(
                    type = AppSwipeActionType.Cancel,
                    onClick = {},
                    modifier = Modifier.fillMaxHeight(),
                )
            }
            // Closed card (the resting state).
            AppSwipeableCard(actions = payAndCancelActions()) { SampleCard() }
            // Open with Pay only (Home).
            AppSwipeableCard(
                actions = payActions(),
                state = rememberAppSwipeRevealState(initiallyOpen = true),
            ) { SampleCard() }
            // Open with Cancel only.
            AppSwipeableCard(
                actions = cancelActions(),
                state = rememberAppSwipeRevealState(initiallyOpen = true),
            ) { SampleCard() }
            // Open with Pay and Cancel (Calendar).
            AppSwipeableCard(
                actions = payAndCancelActions(),
                state = rememberAppSwipeRevealState(initiallyOpen = true),
            ) { SampleCard() }
        }
    }
}

private fun cancelActions() = listOf(AppSwipeAction(AppSwipeActionType.Cancel, onClick = {}))

private fun payActions() = listOf(AppSwipeAction(AppSwipeActionType.Pay, onClick = {}))

private fun payAndCancelActions() = listOf(
    AppSwipeAction(AppSwipeActionType.Pay, onClick = {}),
    AppSwipeAction(AppSwipeActionType.Cancel, onClick = {}),
)

// The logo is the drawable img_logo_google_one; screens pass their own.
@Composable
private fun SampleCard() {
    AppTransactionCard(
        title = stringResource(R.string.transaction_sample_google_one),
        amount = "$15.99",
        leading = AppTransactionLeading.Image(R.drawable.img_logo_google_one),
        date = LocalDate.of(2026, 6, 15),
        tag = {
            AppTag(
                text = stringResource(R.string.tag_due_soon),
                tone = AppTagTone.Warning,
                size = AppTagSize.Large,
                icon = R.drawable.ic_tag_clock,
            )
        },
        onClick = {},
    )
}
