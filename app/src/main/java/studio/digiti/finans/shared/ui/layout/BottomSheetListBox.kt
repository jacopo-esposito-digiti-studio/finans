package studio.digiti.finans.shared.ui.layout

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import studio.digiti.finans.core.model.Entry
import studio.digiti.finans.core.model.sample.Account
import studio.digiti.finans.core.theme.FinansTheme
import studio.digiti.finans.core.theme.LocalFinansColor
import studio.digiti.finans.core.theme.LocalFinansTypography
import studio.digiti.finans.core.theme.color.FinansColor
import studio.digiti.finans.core.theme.typography.FinansTypography
import studio.digiti.finans.shared.ui.control.BottomSheetHeader

/**
 * ### BottomSheetListBox
 *
 * Renders the content area of a bottom sheet, including a header and a
 * vertically scrollable list of animated transaction entries. The height
 * of the box is dynamically constrained between a minimum (based on peek
 * height plus headroom) and a maximum allowed sheet height.
 *
 * Layout:
 * - **Header**: Displays the section title and a "View All" action.
 * - **LazyColumn**: Lists transaction entries with animated appearance,
 *   using stable keys for smooth list handling.
 * - **Spacer**: Adds bottom padding at the end of the list.
 *
 * @param dynamicPeek Dp → Calculated peek height of the bottom sheet,
 *        used to define the minimum visible height.
 * @param minHeadroom Dp → Extra vertical space to keep visible above
 *        the sheet when expanded.
 * @param maxSheetHeight Dp → Maximum height the sheet can occupy.
 * @param items List<Entry> → List of transaction entries displayed in
 *        the scrollable area.
 * @param color FinansColor → Theme color palette applied to the header
 *        and list content.
 * @param font FinansTypography → Typography set applied to header and
 *        list tabs.
 * @param onViewAllClick () -> Unit → Callback triggered when the
 *        "View All" action in the header is tapped.
 */

@Composable
fun BottomSheetListBox(
    dynamicPeek: Dp,
    minHeadroom: Dp,
    maxSheetHeight: Dp,
    items: List<Entry>,
    color: FinansColor,
    font: FinansTypography,
    onViewAllClick: () -> Unit
) {
    /* ── Constrain box height between dynamicPeek+minHeadroom and max ──── */
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(
                min = (dynamicPeek + minHeadroom).coerceAtMost(maxSheetHeight),
                max = maxSheetHeight
            )
    ) {
        /* ── Vertical scrollable list with spacing & padding ───────────── */
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding(),
            contentPadding = PaddingValues(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            /* ── Header with title & action ────────────────────────────── */
            item {
                BottomSheetHeader(
                    onViewAllClick = onViewAllClick,
                    color = color,
                    font = font
                )
            }

            /* ── Animated entry rows with stable keys ──────────────────── */
            itemsIndexed(
                items = items,
                key = { _, entry -> entry.key() }
            ) { index, entry ->
                EntryRowWithAnimatedVisibility(index = index, entry = entry)
            }

            /* ── Bottom spacer ─────────────────────────────────────────── */
            item { Spacer(Modifier.height(8.dp)) }
        }
    }
}

@Preview(name = "Bottom Sheet List Box – Default", showBackground = true, backgroundColor = 0xFFEFEFEF)
@Composable
fun BottomSheetListBoxPreview() {
    /* ── Apply FinansTheme to preview content ──────────────────────────── */
    FinansTheme {
        /* ── Render BottomSheetListBox with sample Account entries ─────── */
        BottomSheetListBox(
            dynamicPeek = 120.dp,
            minHeadroom = 24.dp,
            maxSheetHeight = 480.dp,
            items = Account.entries,
            color = LocalFinansColor.current,
            font = LocalFinansTypography.current,
            onViewAllClick = { /* no-op callback for preview */ }
        )
    }
}
