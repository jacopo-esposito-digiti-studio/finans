package studio.digiti.finans.core.theme.color

/**
 * ### GreyScaleColor
 *
 * Groups the neutral greyscale-related colors for the theme system.
 * Provides a structured set including background, surface, and multiple grey shades,
 * ensuring consistency across UI components when applying neutral tones.
 *
 * @property background BackgroundColor → base background color for the theme.
 * @property surface SurfaceColor → surface color applied to cards, sheets, or elevated elements.
 * @property greys GreyColor → structured palette of greys ranging from dark to light.
 */

data class GreyScaleColor(
    /* ── Thematic background color applied across UI ──────────────── */
    val background: BackgroundColor,

    /* ── Surface color for cards, sheets, and elevated elements ───── */
    val surface: SurfaceColor,

    /* ── Full greyscale palette (darkest → lightest) ──────────────── */
    val greys: GreyColor
)

