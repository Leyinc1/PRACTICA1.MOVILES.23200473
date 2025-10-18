package com.example.practica1moviles23200473.presentation.navigation

sealed class AppScreens(val route: String) {
    object Menu : AppScreens("menu")
    object Water : AppScreens("water")
    object Exercise : AppScreens("exercise")
    object Cars : AppScreens("cars")
}

