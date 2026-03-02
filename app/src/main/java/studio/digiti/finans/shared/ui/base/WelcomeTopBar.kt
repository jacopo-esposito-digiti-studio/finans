package studio.digiti.finans.shared.ui.base

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import studio.digiti.finans.R
import studio.digiti.finans.core.theme.FinansTheme

/**
 * ### WelcomeTopBar
 *
 * Displays a top bar with a welcome header and a notification bell, aligned horizontally with space between.
 * The row fills the available width and centers its content vertically.
 *
 * @param userName The user's display name shown in the header.
 * @param avatarPainter Painter used to render the user's avatar image.
 * @param hasNotification Whether to show the notification badge on the bell.
 * @param onBellClick Callback invoked when the bell is tapped.
 * @param modifier Modifier for styling and layout.
 */

@Composable
fun WelcomeTopBar(
    userName: String,
    avatarPainter: Painter,
    hasNotification: Boolean,
    onBellClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    /* ── Container row: full width, spaced elements, centered vertically ──── */
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        /* ── Left side: welcome header with user name and avatar ──────────── */
        WelcomeHeader(
            userName = userName,
            avatarPainter = avatarPainter
        )

        /* ── Right side: notification bell with optional badge ────────────── */
        NotificationBell(
            hasNotification = hasNotification,
            onClick = onBellClick
        )
    }
}

@Preview(name = "Welcome Top Bar – With Notifications / Without Notifications", showBackground = true, backgroundColor = 0xFFEFEFEF)
@Composable
private fun WelcomeTopBarPreview() {
    /* ── Apply FinansTheme to preview content ─────────────────────────────── */
    FinansTheme {
        /* ── Vertical column with padding, spacing, and start alignment ───── */
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp),
            horizontalAlignment = Alignment.Start
        ) {
            /* ── Render WelcomeTopBar with active notifications ───────────── */
            WelcomeTopBar(
                userName = "Alex Johnson",
                avatarPainter = painterResource(id = R.drawable.ic_alex_johnson),
                hasNotification = true,
                onBellClick = { /* no-op callback for preview */ }
            )

            /* ── Render WelcomeTopBar without notifications ───────────────── */
            WelcomeTopBar(
                userName = "Alex Johnson",
                avatarPainter = painterResource(id = R.drawable.ic_alex_johnson),
                hasNotification = false,
                onBellClick = { /* no-op callback for preview */ }
            )
        }
    }
}
