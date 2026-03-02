package studio.digiti.finans.core.model

/**
 * ### Route
 *
 * Sealed interface that defines all possible navigation routes within the app.
 * Each route is represented by a unique string identifier and is used for
 * managing navigation between different screens in the application.
 *
 * @property route String → unique string identifier assigned to each route.
 */

sealed interface Route {
    /* ── Unique string identifier for each route ──────────────────── */
    val route: String

    /* ── Home screen route ────────────────────────────────────────── */
    data object Home     : Route { override val route = "home" }

    /* ── Stats screen route ───────────────────────────────────────── */
    data object Stats    : Route { override val route = "stats" }

    /* ── Activity screen route ────────────────────────────────────── */
    data object Activity : Route { override val route = "activity" }

    /* ── Card screen route ────────────────────────────────────────── */
    data object Card     : Route { override val route = "card" }

    /* ── QR code scan route ───────────────────────────────────────── */
    data object Scan     : Route { override val route = "scan" }
}
