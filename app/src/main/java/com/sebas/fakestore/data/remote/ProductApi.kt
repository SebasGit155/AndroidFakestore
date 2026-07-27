package com.sebas.fakestore.data.remote

import com.sebas.fakestore.data.remote.modelDto.ProductDto
import retrofit2.http.GET
import retrofit2.http.Path
interface ProductApi {

    @GET("products")
    suspend fun getProducts(): List<ProductDto>

    @GET("products/{id}")
    suspend fun getProductById(
        @Path("id") id: Int
    ): ProductDto

}