package com.appeks.duevox.features.intro.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography
import com.appeks.duevox.features.intro.IntroPage

/**
 * The part of an intro page that swipes: the illustration, the title and the subtitle.
 *
 * The illustration is as wide as the page and keeps its own aspect ratio; the title sits right
 * under it and the subtitle right under the title. The title has extra side padding, so it
 * is narrower than the subtitle. The height follows the content, so the
 * caller decides what happens with the space below. Both texts are centered in `contentPrimary`.
 *
 * The illustration is decorative: the title and subtitle carry the meaning for screen readers.
 */
@Composable
fun IntroPageContent(
    page: IntroPage,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.appColors
    val typography = MaterialTheme.appTypography

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Image(
            painter = painterResource(page.image),
            contentDescription = null,
            contentScale = ContentScale.FillWidth,
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(modifier = Modifier.height(AppSpacing.Xs))
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = AppSpacing.Lg),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(AppSpacing.Sm),
        ) {
            Text(
                text = stringResource(page.title),
                style = typography.introTitle,
                color = colors.contentPrimary,
                textAlign = TextAlign.Center,
                // Extra side padding keeps the title narrower and tighter than the subtitle.
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = AppSpacing.Md),
            )
            Text(
                text = stringResource(page.subtitle),
                style = typography.introSubtitle,
                color = colors.contentPrimary,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}
