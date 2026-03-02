package studio.digiti.finans.app.feature.home.view

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.BottomSheetScaffold
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SheetValue
import androidx.compose.material3.rememberBottomSheetScaffoldState
import androidx.compose.material3.rememberStandardBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import studio.digiti.finans.core.model.Entry
import studio.digiti.finans.core.model.sample.*
import studio.digiti.finans.core.theme.FinansTheme
import studio.digiti.finans.core.theme.LocalFinansColor
import studio.digiti.finans.core.theme.LocalFinansTypography
import studio.digiti.finans.shared.ui.base.Account
import studio.digiti.finans.shared.ui.base.BackdropSheet
import studio.digiti.finans.shared.ui.base.DragHandle
import studio.digiti.finans.shared.ui.layout.BottomSheetListBox
import studio.digiti.finans.shared.ui.layout.rememberMeasuredHeight

/**
 * ### HomeView
 *
 * Renders the Home screen with a swipeable bottom sheet over an account backdrop.
 * The backdrop shows the account summary, while the sheet displays a scrollable list of entries
 * with a drag handle and adaptive peek height. The sheet starts partially expanded, supports
 * swipe gestures, and can expand fully (e.g., via “View all”). Peek height is computed
 * dynamically based on the measured account header to preserve headroom and avoid overlap.
 *
 * @param items List<Entry> → list of transaction-like entries to render inside the bottom sheet.
 * @param modifier Modifier → optional modifier applied to the root scaffold for sizing and styling.
 */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeView(
    items: List<Entry>,
    modifier: Modifier = Modifier
) {
    /* ── Access theme colors, typography and coroutine scope ───────── */
    val color = LocalFinansColor.current
    val font = LocalFinansTypography.current
    val scope = rememberCoroutineScope()

    /* ── Define reusable Account content composable ────────────────── */
    val accountContent: @Composable () -> Unit = remember {
        {
            Account(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
                    .statusBarsPadding()
            )
        }
    }

    /* ── Screen and sheet dimension constants ──────────────────────── */
    val screenHeight = LocalConfiguration.current.screenHeightDp.dp
    val gap = 24.dp
    val minPeek = 24.dp
    val minHeadroom = 64.dp
    val maxSheetHeight = screenHeight * 0.5f

    /* ── Measure Account content height for dynamic peek calc ──────── */
    val homeHeight = rememberMeasuredHeight {
        accountContent()
    }

    /* ── Calculate dynamic peek height for bottom sheet ────────────── */
    val dynamicPeek = (screenHeight - (homeHeight + gap))
        .coerceIn(minPeek, screenHeight)

    /* ── Setup BottomSheet state and scaffold state ────────────────── */
    val sheetState = rememberStandardBottomSheetState(
        initialValue = SheetValue.PartiallyExpanded,
        skipHiddenState = true
    )
    val scaffoldState = rememberBottomSheetScaffoldState(sheetState)

    /* ── BottomSheetScaffold with list content and backdrop ────────── */
    BottomSheetScaffold(
        modifier = modifier.fillMaxSize(),
        scaffoldState = scaffoldState,
        sheetPeekHeight = dynamicPeek,
        sheetSwipeEnabled = true,
        sheetShape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        sheetContainerColor = color.greyScale.background.light,
        sheetTonalElevation = 0.dp,
        sheetShadowElevation = 0.dp,
        containerColor = androidx.compose.ui.graphics.Color.Transparent,
        sheetDragHandle = { DragHandle() },
        sheetContent = {
            /* ── ListBox inside sheet with expand-on-click ──────────── */
            BottomSheetListBox(
                dynamicPeek = dynamicPeek,
                minHeadroom = minHeadroom,
                maxSheetHeight = maxSheetHeight,
                items = items,
                color = color,
                font = font,
                onViewAllClick = { scope.launch { sheetState.expand() } }
            )
        }
    ) { innerPadding ->
        /* ── Backdrop behind sheet showing Account content ─────────── */
        BackdropSheet(
            innerPadding = innerPadding,
            sheetState = sheetState
        ) {
            accountContent()
        }
    }
}

@Preview(name = "HomeView – Default", showBackground = true, backgroundColor = 0xFFEFEFEF)
@Composable
private fun HomeViewPreview() {
    /* ── Apply Finans design system theme for preview consistency ──── */
    FinansTheme {
        /* ── Render HomeView with sample data and full-size modifier ─ */
        HomeView(items = Account.entries, modifier = Modifier.fillMaxSize())
    }
}