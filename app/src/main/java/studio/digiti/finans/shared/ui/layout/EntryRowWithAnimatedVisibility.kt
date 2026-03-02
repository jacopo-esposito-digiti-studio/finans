package studio.digiti.finans.shared.ui.layout

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import kotlinx.coroutines.delay
import studio.digiti.finans.core.model.Entry
import studio.digiti.finans.core.model.sample.Account
import studio.digiti.finans.core.theme.FinansTheme
import studio.digiti.finans.shared.ui.base.EntryRow

/**
 * ### EntryRowWithAnimatedVisibility
 *
 * Renders an `EntryRow` wrapped with an animated visibility effect.
 * Each row appears with a staggered delay based on its index, sliding in
 * vertically from 30% of its height and fading in simultaneously.
 * The animation duration and stagger delay can be customized. Useful for
 * displaying a list of entries with smooth, sequential entrance animations.
 *
 * @param index Int → The position of the entry in the list; used to calculate staggered delay.
 * @param entry Entry → The data model containing action, first name, last name, time, and amount.
 * @param durationMillis Int → The duration of the slide/fade animation in milliseconds (default 200).
 * @param staggerMillis Int → The delay applied between tabs based on index, in milliseconds (default 150).
 */

@Composable
fun EntryRowWithAnimatedVisibility(
    index: Int,
    entry: Entry,
    durationMillis: Int = 200,
    staggerMillis: Int = 150
) {
    /* ── Unique key for state preservation ──────────────────────────────────── */
    val itemKey = remember(entry) { entry.key() }

    /* ── Visibility flag controlled by animation delay ──────────────────────── */
    var visible by remember(itemKey) { mutableStateOf(false) }

    /* ── Launch staggered delay per index before making row visible ─────────── */
    LaunchedEffect(itemKey) {
        delay((index * staggerMillis).toLong())
        visible = true
    }

    /* ── Animated visibility: vertical slide-in + fade-in ───────────────────── */
    AnimatedVisibility(
        visible = visible,
        enter = slideInVertically(
            animationSpec = tween(durationMillis = durationMillis, easing = LinearOutSlowInEasing),
            initialOffsetY = { (it * 0.3f).toInt() } // 30% height
        ) + fadeIn(
            animationSpec = tween(durationMillis = durationMillis, easing = LinearOutSlowInEasing)
        )
    ) {
        /* ── Render entry row with provided data ────────────────────────────── */
        EntryRow(
            action = entry.action,
            firstName = entry.firstName,
            lastName = entry.lastName,
            time = entry.time,
            amount = entry.amount
        )
    }
}

/* ── Key generator extension: ensures uniqueness per entry ──────────────────── */
fun Entry.key(): String = "$firstName-$lastName-$time-$amount"

@Preview(name = "Entry Row With Animated Visibility – Default", showBackground = true, backgroundColor = 0xFFEFEFEF)
@Composable
fun EntryRowWithAnimatedVisibilityPreview() {
    /* ── Apply FinansTheme to preview content ───────────────────────────────── */
    FinansTheme {
        /* ── Retrieve first sample entry from Account data ──────────────────── */
        val sample = Account.entries.firstOrNull()

        /* ── Conditionally render preview only if sample is available ───────── */
        if (sample != null) {
            /* ── Render entry row with animated visibility ──────────────────── */
            EntryRowWithAnimatedVisibility(
                index = 0,
                entry = sample,
                durationMillis = 250,
                staggerMillis = 150
            )
        }
    }
}
