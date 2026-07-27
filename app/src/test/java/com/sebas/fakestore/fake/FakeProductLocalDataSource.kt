package com.sebas.fakestore.fake

import com.sebas.fakestore.data.dataSource.ProductLocalDataSource
import com.sebas.fakestore.data.local.entities.ProductEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlin.collections.filterNot
import kotlin.collections.orEmpty
import kotlin.collections.plus

class FakeProductLocalDataSource : ProductLocalDataSource {

    private val storage = MutableStateFlow<Map<Int, List<ProductEntity>>>(emptyMap())

    override fun getAllFavorites(userId: Int): Flow<List<ProductEntity>> =
        storage
            .map { byUser -> byUser[userId].orEmpty() }
            .distinctUntilChanged()

    override suspend fun insertFavorite(product: ProductEntity) {
        storage.update { byUser ->
            val current = byUser[product.userId].orEmpty().filterNot { it.id == product.id }
            byUser + (product.userId to current + product)
        }
    }

    override suspend fun deleteFavorite(productId: Int, userId: Int) {
        storage.update { byUser ->
            byUser + (userId to byUser[userId].orEmpty().filterNot { it.id == productId })
        }
    }

    fun favoritesOf(userId: Int): List<ProductEntity> = storage.value[userId].orEmpty()
}
