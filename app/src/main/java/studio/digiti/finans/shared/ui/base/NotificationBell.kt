package studio.digiti.finans.shared.ui.base

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import studio.digiti.finans.R
import studio.digiti.finans.core.theme.FinansTheme
import studio.digiti.finans.core.theme.LocalFinansColor

/**
 * ### NotificationBell
 *
 * Renders a circular notification bell with an optional red badge.
 *
 * @param hasNotification Whether to show the red badge.
 * @param onClick Callback triggered when the bell is tapped.
 * @param modifier Modifier for styling and layout.
 */

@Composable
fun NotificationBell(
    hasNotification: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val color = LocalFinansColor.current

    /* ── Root circular container with background, border & click ─────── */
    Box(
        modifier = modifier
            .size(40.dp)
            .clip(CircleShape)
            .background(color.greyScale.background.light.copy(alpha = 0.35f))
            .border(
                width = 1.dp,
                color = color.greyScale.background.light,
                shape = CircleShape
            )
            .clickable(onClick = onClick)
            .testTag("NotificationBell"),
        contentAlignment = Alignment.Center
    ) {
        /* ── Bell icon ───────────────────────────────────────────────── */
        Icon(
            imageVector = ImageVector.vectorResource(id = R.drawable.ic_bell),
            contentDescription = "Notifications",
            tint = color.greyScale.greys.grey100,
            modifier = Modifier.size(24.dp)
        )

        /* ── Conditional red badge when notifications exist ──────────── */
        if (hasNotification) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .align(Alignment.TopStart)
                    .offset(x = (22).dp, y = 8.dp)
                    .clip(CircleShape)
                    .background(color.state.red.default)
                    .testTag("NotificationBadge")
            )
        }
    }
}

@Preview(name = "Notification Bell – No Notifications / With Notifications", showBackground = true, backgroundColor = 0xFFEFEFEF)
@Composable
private fun NotificationBellPreview() {
    /* ── Apply FinansTheme to preview content ────────────────────────── */
    FinansTheme {
        /* ── Horizontal row with padding, spacing, and centered items ── */
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(32.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            /* ── Render notification bell without active notifications ─ */
            NotificationBell(
                hasNotification = false,
                onClick = {}
            )

            /* ── Render notification bell with active notifications ──── */
            NotificationBell(
                hasNotification = true,
                onClick = {}
            )
        }
    }
}


