package studio.digiti.finans.shared.ui.base

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import studio.digiti.finans.R
import studio.digiti.finans.core.theme.FinansTheme
import studio.digiti.finans.core.theme.LocalFinansColor
import studio.digiti.finans.core.theme.LocalFinansTypography

/**
 * ### WelcomeHeader
 *
 * Renders a welcome header with a circular avatar image,
 * a fixed secondary greeting ("Welcome back,"), and a prominent user name.
 *
 * @param modifier Modifier for styling and layout.
 * @param userName The prominent user full name to display.
 * @param avatarPainter Painter for the user's avatar image.
 */

@Composable
fun WelcomeHeader(
    modifier: Modifier = Modifier,
    userName: String,
    avatarPainter: Painter
) {
    val color = LocalFinansColor.current
    val font = LocalFinansTypography.current

    /* ── Root container with horizontal alignment ──────────────────── */
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        /* ── Avatar box with circular clipping ─────────────────────── */
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape),
            contentAlignment = Alignment.Center
        ) {
            /* ── User avatar image ─────────────────────────────────── */
            Image(
                painter = avatarPainter,
                contentDescription = "Profile picture of $userName",
                modifier = Modifier.fillMaxSize()
            )
        }

        /* ── Horizontal spacing between avatar and text ────────────── */
        Spacer(Modifier.width(8.dp))

        /* ── Greeting text and user name ───────────────────────────── */
        Column {
            /* ── Static greeting text ──────────────────────────────── */
            Text(
                text = "Welcome back,",
                color = color.greyScale.surface.bar,
                style = font.regular.getValue(12),
            )

            /* ── Vertical spacing between texts ────────────────────── */
            Spacer(modifier = Modifier.height(4.dp))

            /* ── Dynamic user name text ────────────────────────────── */
            Text(
                text = userName,
                color = color.greyScale.greys.grey100,
                style = font.medium.getValue(16),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Preview(name = "Welcome Header – Default", showBackground = true, backgroundColor = 0xFFEFEFEF)
@Composable
private fun WelcomeHeaderPreview() {
    /* ── Apply FinansTheme to preview content ──────────────────────── */
    FinansTheme {
        /* ── Render welcome header with sample user data ───────────── */
        WelcomeHeader(
            userName = "Alex Johnson",
            avatarPainter = painterResource(id = R.drawable.ic_alex_johnson)
        )
    }
}

