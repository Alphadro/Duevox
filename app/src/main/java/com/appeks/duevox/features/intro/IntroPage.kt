package com.appeks.duevox.features.intro

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.runtime.Immutable
import com.appeks.duevox.R

/**
 * UI model of one intro page.
 *
 * @property buttonLabel label of the main button on this page.
 * @property showRestoreBackup whether the "Restore from Google Drive Backup" item is shown
 * under the button. Only the last page shows it.
 */
@Immutable
data class IntroPage(
    @DrawableRes val image: Int,
    @StringRes val title: Int,
    @StringRes val subtitle: Int,
    @StringRes val buttonLabel: Int,
    val showRestoreBackup: Boolean = false,
)

/**
 * Content of the intro pager, in display order. The last page ends the intro.
 *
 * TODO(content): the button label of pages 1 and 2 ("Next") is an assumption; the design
 *  shows only the last page.
 */
val IntroPages: List<IntroPage> = listOf(
    IntroPage(
        image = R.drawable.img_intro_1,
        title = R.string.intro_page_1_title,
        subtitle = R.string.intro_page_1_subtitle,
        buttonLabel = R.string.button_next,
    ),
    IntroPage(
        image = R.drawable.img_intro_2,
        title = R.string.intro_page_2_title,
        subtitle = R.string.intro_page_2_subtitle,
        buttonLabel = R.string.button_next,
    ),
    IntroPage(
        image = R.drawable.img_intro_3,
        title = R.string.intro_page_3_title,
        subtitle = R.string.intro_page_3_subtitle,
        buttonLabel = R.string.intro_get_started,
        showRestoreBackup = true,
    ),
)
