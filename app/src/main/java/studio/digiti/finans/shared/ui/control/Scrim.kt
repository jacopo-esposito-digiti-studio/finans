package studio.digiti.finans.shared.ui.control

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import studio.digiti.finans.core.theme.FinansTheme

/**
 * ### Scrim
 *
 * Renders a full-screen overlay (scrim) with a semi-transparent black
 * background. Commonly used behind modal sheets or dialogs to dim the
 * underlying content and indicate that the foreground element is in focus.
 *
 * The scrim captures taps across the entire screen area. When clicked,
 * it invokes the provided callback without showing a ripple effect.
 *
 * @param alpha Float → The opacity of the black overlay (0f = fully transparent, 1f = fully opaque).
 * @param onClick () -> Unit → Callback triggered when the scrim is tapped, typically used to dismiss or collapse the foreground element.
 */

@Composable
fun Scrim(
    alpha: Float,
    onClick: () -> Unit
) {
    /* ── Full-screen overlay with semi-transparent background ──────────── */
    Box(
        modifier = Modifier
            .fillMaxSize()
            /* ── Apply black color with dynamic alpha ──────────────────── */
            .background(Color.Black.copy(alpha = alpha))
            /* ── Capture click without ripple; trigger onClick ─────────── */
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null
            ) { onClick() }
    )
}

@Preview(name = "Scrim – Default", showBackground = true, backgroundColor = 0xFFEFEFEF)
@Composable
fun ScrimPreview() {
    /* ── Apply FinansTheme to preview content ──────────────────────────── */
    FinansTheme {
        /* ── Render scrim overlay with semi-transparency ───────────────── */
        Scrim(
            alpha = 0.5f,
            onClick = { /* no-op callback for preview */ }
        )
    }
}
