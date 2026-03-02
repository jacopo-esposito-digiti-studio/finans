package studio.digiti.finans.app.feature.bottomBar.model.sample

import studio.digiti.finans.core.model.Tab
import studio.digiti.finans.R

/**
 * ### BottomBarModelSample
 *
 * Provides a set of predefined sample tab items and a central floating button
 * used mainly for UI previews, prototyping, or demonstration purposes.
 * This object helps to simulate a bottom navigation bar layout without requiring
 * real application data or navigation setup.
 *
 * @property tabs List<Tab> → collection of sample tab items representing the standard
 * navigation destinations such as Home, Statistic, Activity, and Card.
 * @property centralButton Tab → a sample floating tab positioned in the center
 * of the bottom bar, commonly used for quick actions like scanning.
 */

object BottomBarModelSample {
    /* ── Sample tab items used for previews or prototyping ────────── */
    val tabs = listOf(
        Tab(route = "home",     label = "Home",      icon = R.drawable.ic_home),
        Tab(route = "stats",    label = "Statistic", icon = R.drawable.ic_statistic),
        Tab(route = "activity", label = "Activity",  icon = R.drawable.ic_activity),
        Tab(route = "card",     label = "Card",      icon = R.drawable.ic_card),
    )

    /* ── Sample center (floating) tab for quick actions ───────────── */
    val centralButton = Tab(
        route = "quickAction",
        label = "Scan",
        icon = R.drawable.ic_scan
    )
}

