package studio.digiti.finans.shared.ui.control

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import studio.digiti.finans.R
import studio.digiti.finans.core.theme.FinansTheme
import studio.digiti.finans.core.theme.LocalFinansColor

/**
 * ### PlusButton
 *
 * Renders a circular button with a “plus” icon at its center.
 * The button animates its background color when pressed.
 *
 * @param onClick () -> Unit → callback invoked when the button is tapped.
 * @param modifier Modifier → optional modifier for sizing, styling, or positioning.
 */

@Composable
fun PlusButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    /* ── Palette & color definitions ─────────────────────────────── */
    val color      = LocalFinansColor.current
    val idleBg     = color.state.green.surface
    val pressedBg  = color.state.green.pressed
    val contentCol = color.greyScale.greys.grey100

    /* ── Interaction state & animated background color ───────────── */
    val interaction = remember { MutableInteractionSource() }
    val isPressed by interaction.collectIsPressedAsState()
    val bgColor by animateColorAsState(if (isPressed) pressedBg else idleBg)

    /* ── Icon resource loading (painter) ─────────────────────────── */
    val icon = painterResource(R.drawable.ic_add)

    /* ── Circular button container (Surface with click handling) ─── */
    Surface(
        shape        = CircleShape,
        color        = bgColor,
        contentColor = contentCol,
        modifier = modifier
            .size(59.dp)
            .clickable(
                interactionSource = interaction,
                indication = null,
                onClick = onClick
            )
    ) {
        /* ── Centered content inside button ───────────────────────── */
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            /* ── Icon rendering ───────────────────────────────────── */
            Icon(
                painter = icon,
                contentDescription = null,
                tint = contentCol,
                modifier = Modifier.size(32.dp)
            )
        }
    }
}

@Preview(name = "Plus Button – Default", showBackground = false, backgroundColor = 0xFFEFEFEF)
@Composable
private fun PlusButton_Preview() {
    /* ── Apply FinansTheme to preview content ─────────────────────── */
    FinansTheme {
        /* ── Render plus-shaped floating action button ────────────── */
        PlusButton(onClick = { /* no-op callback for preview */ })
    }
}

