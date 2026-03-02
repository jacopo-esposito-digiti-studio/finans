package studio.digiti.finans.shared.ui.layout

import androidx.compose.runtime.*
import androidx.compose.ui.layout.SubcomposeLayout
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.Dp

/**
 * ### rememberMeasuredHeight
 *
 * Measures the height of a given composable at runtime and returns it as a
 * `Dp` value. The measurement is performed using `SubcomposeLayout` with
 * unconstrained height, ensuring the child content is measured accurately
 * regardless of parent layout restrictions.
 *
 * Behavior:
 * - Caches the measured height in pixels via `remember` to avoid repeated
 *   re-measurement.
 * - Converts the stored pixel value into `Dp` using the current density.
 * - The layout itself returns zero size, serving only as a measurement tool.
 *
 * @param content @Composable () -> Unit → The composable whose height
 *        should be measured.
 * @return Dp → The measured height of the provided content in density-
 *         independent pixels.
 */

@Composable
fun rememberMeasuredHeight(content: @Composable () -> Unit): Dp {
    /* ── Access current density & remember measured height in px ──────── */
    val density = LocalDensity.current
    var measuredPx by remember { mutableIntStateOf(0) }

    /* ── Use SubcomposeLayout to measure child composable ─────────────── */
    SubcomposeLayout { constraints ->
        if (measuredPx == 0) {
            /* ── Subcompose & measure content with unconstrained height ─ */
            val placeables = subcompose("measure", content).map {
                it.measure(
                    Constraints(
                        minWidth = 0,
                        minHeight = 0,
                        maxWidth = constraints.maxWidth,
                        maxHeight = Constraints.Infinity
                    )
                )
            }
            /* ── Record tallest placeable height ──────────────────────── */
            measuredPx = placeables.maxOfOrNull { it.height } ?: 0
        }
        /* ── Layout returns zero size; only used for measurement ──────── */
        layout(0, 0) {}
    }

    /* ── Convert stored px to dp with current density ─────────────────── */
    return with(density) { measuredPx.toDp() }
}
