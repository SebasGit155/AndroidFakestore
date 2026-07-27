package com.sebas.fakestore.domain.repository

import com.sebas.fakestore.domain.model.UserModel
import com.sebas.fakestore.util.Resource


interface UserRepository {
    suspend fun getUserProfile(userId: Int): Resource<UserModel>
}

