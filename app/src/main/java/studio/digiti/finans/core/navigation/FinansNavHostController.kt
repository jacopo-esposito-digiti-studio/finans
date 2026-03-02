package studio.digiti.finans.core.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import studio.digiti.finans.core.model.Route
import studio.digiti.finans.core.model.sample.*
import studio.digiti.finans.app.feature.home.view.HomeView
import studio.digiti.finans.shared.util.Navigation.composable


/**
 * ### FinansNavHostController
 *
 * Sets up the navigation host for the Finans application using a [NavHost].
 * Defines the starting destination and registers the available routes, mapping
 * them to their respective composable content. This function centralizes
 * navigation configuration within the app.
 *
 * @param navController NavHostController → the navigation controller responsible
 * for managing the app’s back stack and handling navigation actions.
 * @param startDestination Route → the initial destination route to display when
 * the navigation graph is first launched. Defaults to [Route.Home].
 */

@Composable
fun FinansNavHostController(
    navController: NavHostController,
    startDestination: Route = Route.Home
) {
    /* ── Define NavHost with given start destination ───────────────── */
    NavHost(
        navController = navController,
        startDestination = startDestination.route
    ) {
        /* ── Home route composable content ─────────────────────────── */
        composable(Route.Home) {
            HomeView(
                items = Account.entries,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}
