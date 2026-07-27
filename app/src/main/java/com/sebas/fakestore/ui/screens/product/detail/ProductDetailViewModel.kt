package com.sebas.fakestore.ui.screens.product.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sebas.fakestore.domain.model.ProductModel
import com.sebas.fakestore.domain.repository.ProductRepository
import com.sebas.fakestore.domain.useCase.ObserveFavoriteProductsUseCase
import com.sebas.fakestore.domain.useCase.ToggleFavoriteUseCase
import com.sebas.fakestore.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductDetailViewModel @Inject constructor(
    private val repository: ProductRepository,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase,
    private val observeFavoriteProductsUseCase: ObserveFavoriteProductsUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val productId: Int = checkNotNull(savedStateHandle["productId"])

    private val _state = MutableStateFlow(ProductDetailState())
    val state: StateFlow<ProductDetailState> = _state.asStateFlow()
    private val favoriteIds = MutableStateFlow<Set<Int>>(emptySet())

    init {
        loadProduct()
        observeFavorites()
    }

    fun loadProduct() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }

            when (val result = repository.getProductById(productId)) {
                is Resource.Success -> {
                    _state.update {
                        it.copy(
                            product = result.data?.copy(isFavorite = productId in favoriteIds.value),
                            isLoading = false
                        )
                    }
                }
                is Resource.Error -> {
                    _state.update {
                        it.copy(
                            error = result.message ?: "unknown error",
                            isLoading = false
                        )
                    }
                }
                is Resource.Loading -> {
                    _state.update { it.copy(isLoading = true) }
                }
            }
        }
    }

    private fun observeFavorites() {
        viewModelScope.launch {
            observeFavoriteProductsUseCase().collect { favorites ->
                favoriteIds.value = favorites.map { it.id }.toSet()
                _state.update { state ->
                    state.copy(
                        product = state.product?.copy(isFavorite = productId in favoriteIds.value)
                    )
                }
            }
        }
    }

    fun onFavoriteClick() {
        val product = _state.value.product ?: return
        viewModelScope.launch {
            toggleFavoriteUseCase(product)
        }
    }
}

data class ProductDetailState(
    val product: ProductModel? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)
