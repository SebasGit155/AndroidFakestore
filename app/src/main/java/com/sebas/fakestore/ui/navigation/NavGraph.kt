package com.sebas.fakestore.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.sebas.fakestore.ui.screens.product.detail.ProductDetailView
import com.sebas.fakestore.ui.screens.product.favorites.FavoriteView
import com.sebas.fakestore.ui.screens.product.list.ProductListView
import com.sebas.fakestore.ui.screens.profile.ProfileView

@Composable
fun SetupNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.ProductList.route
    ) {
        composable(Screen.ProductList.route) {
            ProductListView(
                onNavigateToProfile = { navController.navigate(Screen.Profile.route) },
                onNavigateToFavorites = { navController.navigate(Screen.Favorites.route) },
                onNavigateToDetail = { id ->
                    navController.navigate("productDetail/$id")
                }
            )
        }
        composable(Screen.Profile.route) {
            ProfileView(onBack = { navController.popBackStack() })
        }
        composable(Screen.Favorites.route) {
            FavoriteView(
                onBack = { navController.popBackStack() },
                onNavigateToDetail = { id ->
                    navController.navigate("productDetail/$id")
                }
            )
        }
        composable(
            route = "productDetail/{productId}",
            arguments = listOf(navArgument("productId") { type = NavType.IntType })
        ) { backStackEntry ->
            backStackEntry.arguments?.getInt("productId") ?: 0

            ProductDetailView(
                onBack = { navController.popBackStack() }
            )
        }

    }
}