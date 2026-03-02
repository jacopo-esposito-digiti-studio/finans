package studio.digiti.finans.core.theme.typography

import androidx.compose.ui.text.TextStyle

/**
 * ### FinansTypography
 *
 * Centralized typography configuration for the Finans design system.
 * This class provides a structured way to access text styles grouped by weight,
 * ensuring consistency across the UI and simplifying style reuse.
 *
 * @property bold Map<Int, TextStyle> → collection of bold text styles keyed by font size (e.g., 12, 14, 16 sp).
 * @property semibold Map<Int, TextStyle> → collection of semi-bold text styles keyed by font size.
 * @property medium Map<Int, TextStyle> → collection of medium-weight text styles keyed by font size.
 * @property regular Map<Int, TextStyle> → collection of regular text styles keyed by font size.
 * @property light Map<Int, TextStyle> → collection of light-weight text styles keyed by font size.
 */

data class FinansTypography(
    /* ── Bold text styles by font size (e.g., 12, 14, 16 sp) ───────── */
    val bold: Map<Int, TextStyle>,

    /* ── SemiBold text styles by font size ─────────────────────────── */
    val semibold: Map<Int, TextStyle>,

    /* ── Medium text styles by font size ───────────────────────────── */
    val medium: Map<Int, TextStyle>,

    /* ── Regular text styles by font size ──────────────────────────── */
    val regular: Map<Int, TextStyle>,

    /* ── Light text styles by font size ────────────────────────────── */
    val light: Map<Int, TextStyle>
)
