package org.unizd.rma.blajic.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import org.unizd.rma.blajic.presentation.detail.PlayerDetailScreen
import org.unizd.rma.blajic.presentation.players.PlayersScreen

sealed class Screen(val route: String) {
    object Players : Screen("players_screen")
    object PlayerDetail : Screen("player_detail_screen/{playerId}") {
        fun createRoute(playerId: Int) = "player_detail_screen/$playerId"
    }
}

@Composable
fun Navigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Players.route
    ) {
        composable(Screen.Players.route) {
            PlayersScreen(
                onPlayerClick = { player ->
                    navController.navigate(Screen.PlayerDetail.createRoute(player.id))
                }
            )
        }

        composable(
            route = Screen.PlayerDetail.route,
            arguments = listOf(
                navArgument("playerId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val playerId = backStackEntry.arguments?.getInt("playerId") ?: return@composable
            PlayerDetailScreen(
                playerId = playerId,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
