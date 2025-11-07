package com.example.coffeshopjetpackcompose.ui.navigation


import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.coffeshopjetpackcompose.ui.screens.DetailScreen
import com.example.coffeshopjetpackcompose.ui.screens.OrderScreen
import com.example.coffeshopjetpackcompose.ui.screens.WelcomeScreen

@Composable
fun NavGraph(navController: NavHostController){
    NavHost(
        navController = navController,
        startDestination = "welcome"
    ){
        composable("welcome") {
            WelcomeScreen(navController)
        }
        composable("details") {
            DetailScreen(navController)
        }
        composable("orders") {
            OrderScreen(navController)
        }

    }

}

