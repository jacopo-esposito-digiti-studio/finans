package studio.digiti.finans.app.feature.bottomBar.view

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import studio.digiti.finans.core.model.Tab
import studio.digiti.finans.app.feature.bottomBar.model.sample.*
import studio.digiti.finans.core.theme.FinansTheme
import studio.digiti.finans.shared.ui.control.CentralButton
import studio.digiti.finans.shared.ui.control.Tab
import studio.digiti.finans.core.theme.LocalFinansColor
import studio.digiti.finans.shared.util.Animation.bounce

/**
 * ### BottomBar
 *
 * Renders a bottom navigation bar with four lateral tabs (two on the left and two on the right)
 * and a centered primary action button. Content is bottom-aligned, uses the themed background,
 * and distributes left/right tab groups evenly. Lateral tabs perform a staggered tweened entrance,
 * while the center button appears with progress and triggers a bounce-scale effect on first render
 * and when tapped. Requires exactly four lateral tabs.
 *
 * @param modifier Modifier → Optional modifiers to control size, padding, and layout behavior.
 * @param tabs List<TabItem> → The collection of four lateral tabs to display (indices 0–3); must have size 4.
 * @param centerTab TabItem → Model describing the central action button displayed in the middle.
 * @param selectedTab Int → Index of the currently selected lateral tab used to render its active state.
 * @param onTabClicked (Int) -> Unit → Callback invoked when a lateral tab is tapped; receives the tab index.
 * @param onCentralButtonClicked () -> Unit → Callback invoked when the central action button is tapped.
 */

@Composable
fun BottomBar(
    modifier: Modifier = Modifier,
    tabs: List<Tab>,
    centerTab: Tab,
    selectedTab: Int,
    onTabClicked: (Int) -> Unit,
    onCentralButtonClicked: () -> Unit,
) {
    /* ── Preconditions: validate lateral tabs count ──────────────────────────────── */
    require(tabs.size == 4) {
        "BottomBar requires exactly 4 lateral tabs (2 left, 2 right). Provided: ${tabs.size}"
    }

    /* ── Theme & coroutine scope ─────────────────────────────────────────────────── */
    val color = LocalFinansColor.current
    val scope = rememberCoroutineScope()

    /* ── Dimensions (icon & center button) ───────────────────────────────────────── */
    val diameter: Dp = 60.dp
    val iconSize: Dp = 24.dp

    /* ── Staggered entrance animation configuration ──────────────────────────────── */
    val delays = listOf(0L, 150L, 300L, 450L, 600L)
    val durationMillis = 200
    val easing = LinearOutSlowInEasing

    /* ── Animation states: lateral tabs progress + center button scale ───────────── */
    val progress = remember { List(5) { Animatable(0f) } }
    val centralButton = remember { Animatable(1f) }

    /* ── Entrance animations (LaunchedEffect): tabs fade/translate + center bounce ─ */
    LaunchedEffect(Unit) {
        progress.forEachIndexed { tab, i ->
            launch {
                delay(delays[tab])
                i.animateTo(
                    targetValue = 1f,
                    animationSpec = tween(durationMillis = durationMillis, easing = easing)
                )
            }
        }

        launch {
            delay(delays[2])
            centralButton.bounce()
        }
    }

    /* ── Root container: background, padding, bottom-aligned content ─────────────── */
    Row(
        modifier = modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .background(color.greyScale.background.light)
            .padding(start = 24.dp, end = 24.dp, bottom = 12.dp),
        verticalAlignment = Alignment.Bottom
    ) {
        /* ── Left tabs container (weight=1) ──────────────────────────────────────── */
        Row(
            modifier = Modifier.weight(1f).wrapContentHeight(),
            verticalAlignment = Alignment.Bottom,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            /* ── Render left tabs (indices 0,1) with individual progress ─────────── */
            listOf(0, 1).forEachIndexed { tab, i ->
                val animation by progress[tab].asState()

                Tab(
                    item = tabs[i],
                    selected = selectedTab == i,
                    onClick = { onTabClicked(i) },
                    iconSize = iconSize,
                    animation = animation,
                    lift = 8.dp
                )
            }
        }

        /* ── Center tab container (weight=1) ─────────────────────────────────────── */
        Box(
            modifier = Modifier.weight(1f).wrapContentHeight(),
            contentAlignment = Alignment.BottomCenter
        ) {
            /* ── Center tab: progress (appearance) + scale (bounce) ──────────────── */
            val animation by progress[2].asState()
            val scale by centralButton.asState()

            CentralButton(
                tab = centerTab,
                iconSize = iconSize,
                diameter = diameter,
                bottomOffset = 8.dp,
                onClick = {
                    /* ── On center click: trigger bounce and delegate callback ───── */
                    scope.launch { centralButton.bounce() }
                    onCentralButtonClicked()
                },
                progress = animation,
                lift = 8.dp,
                scale = scale
            )
        }

        /* ── Right tabs container (weight=1) ────────────────────────────────────── */
        Row(
            modifier = Modifier.weight(1f).wrapContentHeight(),
            verticalAlignment = Alignment.Bottom,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            /* ── Render right tabs (indices 2,3) with respective progress ───────── */
            listOf(2, 3).forEachIndexed { tab, i ->
                val animation by progress[3 + tab].asState()

                Tab(
                    item = tabs[i],
                    selected = selectedTab == i,
                    onClick = { onTabClicked(i) },
                    iconSize = iconSize,
                    animation = animation,
                    lift = 8.dp
                )
            }
        }
    }
}

@Preview(name = "BottomBar – Default", showBackground = true, backgroundColor = 0xFFEFEFEF)
@Composable
private fun BottomBarPreview() {
    /* ── Local state for currently selected tab index ──────────────────────────── */
    var selectedTab by remember { mutableIntStateOf(0) }

    /* ── Apply Finans design system theme for preview consistency ──────────────── */
    FinansTheme {
        /* ── Render BottomBar with sample model and preview callbacks ──────────── */
        BottomBar(
            tabs = BottomBarModelSample.tabs,
            centerTab = BottomBarModelSample.centralButton,
            selectedTab = selectedTab,
            onTabClicked = { selectedTab = it },
            onCentralButtonClicked = { /* no-op callback for preview */ }
        )
    }
}
