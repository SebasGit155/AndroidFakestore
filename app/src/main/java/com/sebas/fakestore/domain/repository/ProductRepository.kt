package com.sebas.fakestore.domain.repository

import com.sebas.fakestore.domain.model.ProductModel
import com.sebas.fakestore.util.Resource
import kotlinx.coroutines.flow.Flow


interface ProductRepository {
    suspend fun getProducts(): Resource<List<ProductModel>>
    suspend fun getProductById(id: Int): Resource<ProductModel>
    fun getFavoriteProducts(): Flow<List<ProductModel>>
    suspend fun toggleFavorite(product: ProductModel): Resource<Unit>
}
