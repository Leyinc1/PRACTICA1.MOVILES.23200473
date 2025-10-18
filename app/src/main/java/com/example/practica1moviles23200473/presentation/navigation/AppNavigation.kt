package com.example.practica1moviles23200473.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.practica1moviles23200473.presentation.cars.CarsScreen
import com.example.practica1moviles23200473.presentation.exercise.ExerciseScreen
import com.example.practica1moviles23200473.presentation.home.MenuScreen
import com.example.practica1moviles23200473.presentation.water.WaterScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppScreens.Menu.route
    ) {
        composable(route = AppScreens.Menu.route) {
            MenuScreen(navController = navController)
        }

        composable(route = AppScreens.Water.route) {
            WaterScreen(navController = navController)
        }

        composable(route = AppScreens.Exercise.route) {
            ExerciseScreen(navController = navController)
        }

        composable(route = AppScreens.Cars.route) {
            CarsScreen(navController = navController)
        }
    }
}

