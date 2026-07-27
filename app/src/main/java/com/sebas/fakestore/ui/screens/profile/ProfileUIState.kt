package com.sebas.fakestore.ui.screens.profile

import com.sebas.fakestore.domain.model.UserModel

data class ProfileUIState(
    val isLoading: Boolean = false,
    val user: UserModel? = null,
    val favoriteCount: Int = 0,
    val error: String? = null
)