package studio.digiti.finans.app.feature.bottomBar.viewModel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import studio.digiti.finans.R
import studio.digiti.finans.app.feature.bottomBar.model.BottomBarEffect
import studio.digiti.finans.app.feature.bottomBar.model.BottomBarEvent
import studio.digiti.finans.app.feature.bottomBar.model.BottomBarState
import studio.digiti.finans.core.model.Tab

/**
 * ### BottomBarViewModel
 *
 * Manages the bottom bar state and navigation orchestration for the app.
 * Holds the static list of tabs and the center action, exposes the current route via a `StateFlow`,
 * and emits one-off navigation/effect signals via a `SharedFlow`. The current route is persisted
 * across process death using `SavedStateHandle`. Intended to be collected by the Tab Bar UI and
 * the navigation layer (e.g., `NavHost`) to drive screen changes.
 *
 * @property savedStateHandle SavedStateHandle → Process-safe key–value store used to persist the current route.
 * @property ui StateFlow<BottomBarState> → Read-only stream exposing tabs, center tab, and the currently selected route.
 * @property effects SharedFlow<BottomBarEffect> → One-off navigation/action effects to be collected by the UI layer.
 * @property tabs List<Tab> → Static configuration of bottom bar tabs (Home, Statistic, Activity, Card).
 * @property centerTab Tab → Configuration for the floating center action tab (Scan).
 * @property initialRoute String? → Default route used when initializing the UI state (defaults to `"home"`).
 */

class BottomBarViewModel(
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {

    /* ── Constants for state key and default route ─────────────────── */
    companion object {
        private const val BOTTOM_BAR_CURRENT_ROUTE = "bottom_bar_current_route"
        private const val HOME = "home"
    }

    /* ── Static tab items configuration ────────────────────────────── */
    private val tabs = listOf(
        Tab(route = "home",     label = "Home",      icon = R.drawable.ic_home),
        Tab(route = "stats",    label = "Statistic", icon = R.drawable.ic_statistic),
        Tab(route = "activity", label = "Activity",  icon = R.drawable.ic_activity),
        Tab(route = "card",     label = "Card",      icon = R.drawable.ic_card),
    )

    /* ── Center (floating) tab configuration ───────────────────────── */
    private val centerTab = Tab(
        route = "scan", label = "Scan", icon = R.drawable.ic_scan
    )

    /* ── Initial route selection (default) ─────────────────────────── */
    private val initialRoute: String? = HOME

    /* ── UI state: tabs, center tab, and current route ─────────────── */
    private val _ui = MutableStateFlow(
        BottomBarState(
            tabs = tabs,
            centerTab = centerTab,
            currentRoute = initialRoute
        )
    )
    val ui: StateFlow<BottomBarState> = _ui.asStateFlow()

    /* ── Effects stream for one-off navigation/actions ─────────────── */
    private val _effects = MutableSharedFlow<BottomBarEffect>(extraBufferCapacity = 1)
    val effects: SharedFlow<BottomBarEffect> = _effects.asSharedFlow()

    /* ── Public event dispatcher (routing taps & route changes) ────── */
    fun onEvent(event: BottomBarEvent) {
        when (event) {
            /* ── Tab item click → select by index ──────────────────── */
            is BottomBarEvent.OnTabClick -> onTabSelected(event.index)

            /* ── Center tab click (placeholder: no-op) ─────────────── */
            BottomBarEvent.OnCentralButtonClick  -> { }

            /* ── External route change → navigate & persist HOME ───── */
            is BottomBarEvent.OnRouteChange  -> {
                emit(BottomBarEffect.NavigateTo(HOME))
                setCurrentRoute(HOME)
            }
        }
    }

    /* ── Handle tab selection by index: update route & navigate ────── */
    private fun onTabSelected(index: Int) {
        val clicked = _ui.value.tabs.getOrNull(index) ?: return
        setCurrentRoute(clicked.route)
        emit(BottomBarEffect.NavigateTo("home"))
    }

    /* ── Persist current route and update UI state atomically ──────── */
    private fun setCurrentRoute(route: String?) {
        savedStateHandle[BOTTOM_BAR_CURRENT_ROUTE] = route
        _ui.update { it.copy(currentRoute = route) }
    }

    /* ── Emit a one-off effect within ViewModel scope ──────────────── */
    private fun emit(effect: BottomBarEffect) = viewModelScope.launch {
        _effects.emit(effect)
    }
}
