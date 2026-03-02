package studio.digiti.finans.core.theme.color

import androidx.compose.ui.graphics.Color

/**
 * ### ColorVariant
 *
 * Represents a full set of color states for a given UI element in the theme system.
 * Provides consistent styling across interaction states such as default, hover,
 * pressed, focused, as well as supporting surface and border colors.
 * This abstraction allows UI components to adapt their visuals seamlessly based
 * on user interactions or system events.
 *
 * @property default Color → base color used in the normal state of the component.
 * @property hover Color → color displayed when the component is hovered (pointer focus).
 * @property pressed Color → color used when the component is pressed or tapped.
 * @property surface Color → background or surface color complementing the component.
 * @property border Color → color applied to the component’s border or outline.
 * @property focused Color → color used when the component is focused or receives input focus.
 */

data class ColorVariant(
    /* ── Base color in normal state ───────────────────────────────── */
    val default: Color,

    /* ── Color when component is hovered ──────────────────────────── */
    val hover: Color,

    /* ── Color when component is pressed or tapped ────────────────── */
    val pressed: Color,

    /* ── Complementary background/surface color ───────────────────── */
    val surface: Color,

    /* ── Border or outline color ──────────────────────────────────── */
    val border: Color,

    /* ── Color when component is focused ──────────────────────────── */
    val focused: Color
)


