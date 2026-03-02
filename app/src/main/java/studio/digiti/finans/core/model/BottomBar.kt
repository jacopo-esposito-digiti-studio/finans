package studio.digiti.finans.core.model


/**
 * ### BottomBar
 *
 * Represents the data model for the bottom navigation bar in the application.
 * Encapsulates the list of tabs, a central action tab, and the currently
 * selected tab index. Used by the UI layer to render and manage the state
 * of the bottom bar component.
 *
 * @property tabs List<TabItem> → the list of all available tabs displayed in the bottom bar.
 * @property centerTab TabItem → the central tab, often represented as a special action button.
 * @property index Int → the index of the currently selected tab in the tabs list.
 */

data class BottomBar(
    /* ── List of available tabs ───────────────────────────────────── */
    val tabs: List<Tab>,
    /* ── Central tab (special action button) ──────────────────────── */
    val centerTab: Tab,
    /* ── Currently selected tab index ─────────────────────────────── */
    val index: Int
)
