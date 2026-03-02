package studio.digiti.finans.shared.ui.base

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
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

/**
 * ### CircularIcon
 *
 * Renders a circular background containing an icon that visually represents
 * a financial action (transfer or request). The icon is centered inside the circle,
 * tinted with the current theme, and sized for visual balance.
 *
 * @param action Entry → Determines which icon to display (e.g., upward arrow for Transfer, downward arrow for Request).
 * @param modifier Modifier → Optional modifier for controlling size, padding, or positioning of the circular icon container.
 */

@Composable
fun CircularIcon(
    action: Action,
    modifier: Modifier = Modifier
) {
    /* ── Theme colors (background & icon tint) ───────────────────────── */
    val color  = LocalFinansColor.current
    val bgColor  = color.greyScale.greys.grey30
    val iconTint = color.greyScale.greys.grey100

    /* ── Icon resource selection based on action type ────────────────── */
    val icon = when (action) {
        Transfer -> painterResource(R.drawable.ic_arrow_up_right)
        Request  -> painterResource(R.drawable.ic_arrow_down_left)
    }

    /* ── Circular container (Surface with background & tint) ─────────── */
    Surface(
        shape = CircleShape,
        color = bgColor,
        contentColor = iconTint,
        modifier = modifier.size(44.dp)
    ) {
        /* ── Box for centering the icon ──────────────────────────────── */
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            /* ── Icon rendering inside the circle ────────────────────── */
            Icon(
                painter = icon,
                contentDescription = action.name,
                tint = iconTint,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Preview(name = "Circular Icon – Transfer / Request", showBackground = false, backgroundColor = 0xFFEFEFEF)
@Composable
fun CircularIconPreview() {
    /* ── Apply FinansTheme to preview content ────────────────────────── */
    FinansTheme {
        /* ── Vertical column with padding, spacing, and centered items ─ */
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            /* ── Render circular icon for Transfer action ────────────── */
            CircularIcon(action = Transfer)

            /* ── Render circular icon for Request action ─────────────── */
            CircularIcon(action = Request)
        }
    }
}


