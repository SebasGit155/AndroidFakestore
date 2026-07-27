package com.sebas.fakestore.data.dataSource

import com.sebas.fakestore.data.local.dao.ProductDao
import com.sebas.fakestore.data.local.entities.ProductEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ProductLocalDataSourceImpl @Inject constructor(
    private val productDao: ProductDao
) : ProductLocalDataSource {

    override fun getAllFavorites(userId: Int): Flow<List<ProductEntity>> =
        productDao.getAllFavorites(userId)

    override suspend fun insertFavorite(product: ProductEntity) =
        productDao.insertFavorite(product)

    override suspend fun deleteFavorite(productId: Int, userId: Int) =
        productDao.deleteFavorite(productId, userId)
}
