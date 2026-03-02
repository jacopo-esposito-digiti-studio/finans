package studio.digiti.finans.core.theme.color

/**
 * ### StateColor
 *
 * Defines semantic state-based colors used throughout the theme system.
 * Each state is represented as a [ColorVariant], providing interaction states
 * (default, hover, pressed, focused, etc.) for consistency across components.
 *
 * @property green ColorVariant → semantic color for success or confirmation actions.
 * @property red ColorVariant → semantic color for errors, alerts, or destructive actions.
 * @property purple ColorVariant → semantic color for informational or accent purposes.
 * @property peach ColorVariant → semantic color for highlights, warnings, or secondary accents.
 */

data class StateColor(
    /* ── Success / confirmation color variant ─────────────────────── */
    val green: ColorVariant,

    /* ── Error / destructive color variant ────────────────────────── */
    val red: ColorVariant,

    /* ── Informational / accent color variant ─────────────────────── */
    val purple: ColorVariant,

    /* ── Warning / highlight / secondary accent color variant ─────── */
    val peach: ColorVariant
)
