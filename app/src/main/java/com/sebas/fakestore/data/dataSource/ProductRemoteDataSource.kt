package com.sebas.fakestore.data.dataSource

import com.sebas.fakestore.data.remote.modelDto.ProductDto

interface ProductRemoteDataSource {
    suspend fun getProducts(): List<ProductDto>
    suspend fun getProductById(id: Int): ProductDto
}