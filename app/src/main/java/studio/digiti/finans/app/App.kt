package studio.digiti.finans.app

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import studio.digiti.finans.app.feature.bottomBar.model.sample.*
import studio.digiti.finans.app.feature.bottomBar.view.*
import studio.digiti.finans.core.model.BottomBar
import studio.digiti.finans.core.model.Route
import studio.digiti.finans.core.navigation.FinansNavHostController
import studio.digiti.finans.core.theme.FinansTheme

/**
 * ### App
 *
 * Renders the main application scaffold with safe area handling. It places a
 * bottom navigation bar (`TabBar`) and hosts the navigation graph using
 * `FinansNavHostController`, starting from the `Home` route. The composable
 * manages tab selection, central action button, and layout padding for safe
 * drawing insets.
 *
 * @param bottomBar BottomBar → Model containing the list of tabs, the center tab, and the selected index to display in the bottom bar.
 * @param onTabClicked (Int) -> Unit → Callback invoked when a tab is selected, providing the index of the selected tab.
 * @param onCentralButtonClicked () -> Unit → Callback invoked when the center tab action button is clicked.
 * @param navController NavHostController → Controller that manages navigation between destinations inside the app.
 */

@Composable
fun App(
    bottomBar: BottomBar,
    onTabClicked: (Int) -> Unit,
    onCentralButtonClicked: () -> Unit,
    navController: NavHostController
) {
    /* ── App scaffold with safe drawing insets ────────────────────────── */
    Scaffold(
        contentWindowInsets = WindowInsets.safeDrawing,
        /* ── Bottom bar with tab navigation ───────────────────────────── */
        bottomBar = {
            BottomBar(
                tabs = bottomBar.tabs,
                centerTab = bottomBar.centerTab,
                selectedTab = bottomBar.index,
                onTabClicked = onTabClicked,
                onCentralButtonClicked = onCentralButtonClicked,
                modifier = Modifier
                    .fillMaxWidth()
                    /* ── Respect horizontal + bottom insets ───────────── */
                    .windowInsetsPadding(
                        WindowInsets.safeDrawing.only(
                            WindowInsetsSides.Horizontal + WindowInsetsSides.Bottom
                        )
                    )
            )
        }
    ) { _ ->
        /* ── Navigation host with Home as start destination ───────────── */
        FinansNavHostController(
            navController = navController,
            startDestination = Route.Home
        )
    }
}

@Preview(name = "App – Default", showBackground = true, backgroundColor = 0xFFEFEFEF)
@Composable
fun AppPreview() {
    /* ── Preview setup: local NavController instance ──────────────────── */
    val navController = rememberNavController()

    /* ── Apply Finans design system theme for preview consistency ─────── */
    FinansTheme {
        /* ── Render App scaffold with sample bottom bar & nav setup ───── */
        App(
            bottomBar = BottomBar(
                tabs = BottomBarModelSample.tabs,
                centerTab = BottomBarModelSample.centralButton,
                index = 0
            ),
            onTabClicked = { /* no-op callback for preview */ },
            onCentralButtonClicked = { /* no-op callback for preview */ },
            navController = navController
        )
    }
}

