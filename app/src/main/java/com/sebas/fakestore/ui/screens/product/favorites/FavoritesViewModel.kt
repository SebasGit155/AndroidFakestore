package com.sebas.fakestore.ui.screens.product.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sebas.fakestore.domain.model.ProductModel
import com.sebas.fakestore.domain.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavoritesViewModel @Inject constructor(
    private val repository: ProductRepository
) : ViewModel() {

    private val _favorites = MutableStateFlow<List<ProductModel>>(emptyList())
    val favorites: StateFlow<List<ProductModel>> = _favorites.asStateFlow()

    init {
        observeFavorites()
    }

    private fun observeFavorites() {
        viewModelScope.launch {
            repository.getFavoriteProducts().collect { list ->
                _favorites.value = list
            }
        }
    }

    fun onRemoveFavorite(product: ProductModel) {
        viewModelScope.launch {
            repository.toggleFavorite(product)
        }
    }
}