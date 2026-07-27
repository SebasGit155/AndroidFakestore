package com.sebas.fakestore.data.repository

import com.sebas.fakestore.data.dataSource.ProductLocalDataSource
import com.sebas.fakestore.data.dataSource.ProductRemoteDataSource
import com.sebas.fakestore.data.local.mapper.toDomain
import com.sebas.fakestore.data.local.mapper.toEntity
import com.sebas.fakestore.data.remote.mapper.toDomain
import com.sebas.fakestore.data.session.SessionManager
import com.sebas.fakestore.domain.model.ProductModel
import com.sebas.fakestore.domain.repository.ProductRepository
import com.sebas.fakestore.util.ErrorMessages
import com.sebas.fakestore.util.Resource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import java.io.IOException
import java.util.concurrent.CancellationException
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor(
    private val remoteDataSource: ProductRemoteDataSource,
    private val localDataSource: ProductLocalDataSource,
    private val sessionManager: SessionManager
) : ProductRepository {

    private val _favoritesErrors = MutableSharedFlow<String>(
        replay = 0,
        extraBufferCapacity = 1,
        onBufferOverflow = BufferOverflow.DROP_OLDEST
    )

    override suspend fun getProducts(): Resource<List<ProductModel>> = withContext(Dispatchers.IO) {
        try {
            val products = remoteDataSource.getProducts()
            Resource.Success(products.map { it.toDomain() })
        } catch (e: CancellationException) {
            throw e
        } catch (e: IOException) {
            Resource.Error(ErrorMessages.NO_INTERNET)
        } catch (e: retrofit2.HttpException) {
            Resource.Error(ErrorMessages.serverError(e.code()))
        } catch (e: Exception) {
            Resource.Error(e.message ?: ErrorMessages.UNKNOWN)
        }
    }

    override suspend fun getProductById(id: Int): Resource<ProductModel> = withContext(Dispatchers.IO) {
        try {
            val product = remoteDataSource.getProductById(id)
            Resource.Success(product.toDomain())
        } catch (e: CancellationException) {
            throw e
        } catch (e: IOException) {
            Resource.Error(ErrorMessages.NO_INTERNET)
        } catch (e: retrofit2.HttpException) {
            Resource.Error(ErrorMessages.serverError(e.code()))
        } catch (e: Exception) {
            Resource.Error(e.message ?: ErrorMessages.UNKNOWN)
        }
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    override fun getFavoriteProducts(): Flow<List<ProductModel>> =
        sessionManager.currentUserId
            .flatMapLatest { userId ->
                localDataSource.getAllFavorites(userId)
                    .map { entities -> entities.map { it.toDomain() } }
                    .catch { e ->
                        _favoritesErrors.tryEmit(e.message ?: ErrorMessages.FAVORITES_READ)
                        emit(emptyList())
                    }
            }

    override suspend fun toggleFavorite(product: ProductModel): Resource<Unit> {
        return try {
            val userId = sessionManager.currentUserIdValue
            if (product.isFavorite) {
                localDataSource.deleteFavorite(product.id, userId)
            } else {
                localDataSource.insertFavorite(product.toEntity(userId))
            }
            Resource.Success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Resource.Error(e.message ?: ErrorMessages.FAVORITES_WRITE)
        }
    }
}
