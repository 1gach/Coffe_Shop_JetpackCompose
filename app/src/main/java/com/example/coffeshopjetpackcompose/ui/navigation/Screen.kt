package com.example.coffeshopjetpackcompose.ui.navigation

sealed class Screen(val route: String) {
    object Welcome : Screen("welcome")
    object Details : Screen("details")
    object Orders : Screen("orders")
}