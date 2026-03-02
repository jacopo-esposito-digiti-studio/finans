package studio.digiti.finans.shared.ui.control

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import studio.digiti.finans.R
import studio.digiti.finans.core.model.Action
import studio.digiti.finans.core.model.Action.Request
import studio.digiti.finans.core.model.Action.Transfer
import studio.digiti.finans.core.theme.FinansTheme
import studio.digiti.finans.core.theme.LocalFinansColor
import studio.digiti.finans.core.theme.LocalFinansTypography

/**
 * ### Transaction
 *
 * Renders a pill-shaped button representing a financial transaction.
 * Displays an icon and label based on the [Action] type (Transfer or Request).
 *
 * @param type Action → defines whether the transaction is a Transfer or a Request.
 * @param onClick () -> Unit → callback invoked when the component is tapped.
 * @param modifier Modifier → optional modifier for layout, styling, or positioning.
 */

@Composable
fun TransactionButton(
    type: Action,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    /* ── Palette & typography references ─────────────────────────── */
    val color = LocalFinansColor.current
    val font  = LocalFinansTypography.current

    /* ── Colors for idle, pressed, and content states ────────────── */
    val idleBg       = color.greyScale.background.light
    val pressedBg    = color.greyScale.surface.semiLight
    val contentColor = color.greyScale.greys.grey100

    /* ── Icon & label selection based on entry type ──────────────── */
    val (iconPainter, label) = when (type) {
        Transfer -> painterResource(R.drawable.ic_arrow_up_right) to "Transfer"
        Request  -> painterResource(R.drawable.ic_arrow_down_left) to "Request"
    }

    /* ── Interaction state & animated background color ───────────── */
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val bgColor by animateColorAsState(if (isPressed) pressedBg else idleBg)

    /* ── Pill-shaped button container (Surface with click handling) ─ */
    Surface(
        shape        = RoundedCornerShape(percent = 50),
        color        = bgColor,
        contentColor = contentColor,
        modifier = modifier
            .size(width = 126.dp, height = 56.dp)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            )
    ) {
        /* ── Horizontal layout for icon & label ───────────────────── */
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            /* ── Transaction icon ─────────────────────────────────── */
            Icon(
                painter = iconPainter,
                contentDescription = label,
                modifier = Modifier.size(24.dp),
                tint = contentColor
            )
            /* ── Transaction label ────────────────────────────────── */
            Text(
                text  = label,
                style = font.medium.getValue(16),
                color = contentColor
            )
        }
    }
}

@Preview(name = "Transaction Button – Transfer / Request", showBackground = true, backgroundColor = 0xFFEFEFEF)
@Composable
fun TransactionButtonPreview() {
    /* ── Apply FinansTheme to preview content ─────────────────────── */
    FinansTheme {
        /* ── Horizontal row with spacing, full width and padding ──── */
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .padding(horizontal = 24.dp, vertical = 16.dp)
        ) {
            /* ── Render transaction button for Transfer ───────────── */
            TransactionButton(
                type = Transfer,
                onClick = {}
            )

            /* ── Render transaction button for Request ────────────── */
            TransactionButton(
                type = Request,
                onClick = {}
            )
        }
    }
}
