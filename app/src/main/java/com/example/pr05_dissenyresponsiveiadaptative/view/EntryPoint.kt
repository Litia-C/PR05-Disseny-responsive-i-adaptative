package com.example.pr05_dissenyresponsiveiadaptative.view

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.pr05_dissenyresponsiveiadaptative.Routes

@Composable
fun EntryPoint(navigationController: NavController) {
    NavHost(
        navController = navigationController as NavHostController,
        startDestination = Routes.menu.route
    )
    {
        //Ruta pantalla del menú
    composable(Routes.login.route) { LoginScreen(navigationController) }
        /*composable(
            Routes.game.route,
            arguments = listOf(
                navArgument("dif") {type = NavType.StringType},
                navArgument("dif") {})
        ) { backStackEntry ->
            GameScreen(
                navigationController,
                backStackEntry.arguments?.getString("dif")
            )
        }*/
        //Ruta pantalla de resultados
    composable(Routes.score.route) { ScoreScreen(navigationController) }
    }

}