package studio.digiti.finans.app

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import studio.digiti.finans.app.feature.bottomBar.model.BottomBarEffect
import studio.digiti.finans.app.feature.bottomBar.model.BottomBarEvent
import studio.digiti.finans.app.feature.bottomBar.viewModel.BottomBarViewModel
import studio.digiti.finans.core.model.BottomBar
import studio.digiti.finans.core.model.Route
import studio.digiti.finans.shared.ui.base.TransparentStatusBar
import studio.digiti.finans.shared.util.Navigation.navigate

/**
 * ### Root
 *
 * Serves as the main entry point of the application’s UI. It configures the system status bar,
 * sets up navigation, observes the current route, and connects the bottom tab bar state
 * with the navigation controller. The function also listens for one-off effects from the
 * [BottomBarViewModel] to trigger navigation or open additional features such as a QR code reader.
 *
 * @param navController NavHostController → controller responsible for managing the app’s
 *                      navigation stack and destinations.
 * @param bottomBarViewModel TabBarViewModel → ViewModel that manages the state and effects
 *                        of the bottom tab bar, including navigation and user interactions.
 */

@Composable
fun Root(
    navController: NavHostController = rememberNavController(),
    bottomBarViewModel: BottomBarViewModel = viewModel()
) {
    /* ── System UI: force transparent status bar with dark icons ────── */
    TransparentStatusBar(darkIcons = true)

    /* ── Collect UI state and observe current navigation route ──────── */
    val uiState by bottomBarViewModel.ui.collectAsStateWithLifecycle()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    /* ── Side effect: notify VM when the current route changes ──────── */
    LaunchedEffect(currentRoute) {
        bottomBarViewModel.onEvent(BottomBarEvent.OnRouteChange(currentRoute))
    }

    /* ── Side effect: collect one-off effects and perform navigation ── */
    LaunchedEffect(Unit) {
        bottomBarViewModel.effects.collect { effect ->
            when (effect) {
                /* ── Navigate to target route with state restoration ── */
                is BottomBarEffect.NavigateTo -> {
                    navController.navigate(effect.route) {
                        launchSingleTop = true
                        restoreState = true
                        popUpTo(navController.graph.startDestinationId) { saveState = true }
                    }
                }
                /* ── Open QR code reader destination ────────────────── */
                BottomBarEffect.OpenQRCodeReader -> navController.navigate(Route.Scan)
            }
        }
    }

    /* ── App scaffold: bottom bar configuration and callbacks ───────── */
    App(
        bottomBar = BottomBar(
            tabs = uiState.tabs,
            centerTab = requireNotNull(uiState.centerTab),
            index = uiState.selectedIndex
        ),
        onTabClicked = { i -> bottomBarViewModel.onEvent(BottomBarEvent.OnTabClick(i)) },
        onCentralButtonClicked = { bottomBarViewModel.onEvent(BottomBarEvent.OnCentralButtonClick) },
        navController = navController
    )
}

@Preview(name = "Root – Default", showBackground = true, backgroundColor = 0xFFEFEFEF)
@Composable
private fun RootPreview() {
    /* ── Preview setup: local NavController and ViewModel instance ──── */
    val navController = rememberNavController()
    val bottomBarViewModel = remember { BottomBarViewModel(SavedStateHandle()) }

    /* ── Invoke composable under test with preview dependencies ─────── */
    Root(navController = navController, bottomBarViewModel = bottomBarViewModel)
}
