package studio.digiti.finans.shared.ui.layout

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import studio.digiti.finans.core.model.sample.Account
import studio.digiti.finans.core.theme.FinansTheme
import studio.digiti.finans.shared.ui.display.Card

/**
 * ### HorizontalList
 *
 * Renders a horizontally scrollable list with equal spacing between tabs.
 * Useful for displaying collections like cards, chips, or preview tabs in a row.
 *
 * @param items List<T> → the data source of the list; each element is rendered by [content].
 * @param modifier Modifier → optional modifier for styling, sizing, or positioning of the list.
 * @param content @Composable (T) -> Unit → composable lambda that defines how each item is rendered.
 */

@Composable
fun <T> HorizontalScrollableList(
    items: List<T>,
    modifier: Modifier = Modifier,
    content: @Composable (T) -> Unit
) {
    /* ── LazyRow container with horizontal spacing ─────────────────── */
    LazyRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(horizontal = 24.dp)
    ) {
        /* ── Rendering each item using itemContent lambda ──────────── */
        items(items) { item ->
            content(item)
        }
    }
}

@Preview(name = "Horizontal Scrollable List – Default", showBackground = true, backgroundColor = 0xFFEFEFEF)
@Composable
fun HorizontalScrollableListPreview() {
    /* ── Apply FinansTheme to preview content ──────────────────────── */
    FinansTheme {
        /* ── Render horizontal scrollable list of Account cards ────── */
        HorizontalScrollableList(
            items = Account.cards
        ) { data ->
            /* ── Render each card item inside the list ─────────────── */
            Card(data)
        }
    }
}
