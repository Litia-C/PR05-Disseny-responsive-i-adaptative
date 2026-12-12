package com.example.pr05_dissenyresponsiveiadaptative.view

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.pr05_dissenyresponsiveiadaptative.Routes
import androidx.navigation.NavHost
@Composable
fun EntryPoint(navigationController: NavController) {
    NavHost(
        navController = navigationController as NavHostController,
        startDestination = Routes.login.route
    )
    {
        //Ruta pantalla del login
        composable(Routes.login.route) { LoginScreen(navigationController) }

        composable(
            Routes.confirmation.route,
            arguments = listOf(
                navArgument("nickname") {type = NavType.StringType},
                navArgument("nickname"){}
            )
        )
        { backStackEntry ->
            ConfirmationScreen(
                navigationController,
                backStackEntry.arguments?.getString("nickname").orEmpty()
            ) }
    }

}