package com.sebas.fakestore.ui.navigation

sealed class Screen(val route: String) {
    object ProductList : Screen("product_list")
    object Favorites : Screen("favorites")
    object Profile : Screen("profile")
}