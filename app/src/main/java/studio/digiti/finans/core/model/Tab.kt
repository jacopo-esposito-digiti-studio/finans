package studio.digiti.finans.core.model

import androidx.annotation.DrawableRes

/**
 * ### Tab
 *
 * Represents a single tab item within the bottom bar.
 * Each tab is defined by its navigation route, display label, icon resource,
 * and an optional content description for accessibility.
 *
 * @property route String → unique navigation route associated with this tab.
 * @property label String → text label displayed under the tab icon.
 * @property icon Int (@DrawableRes) → drawable resource ID representing the tab icon.
 * @property contentDescription String → accessibility description for screen readers,
 * defaults to the same value as [label].
 */

data class Tab(
    /* ── Navigation route for the tab ──────────────────────────────── */
    val route: String,

    /* ── Display label shown under the tab icon ────────────────────── */
    val label: String,

    /* ── Drawable resource ID for the tab icon ─────────────────────── */
    @DrawableRes val icon: Int,

    /* ── Accessibility description (defaults to label) ─────────────── */
    val contentDescription: String = label
)
