package studio.digiti.finans.core.theme.color

import androidx.compose.ui.graphics.Color

/**
 * ### GreyColor
 *
 * Represents a structured greyscale palette for the app’s theme system.
 * Provides multiple shades of grey, ranging from darkest (100) to lightest (20),
 * used for text, surfaces, borders, and other neutral UI elements.
 * This abstraction ensures consistent application of greyscale tones across
 * the design system.
 *
 * @property grey100 Color → darkest grey tone, typically used for high-contrast text or emphasis.
 * @property grey90 Color → very dark grey, suitable for body text or prominent UI elements.
 * @property grey80 Color → dark grey tone for secondary text or emphasized borders.
 * @property grey70 Color → medium-dark grey for icons, dividers, or inactive states.
 * @property grey60 Color → mid-grey used for neutral surfaces and less prominent elements.
 * @property grey50 Color → medium-light grey, often applied to backgrounds or disabled states.
 * @property grey40 Color → light grey shade for subtle surfaces and highlights.
 * @property grey30 Color → very light grey, often used for backgrounds or low-contrast areas.
 * @property grey20 Color → lightest grey tone in the scale, close to white, used for background surfaces.
 */

data class GreyColor(
    /* ── Darkest grey (high-contrast text, emphasis) ───────────────── */
    val grey100: Color,

    /* ── Very dark grey (body text, prominent UI elements) ─────────── */
    val grey90: Color,

    /* ── Dark grey (secondary text, emphasized borders) ────────────── */
    val grey80: Color,

    /* ── Medium-dark grey (icons, dividers, inactive states) ───────── */
    val grey70: Color,

    /* ── Mid grey (neutral surfaces, less prominent elements) ──────── */
    val grey60: Color,

    /* ── Medium-light grey (backgrounds, disabled states) ──────────── */
    val grey50: Color,

    /* ── Light grey (subtle surfaces, highlights) ──────────────────── */
    val grey40: Color,

    /* ── Very light grey (backgrounds, low-contrast areas) ─────────── */
    val grey30: Color,

    /* ── Lightest grey (close to white, background surfaces) ───────── */
    val grey20: Color
)
