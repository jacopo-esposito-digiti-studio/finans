package studio.digiti.finans.app.feature.bottomBar.model

import studio.digiti.finans.core.model.Tab

/**
 * ### BottomBarState
 *
 * Represents the UI state of the bottom bar.
 * Holds the list of available tabs, an optional center tab, and the currently selected route.
 * Provides a computed `index` to determine which tab should appear active in the UI.
 *
 * @property tabs List<TabItem> → ordered list of available tab tabs displayed in the bar.
 * @property centerTab TabItem? → optional central action tab displayed in the middle of the bar.
 * @property currentRoute String? → the currently active navigation route, used to resolve selection.
 * @property selectedIndex Int → computed index of the selected tab, defaults to 0 if not found.
 */

data class BottomBarState(
    val tabs: List<Tab> = emptyList(),
    val centerTab: Tab? = null,
    val currentRoute: String? = null
) {
    /* ── Compute selected index based on current route ─────────────── */
    val selectedIndex: Int =
        tabs.indexOfFirst { it.route == currentRoute }.let { if (it >= 0) it else 0 }
}

/**
 * ### BottomBarEvent
 *
 * Sealed interface representing user interaction events related to the bottom bar.
 * Each subtype corresponds to a specific action triggered by user input or navigation changes.
 */

sealed interface BottomBarEvent {
    /* ── Event: user tapped a tab item ────────────────────────────── */
    data class OnTabClick(val index: Int) : BottomBarEvent

    /* ── Event: user tapped the center tab ────────────────────────── */
    data object OnCentralButtonClick : BottomBarEvent

    /* ── Event: navigation route changed ──────────────────────────── */
    data class OnRouteChange(val currentRoute: String?) : BottomBarEvent
}

/**
 * ### BottomBarEffect
 *
 * Sealed interface representing one-off effects emitted by the bottom bar.
 * These are transient events consumed by the UI, such as navigation or opening a specific feature.
 *
 * @property NavigateTo.route String → destination route to navigate to.
 * @property NavigateTo.popToStart Boolean → whether to clear the back stack and pop to the start destination.
 */

sealed interface BottomBarEffect {
    /* ── Effect: navigate to a specific route ─────────────────────── */
    data class NavigateTo(val route: String, val popToStart: Boolean = true) : BottomBarEffect

    /* ── Effect: open QR code reader ──────────────────────────────── */
    data object OpenQRCodeReader : BottomBarEffect
}
