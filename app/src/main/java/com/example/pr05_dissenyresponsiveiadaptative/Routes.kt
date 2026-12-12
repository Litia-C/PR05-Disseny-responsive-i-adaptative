package com.example.pr05_dissenyresponsiveiadaptative


// Lista de rutas paara acceder a cada pantalla
sealed class Routes(val route: String) {
    // Ruta de la pantalla del menú
    object login : Routes("login")
    object confirmation: Routes("confirmation/{nickname}"){
        fun createRoute(nickname: String) = "confirmation/$nickname"
    }
}