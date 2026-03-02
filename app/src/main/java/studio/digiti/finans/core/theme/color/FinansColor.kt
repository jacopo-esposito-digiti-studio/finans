package studio.digiti.finans.core.theme.color

/**
 * ### FinansColor
 *
 * Centralized color palette definition for the Finans app theme.
 * Groups the primary brand colors, state-specific colors (e.g., success, error),
 * and a set of greyscale tones into a single model.
 * This abstraction allows UI components to consistently access the app’s color
 * system and maintain visual coherence across the design.
 *
 * @property primary ColorVariant → primary brand color set with multiple interaction states.
 * @property state StateColor → semantic colors representing states such as success, warning, or error.
 * @property greyScale GreyScaleColor → collection of neutral greyscale shades used for text,
 * backgrounds, and dividers.
 */

data class FinansColor(
    /* ── Primary brand colors with interaction states ─────────────── */
    val primary: ColorVariant,

    /* ── Semantic state colors (success, warning, error, etc.) ────── */
    val state: StateColor,

    /* ── Neutral greyscale shades for text, backgrounds, dividers ─── */
    val greyScale: GreyScaleColor
)
