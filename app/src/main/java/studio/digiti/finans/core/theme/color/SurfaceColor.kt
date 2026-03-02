package studio.digiti.finans.core.theme.color

import androidx.compose.ui.graphics.Color

/**
 * ### SurfaceColor
 *
 * Defines surface-related colors in the theme system.
 * Surfaces are backgrounds for elevated UI elements such as cards, sheets, or navigation bars.
 * This model groups different tonal variations of surfaces to ensure consistent application.
 *
 * @property semiLight Color → lighter surface tone, typically used for cards or elevated backgrounds.
 * @property bar Color → specific surface tone used for navigation or tool bars.
 */

data class SurfaceColor(
    /* ── Lighter surface tone for cards and elevated elements ─────── */
    val semiLight: Color,

    /* ── Surface tone applied to navigation / tool bars ───────────── */
    val bar: Color
)
