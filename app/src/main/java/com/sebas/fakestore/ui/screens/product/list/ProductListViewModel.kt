package com.sebas.fakestore.ui.screens.product.list

import ProductListUiState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sebas.fakestore.data.session.SessionManager
import com.sebas.fakestore.domain.model.ProductModel
import com.sebas.fakestore.domain.useCase.GetProductsUseCase
import com.sebas.fakestore.domain.useCase.GetUserUseCase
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
class ProductListViewModel @Inject constructor(
    private val getProductsUseCase: GetProductsUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase,
    private val getUserUseCase: GetUserUseCase,
    private val sessionManager: SessionManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProductListUiState())
    val uiState: StateFlow<ProductListUiState> = _uiState.asStateFlow()

    init {
        loadProducts()
        observeCurrentUser()
    }

    private fun loadProducts() {
        viewModelScope.launch {
            getProductsUseCase().collect { resource ->
                when (resource) {
                    is Resource.Loading -> {
                        _uiState.update { it.copy(isLoading = true) }
                    }
                    is Resource.Success -> {
                        _uiState.update {
                            it.copy(isLoading = false, products = resource.data ?: emptyList())
                        }
                    }
                    is Resource.Error -> {
                        _uiState.update {
                            it.copy(isLoading = false, errorMessage = resource.message)
                        }
                    }
                }
            }
        }
    }

    private fun observeCurrentUser() {
        viewModelScope.launch {
            sessionManager.currentUserId.collect { userId ->
                _uiState.update { it.copy(userName = null) }
                val result = getUserUseCase(userId)
                val username = (result as? Resource.Success)?.data?.username
                _uiState.update { state ->
                    state.copy(userName = username?.let { "@$it" })
                }
            }
        }
    }

    fun onRetryClick() {
        loadProducts()
    }

    fun onFavoriteClick(product: ProductModel) {
        viewModelScope.launch {
            toggleFavoriteUseCase(product)
        }
    }
}
