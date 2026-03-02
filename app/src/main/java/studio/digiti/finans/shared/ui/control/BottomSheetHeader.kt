package studio.digiti.finans.shared.ui.control

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import studio.digiti.finans.core.theme.FinansTheme
import studio.digiti.finans.core.theme.LocalFinansColor
import studio.digiti.finans.core.theme.LocalFinansTypography
import studio.digiti.finans.core.theme.color.FinansColor
import studio.digiti.finans.core.theme.typography.FinansTypography

/**
 * ### BottomSheetHeader
 *
 * Renders the header section of a bottom sheet, including a main title,
 * a "View All" action, and a subheader label. The header provides context
 * for the sheet content (e.g., transactions) and offers a quick way for
 * the user to expand or navigate to the full view.
 *
 * Layout:
 * - A row with a section title ("Transaction") on the left and a clickable
 *   "View All" action on the right, aligned at the bottom.
 * - A secondary label ("TODAY") displayed below the row as a subheader.
 *
 * @param onViewAllClick () -> Unit → Callback invoked when the "View All" action is tapped.
 *        action is tapped.
 * @param color FinansColor → Theme color palette used for text styling.
 * @param font FinansTypography → Typography set providing font weights
 *        and sizes for the header and subheader.
 */

@Composable
fun BottomSheetHeader(
    onViewAllClick: () -> Unit,
    color: FinansColor,
    font: FinansTypography
) {
    /* ── Vertical stack with spacing ───────────────────────────────────── */
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        /* ── Row with title and action aligned bottom ──────────────────── */
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = androidx.compose.ui.Alignment.Bottom
        ) {
            /* ── Section title ─────────────────────────────────────────── */
            Text(
                text = "Transaction",
                style = font.medium.getValue(24),
                color = color.greyScale.greys.grey100
            )
            /* ── "View All" clickable action ───────────────────────────── */
            Text(
                text = "View All",
                style = font.medium.getValue(14),
                color = color.greyScale.surface.bar,
                modifier = Modifier.clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null
                ) { onViewAllClick() }
            )
        }
        /* ── Subheader label ───────────────────────────────────────────── */
        Text(
            text = "TODAY",
            style = font.bold.getValue(10),
            color = color.greyScale.surface.bar
        )
    }
}

@Preview(name = "Bottom Sheet Header – Default", showBackground = true, backgroundColor = 0xFFEFEFEF)
@Composable
fun BottomSheetHeaderPreview() {
    /* ── Apply FinansTheme to preview content ──────────────────────────── */
    FinansTheme {
        /* ── Render BottomSheetHeader with theme color & typography ────── */
        BottomSheetHeader(
            onViewAllClick = {},
            color = LocalFinansColor.current,
            font = LocalFinansTypography.current
        )
    }
}
