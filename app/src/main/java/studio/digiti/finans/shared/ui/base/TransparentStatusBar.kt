package studio.digiti.finans.shared.ui.base

import android.app.Activity
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsControllerCompat

/**
 * ### TransparentStatusBar
 *
 * Configures the system status bar to be fully transparent, allowing the app’s content
 * to extend behind it. Also adjusts the appearance of the status bar icons (light or dark)
 * based on the provided flag. Intended for use in full-screen or immersive layouts.
 *
 * @param darkIcons Boolean → whether to display dark icons in the status bar (true)
 *                  or light icons (false), depending on the background brightness.
 */

@Composable
fun TransparentStatusBar(darkIcons: Boolean) {
    /* ── Access current view from Compose context ──────────────────── */
    val view = LocalView.current

    /* ── Perform window updates as a side effect ───────────────────── */
    SideEffect {
        val activity = view.context as? Activity ?: return@SideEffect
        val window = activity.window

        /* ── Allow drawing behind system windows (fullscreen layout) ─ */
        WindowCompat.setDecorFitsSystemWindows(window, false)

        /* ── Force transparent status bar background ───────────────── */
        @Suppress("DEPRECATION")
        window.statusBarColor = Color.Transparent.toArgb()

        /* ── Configure status bar icon appearance (light/dark) ─────── */
        WindowInsetsControllerCompat(window, window.decorView).isAppearanceLightStatusBars = darkIcons
    }
}
