package com.sebas.fakestore.data.dataSource

import com.sebas.fakestore.data.local.entities.ProductEntity
import kotlinx.coroutines.flow.Flow

interface ProductLocalDataSource {
    fun getAllFavorites(userId: Int): Flow<List<ProductEntity>>
    suspend fun insertFavorite(product: ProductEntity)
    suspend fun deleteFavorite(productId: Int, userId: Int)
}