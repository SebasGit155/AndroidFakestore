package com.sebas.fakestore.data.dataSource

import com.sebas.fakestore.data.remote.ProductApi
import com.sebas.fakestore.data.remote.modelDto.ProductDto
import javax.inject.Inject

class ProductRemoteDataSourceImpl @Inject constructor(
    private val api: ProductApi
) : ProductRemoteDataSource {
    override suspend fun getProducts(): List<ProductDto> = api.getProducts()
    override suspend fun getProductById(id: Int): ProductDto = api.getProductById(id)
}