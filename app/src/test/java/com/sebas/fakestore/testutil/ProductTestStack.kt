package com.sebas.fakestore.testutil

import com.sebas.fakestore.data.dataSource.ProductRemoteDataSource
import com.sebas.fakestore.data.repository.ProductRepositoryImpl
import com.sebas.fakestore.data.session.SessionManager
import com.sebas.fakestore.domain.repository.ProductRepository
import com.sebas.fakestore.fake.FakeProductLocalDataSource
import io.mockk.coEvery
import io.mockk.mockk

class ProductTestStack {

    val remote: ProductRemoteDataSource = mockk()
    val local = FakeProductLocalDataSource()
    val session = SessionManager()
    val repository: ProductRepository = ProductRepositoryImpl(remote, local, session)

    fun givenRemoteProducts(vararg ids: Int) {
        coEvery { remote.getProducts() } returns ids.map { productDto(it) }
    }

    /** Deja un favorito ya guardado en BD a nombre de [userId]. */
    suspend fun givenFavorite(productId: Int, userId: Int) {
        local.insertFavorite(productEntity(id = productId, userId = userId))
    }

    /** Ids de los favoritos persistidos para [userId]. */
    fun favoriteIdsOf(userId: Int): List<Int> = local.favoritesOf(userId).map { it.id }

}