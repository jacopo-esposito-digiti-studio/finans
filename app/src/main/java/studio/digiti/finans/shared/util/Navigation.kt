package studio.digiti.finans.shared.util

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptionsBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navOptions
import studio.digiti.finans.core.model.Route


/**
 * ### Navigation
 *
 * Utility object providing extension functions for Jetpack Compose Navigation.
 * Simplifies registration of composable destinations and navigation using [Route] abstractions.
 */

object Navigation {

    /**
     * ### composable
     *
     * Registers a navigation destination in the [NavGraphBuilder] using the provided [Route].
     * This simplifies navigation setup by directly mapping the route abstraction
     * to a composable screen.
     *
     * @param route Route → unique navigation route abstraction representing the screen.
     * @param content @Composable () -> Unit → the Composable function to render when the route is navigated to.
     */

    fun NavGraphBuilder.composable(route: Route, content: @Composable () -> Unit) =
        composable(route.route) { content() }

    /**
     * ### navigate
     *
     * Navigates to the given [Route] within a [NavController].
     * Supports both simple navigation and navigation with custom [NavOptionsBuilder] configuration.
     *
     * @param route Route → the navigation route abstraction to navigate to.
     * @param builder (NavOptionsBuilder.() -> Unit)? → optional lambda to configure navigation options
     * (e.g., launchSingleTop, popUpTo). If `null`, performs simple navigation.
     */

    fun NavController.navigate(route: Route, builder: (NavOptionsBuilder.() -> Unit)? = null) {
        if (builder == null) {
            /* ── Simple navigation ────────────────────────────────────── */
            navigate(route.route)
        } else {
            /* ── Navigation with custom NavOptions ────────────────────── */
            navigate(route.route, navOptions(builder))
        }
    }

    /**
     * ### popUpTo
     *
     * Configures the [NavOptionsBuilder] to pop the back stack up to the given [Route].
     * Optionally removes the specified route itself if `inclusive` is set to true.
     *
     * @param route Route → the route in the back stack to pop up to.
     * @param inclusive Boolean → whether the target route itself should also be removed from the stack.
     */

    fun NavOptionsBuilder.popUpTo(route: Route, inclusive: Boolean = false) {
        popUpTo(route.route) { this.inclusive = inclusive }
    }
}
