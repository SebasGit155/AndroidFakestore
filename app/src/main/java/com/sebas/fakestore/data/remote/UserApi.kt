package com.sebas.fakestore.data.remote

import com.sebas.fakestore.data.remote.modelDto.UserDto
import retrofit2.http.GET
import retrofit2.http.Path

interface UserApi {

    @GET("users/{id}")
    suspend fun getUser(
        @Path("id") id: Int
    ): UserDto

}