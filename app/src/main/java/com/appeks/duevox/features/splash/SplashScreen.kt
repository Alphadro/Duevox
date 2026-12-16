package com.appeks.duevox.features.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.appeks.duevox.R
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.appColors
import kotlinx.coroutines.delay

/** How long the splash screen stays visible before `onFinished` is called. */
private const val SplashDurationMillis = 1500L

/** Width of the app logo as a share of the screen width. */
private const val AppLogoWidthFraction = 0.3f

// Width of the company logo at the bottom of the screen; used only here.
private val CompanyLogoWidth = 50.dp

private val CompanyLogoBottomPadding = AppSpacing.Xxl

@Composable
fun SplashScreen(
    onFinished: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val currentOnFinished by rememberUpdatedState(onFinished)
    LaunchedEffect(Unit) {
        delay(SplashDurationMillis)
        currentOnFinished()
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.appColors.backgroundPrimary),
    ) {
        Image(
            painter = painterResource(R.drawable.img_logo_app),
            contentDescription = stringResource(R.string.app_name),
            contentScale = ContentScale.FillWidth,
            modifier = Modifier
                .align(Alignment.Center)
                .fillMaxWidth(AppLogoWidthFraction),
        )
        Image(
            painter = painterResource(R.drawable.img_logo_sp),
            contentDescription = null,
            contentScale = ContentScale.FillWidth,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = CompanyLogoBottomPadding)
                .width(CompanyLogoWidth),
        )
    }
}
