package com.sebas.fakestore.data.dataSource

import com.sebas.fakestore.data.remote.UserApi
import com.sebas.fakestore.data.remote.modelDto.UserDto
import javax.inject.Inject

class UserRemoteDataSourceImpl @Inject constructor(
    private val api: UserApi
) : UserRemoteDataSource {
    override suspend fun getUser(id: Int): UserDto = api.getUser(id)
}