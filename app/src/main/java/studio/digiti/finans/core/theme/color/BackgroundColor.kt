package studio.digiti.finans.core.theme.color

import androidx.compose.ui.graphics.Color

/**
 * ### BackgroundColor
 *
 * Represents the background color definition for the app’s theme system.
 * Encapsulates a single [Color] variant (light mode), allowing the theme to
 * provide consistent background styling across UI components.
 * Can be extended in the future to include additional modes (e.g., dark).
 *
 * @property light Color → background color used in light theme mode.
 */

data class BackgroundColor(
    /* ── Background color for light theme ─────────────────────────── */
    val light: Color
)

