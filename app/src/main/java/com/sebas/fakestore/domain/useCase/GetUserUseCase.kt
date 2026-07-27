package com.sebas.fakestore.domain.useCase

import com.sebas.fakestore.domain.model.UserModel
import com.sebas.fakestore.domain.repository.UserRepository
import com.sebas.fakestore.util.Resource
import javax.inject.Inject

class GetUserUseCase @Inject constructor(
    private val repository: UserRepository
) {
    suspend operator fun invoke(userId: Int): Resource<UserModel> {
        return repository.getUserProfile(userId)
    }
}