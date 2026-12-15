package com.appeks.duevox.features.intro

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.animateScrollBy
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerDefaults
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.util.lerp
import com.appeks.duevox.R
import com.appeks.duevox.core.design.components.AppActionChip
import com.appeks.duevox.core.design.components.AppButton
import com.appeks.duevox.core.design.components.AppLogo
import com.appeks.duevox.core.design.components.AppPageIndicator
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.features.intro.components.IntroPageContent
import com.appeks.duevox.features.intro.components.IntroRestoreBackupItem
import kotlinx.coroutines.launch
import kotlin.math.absoluteValue
import kotlin.math.max

// Motion values of the intro, used only here.
/** Duration of the scroll to the next page when the main button is tapped. */
private const val NextPageScrollMillis = 700

/** Look of a page that is a full page away from the center: faded and slightly smaller. */
private const val InactivePageAlpha = 0.3f
private const val InactivePageScale = 0.92f

/**
 * The intro: a fixed header (logo and Skip), the swipeable pages ([IntroPages]) with the page
 * indicator right under their text, and the main button at the bottom of the screen (with
 * the restore item under it on the last page).
 *
 * The main button goes to the next page, and on the last page it finishes the intro. Skip
 * finishes it from any page. The main button scrolls to the next page slowly and softly, and
 * pages fade and shrink a little while they leave the center. The button sits near the bottom
 * on the first pages and slides up when the restore item appears under it on the last page. The screen has no navigation knowledge: the caller decides what
 * [onFinished] does.
 *
 * Header, pages and indicator are grouped at the top; the free space of tall screens is the gap
 * above the button. On short screens or with large fonts that group scrolls (the scrolling is
 * off while everything fits, so it never competes with the horizontal swipe) and the button
 * stays in place.
 *
 * It paints its own background and keeps clear of the camera cutout, so it can be shown
 * outside the app scaffold, like the splash screen.
 *
 * @param pagerState hoisted so previews and tests can start on any page.
 * @param onRestoreBackup TODO: the restore flow is outside the current UI scope.
 */
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun IntroScreen(
    onFinished: () -> Unit,
    onRestoreBackup: () -> Unit,
    modifier: Modifier = Modifier,
    pagerState: PagerState = rememberPagerState { IntroPages.size },
) {
    val scope = rememberCoroutineScope()
    val currentPage = pagerState.currentPage
    val page = IntroPages[currentPage]
    val isLastPage = currentPage == IntroPages.lastIndex

    // Pages have texts of different lengths. Every page is measured and the pager keeps the
    // height of the tallest one, so the indicator does not move while swiping.
    val density = LocalDensity.current
    var tallestPageHeightPx by remember { mutableIntStateOf(0) }
    var pageWidthPx by remember { mutableIntStateOf(0) }
    val scrollState = rememberScrollState()
    // The first pages have no item under the button, so it is a little higher there.
    val footerBottomPadding by animateDpAsState(
        targetValue = if (page.showRestoreBackup) AppSpacing.Md else AppSpacing.Md + AppSpacing.Sm,
        label = "introFooterBottomPadding",
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.appColors.backgroundPrimary)
            .windowInsetsPadding(WindowInsets.displayCutout),
    ) {
        IntroHeader(
            onSkip = onFinished,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = AppSpacing.Lg)
                .padding(top = AppSpacing.Xs),
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(scrollState, enabled = scrollState.maxValue > 0),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Spacer(modifier = Modifier.height(AppSpacing.Xxl))
            HorizontalPager(
                state = pagerState,
                beyondBoundsPageCount = IntroPages.size,
                // A softer, non-bouncy settle than the default snap.
                flingBehavior = PagerDefaults.flingBehavior(
                    state = pagerState,
                    snapAnimationSpec = spring(
                        dampingRatio = Spring.DampingRatioNoBouncy,
                        stiffness = Spring.StiffnessLow,
                    ),
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = with(density) { tallestPageHeightPx.toDp() }),
            ) { index ->
                IntroPageContent(
                    page = IntroPages[index],
                    modifier = Modifier
                        .fillMaxWidth()
                        .graphicsLayer {
                            // 0 on the centered page, 1 when a full page away.
                            val distance = ((pagerState.currentPage - index) +
                                pagerState.currentPageOffsetFraction).absoluteValue
                                .coerceIn(0f, 1f)
                            val scale = lerp(1f, InactivePageScale, distance)
                            alpha = lerp(1f, InactivePageAlpha, distance)
                            scaleX = scale
                            scaleY = scale
                        }
                        .onSizeChanged {
                            tallestPageHeightPx = max(tallestPageHeightPx, it.height)
                            pageWidthPx = it.width
                        },
                )
            }
            Spacer(modifier = Modifier.height(AppSpacing.Md))
            AppPageIndicator(
                pageCount = IntroPages.size,
                currentPage = currentPage,
            )
            // Smallest gap above the button; tall screens add more.
            Spacer(modifier = Modifier.height(AppSpacing.Xl))
        }
        IntroFooter(
            page = page,
            onButtonClick = {
                if (isLastPage) {
                    onFinished()
                } else {
                    scope.launch {
                        // Scroll by the distance to the next page with a long ease-in-out,
                        // instead of the default quick spring.
                        pagerState.animateScrollBy(
                            value = pageWidthPx * (1f - pagerState.currentPageOffsetFraction),
                            animationSpec = tween(
                                durationMillis = NextPageScrollMillis,
                                easing = FastOutSlowInEasing,
                            ),
                        )
                    }
                }
            },
            onRestoreBackup = onRestoreBackup,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = AppSpacing.Lg)
                .padding(bottom = footerBottomPadding),
        )
    }
}

@Composable
private fun IntroHeader(
    onSkip: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        AppLogo()
        AppActionChip(
            text = stringResource(R.string.chip_skip),
            onClick = onSkip,
        )
    }
}

@Composable
private fun IntroFooter(
    page: IntroPage,
    onButtonClick: () -> Unit,
    onRestoreBackup: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        AppButton(
            text = stringResource(page.buttonLabel),
            onClick = onButtonClick,
            trailingIcon = R.drawable.ic_next_arrow,
            modifier = Modifier.fillMaxWidth(),
        )
        // Only the last page has the item. It expands under the button, which slides up with it.
        AnimatedVisibility(visible = page.showRestoreBackup) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Spacer(modifier = Modifier.height(AppSpacing.Xs))
                IntroRestoreBackupItem(onClick = onRestoreBackup)
            }
        }
    }
}
