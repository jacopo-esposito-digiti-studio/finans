package studio.digiti.finans.shared.util

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.keyframes


/**
 * ### AnimationUtils
 *
 * Utility object containing custom animation extensions and helpers
 * for Jetpack Compose. Provides reusable effects such as a bounce
 * scale animation for [Animatable].
 */

object Animation {

    /**
     * ### bounce
     *
     * Extension function for [Animatable] that performs a quick "bounce" scale animation.
     * It snaps the current value to `1f`, then briefly scales up to `1.08f` before
     * returning to the original value, producing a subtle elastic effect.
     *
     * @receiver Animatable<Float, *> → the animation object being animated.
     *
     * @throws CancellationException if the animation is cancelled during execution.
     */

    suspend fun Animatable<Float, *>.bounce() {
        /* ── Stop any ongoing animation ────────────────────────────── */
        stop()

        /* ── Reset scale to neutral (1f) instantly ─────────────────── */
        snapTo(1f)

        /* ── Run bounce keyframe animation ─────────────────────────── */
        animateTo(
            targetValue = 1f,
            animationSpec = keyframes {
                /* ── Total animation duration ──────────────────────── */
                durationMillis = 240

                /* ── Start at neutral scale ────────────────────────── */
                1f at 0

                /* ── Peak scale at 1.08f with easing ───────────────── */
                1.08f at 120 using FastOutSlowInEasing

                /* ── Return to neutral scale ───────────────────────── */
                1f at 240
            }
        )
    }
}
