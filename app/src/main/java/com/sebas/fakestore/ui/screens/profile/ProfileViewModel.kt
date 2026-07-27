package com.sebas.fakestore.ui.screens.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sebas.fakestore.data.session.SessionManager
import com.sebas.fakestore.domain.useCase.GetUserUseCase
import com.sebas.fakestore.domain.useCase.ObserveFavoriteProductsUseCase
import com.sebas.fakestore.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val getUserProfileUseCase: GetUserUseCase,
    private val observeFavoriteProductsUseCase: ObserveFavoriteProductsUseCase,
    private val sessionManager: SessionManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileUIState())
    val uiState = _uiState.asStateFlow()

    init {
        observeCurrentUser()
        observeFavoritesCount()
    }

    private fun observeCurrentUser() {
        viewModelScope.launch {
            sessionManager.currentUserId.collect { userId ->
                loadProfile(userId)
            }
        }
    }

    private suspend fun loadProfile(userId: Int) {
        _uiState.update { it.copy(isLoading = true, error = null) }
        val result = getUserProfileUseCase(userId)
        if (result is Resource.Success) {
            _uiState.update { it.copy(user = result.data, isLoading = false) }
        } else {
            _uiState.update { it.copy(error = result.message, isLoading = false) }
        }
    }

    private fun observeFavoritesCount() {
        viewModelScope.launch {
            observeFavoriteProductsUseCase().collect { favorites ->
                _uiState.update { it.copy(favoriteCount = favorites.size) }
            }
        }
    }

}
