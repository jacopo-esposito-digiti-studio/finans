package studio.digiti.finans.shared.ui.base

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import studio.digiti.finans.core.theme.FinansTheme

/**
 * ### DragHandle
 *
 * Renders a small horizontal bar commonly used as a visual indicator for
 * draggable bottom sheets or modals. The handle is centered horizontally,
 * has a fixed size with rounded corners, and uses a subtle grey color to
 * suggest interactivity without distracting from the main content.
 *
 * This composable does not accept parameters and is typically placed at the
 * top of a modal sheet.
 */

@Composable
fun DragHandle() {
    /* ── Box representing drag handle ────────────────────────────────── */
    Box(
        modifier = Modifier
            .padding(top = 8.dp, bottom = 12.dp)
            .size(width = 24.dp, height = 4.dp)
            .clip(RoundedCornerShape(4.dp))
            .background(Color(0xFFBCBCBC))
    )
}

@Preview(name = "Drag Handle – Default", showBackground = false,  backgroundColor = 0xFFEFEFEF)
@Composable
fun DragHandlePreview() {
    /* ── Apply FinansTheme to preview content ────────────────────────── */
    FinansTheme {
        /* ── Vertical column styled as a rounded sheet container ─────── */
        Column(
            modifier = Modifier
                .fillMaxWidth()
                /* ── Apply rounded corners to the top edges ──────────── */
                .clip(
                    RoundedCornerShape(
                        topStart = 24.dp,
                        topEnd = 24.dp
                    )
                )
                /* ── Set light grey background color ─────────────────── */
                .background(Color(0xFFF5F5F5))
                /* ── Add bottom padding for spacing ──────────────────── */
                .padding(bottom = 16.dp),
            horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally
        ) {
            /* ── Render drag handle indicator ────────────────────────── */
            DragHandle()
        }
    }
}
