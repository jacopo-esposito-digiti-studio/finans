package studio.digiti.finans.shared.util

import androidx.annotation.FontRes
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp


/**
 * ### Typography
 *
 * Utility object for building reusable text styles in Jetpack Compose.
 * Provides a method to generate a set of [TextStyle] definitions for
 * different font sizes, with adaptive letter spacing and line height.
 * This is useful for setting up a consistent typography system.
 */

object Typography {

    /**
     * ### buildTextStyles
     *
     * Builds a collection of [TextStyle] definitions for a given font resource and weight.
     * Automatically generates styles with different font sizes and adaptive letter spacing,
     * useful for setting up a typography system in Jetpack Compose.
     *
     * @param fontRes Int → resource ID of the font to be used for all generated text styles.
     * @param fontWeight FontWeight → weight applied to the generated font family.
     * @return Map<Int, TextStyle> → a mapping from font size (in sp) to the corresponding [TextStyle].
     */

    internal fun buildTextStyles(
        @FontRes fontRes: Int,
        fontWeight: FontWeight
    ): Map<Int, TextStyle> {
        /* ── Create FontFamily with given resource and weight ────────── */
        val fontFamily = FontFamily(Font(fontRes, fontWeight))

        /* ── Define supported font sizes ─────────────────────────────── */
        val sizes = listOf(10, 11, 12, 14, 16, 18, 20, 24, 28, 32, 36, 48, 60)

        /* ── Build TextStyle map for each font size ──────────────────── */
        return sizes.associateWith { size ->
            /* ── Adaptive letter spacing (smaller vs larger text) ────── */
            val letterSpacing = if (size <= 14) -(size * 0.02f).sp else -(size * 0.04f).sp

            /* ── Create TextStyle with font size, line height, spacing ─ */
            TextStyle(
                fontFamily    = fontFamily,
                fontWeight    = fontWeight,
                fontSize      = size.sp,
                lineHeight    = (size * 1.2f).sp,
                letterSpacing = letterSpacing
            )
        }
    }
}
