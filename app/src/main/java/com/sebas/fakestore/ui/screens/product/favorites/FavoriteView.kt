package com.sebas.fakestore.ui.screens.product.favorites

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.sebas.fakestore.ui.components.ProductGrid
import com.sebas.fakestore.ui.components.StateMessage
import com.sebas.fakestore.ui.components.StoreHeader

@Composable
fun FavoriteView(
    viewModel: FavoritesViewModel = hiltViewModel(),
    onNavigateToDetail: (Int) -> Unit,
    onBack: () -> Unit
) {
    val favorites by viewModel.favorites.collectAsStateWithLifecycle()

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            StoreHeader(
                overline = "Your selection",
                title = "Favorites",
                subtitle = if (favorites.isEmpty()) null else "${favorites.size} saved products",
                leading = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                            contentDescription = "back",
                            tint = MaterialTheme.colorScheme.onBackground
                        )
                    }
                }
            )
        }
    ) { padding ->
        if (favorites.isEmpty()) {
            StateMessage(
                icon = Icons.Outlined.FavoriteBorder,
                title = "No favorites",
                description = "The products you mark with a heart will appear here.",
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
            )
        } else {
            ProductGrid(
                products = favorites,
                onProductClick = { onNavigateToDetail(it.id) },
                onFavoriteClick = { viewModel.onRemoveFavorite(it) },
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
            )
        }
    }
}