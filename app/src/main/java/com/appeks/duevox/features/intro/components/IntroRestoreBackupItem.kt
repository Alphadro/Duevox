package com.appeks.duevox.features.intro.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.appeks.duevox.R
import com.appeks.duevox.core.design.theme.AppSpacing
import com.appeks.duevox.core.design.theme.appColors
import com.appeks.duevox.core.design.theme.appTypography

// Measured from the reference image of the last intro page; used only here.
private val DriveLogoSize = 26.dp

/**
 * "Restore from Google Drive Backup": the Drive logo followed by a `buttonLabel` text in
 * `contentPrimary`. Shown under the main button of the last intro page.
 *
 * The logo keeps its own colors (it is not tinted) and is decorative, because the text next
 * to it carries the meaning. The touch target is at least 48dp tall.
 */
@Composable
fun IntroRestoreBackupItem(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .minimumInteractiveComponentSize()
            .clickable(role = Role.Button, onClick = onClick),
        horizontalArrangement = Arrangement.spacedBy(AppSpacing.Xs),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Image(
            painter = painterResource(R.drawable.img_logo_google_drive),
            contentDescription = null,
            modifier = Modifier.size(DriveLogoSize),
        )
        Text(
            text = stringResource(R.string.intro_restore_backup),
            style = MaterialTheme.appTypography.buttonLabel,
            color = MaterialTheme.appColors.contentPrimary,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f, fill = false),
        )
    }
}
