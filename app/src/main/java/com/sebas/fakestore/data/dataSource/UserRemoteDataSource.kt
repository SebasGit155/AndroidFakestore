package com.sebas.fakestore.data.dataSource

import com.sebas.fakestore.data.remote.modelDto.UserDto

interface UserRemoteDataSource {
    suspend fun getUser(id: Int): UserDto
}