package studio.digiti.finans.shared.ui.base

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import studio.digiti.finans.core.theme.FinansTheme
import studio.digiti.finans.core.theme.LocalFinansColor

/**
 * ### BackgroundBlur
 *
 * Renders a full-screen blurred background with a soft circular gradient accent.
 * The circle is drawn with a semi-transparent peach color and positioned
 * partially outside the canvas to create a subtle ambient effect.
 *
 * @param modifier Modifier → optional layout or styling adjustments,
 * applied to the full-size blurred canvas.
 */

@Composable
fun BackgroundBlur(modifier: Modifier = Modifier) {
    val color = LocalFinansColor.current

    /* ── Canvas with blur effect ─────────────────────────────────────── */
    Canvas(
        modifier = modifier
            .fillMaxSize()
            .blur(80.dp)
    ) {
        /* ── Circle position & radius calculation ─────────────────────── */
        val radius = 126.dp.toPx()
        val offsetX = size.width + 100f - radius
        val offsetY = 44.dp.toPx() + radius

        /* ── Circle drawing with semi-transparent peach color ─────────── */
        drawCircle(
            color = color.state.peach.default.copy(alpha = 0.25f),
            radius = radius,
            center = Offset(offsetX, offsetY)
        )
    }
}

@Preview(name = "Background Blur – Default", showBackground = true, backgroundColor = 0xFFEFEFEF)
@Composable
fun BackgroundBlurPreview() {
    /* ── Apply FinansTheme to preview content ────────────────────────── */
    FinansTheme {
        /* ── Render BackgroundBlur composable ────────────────────────── */
        BackgroundBlur()
    }
}
