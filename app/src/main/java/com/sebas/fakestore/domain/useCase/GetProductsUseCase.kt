package com.sebas.fakestore.domain.useCase

import com.sebas.fakestore.domain.model.ProductModel
import com.sebas.fakestore.domain.repository.ProductRepository
import com.sebas.fakestore.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class GetProductsUseCase @Inject constructor(
    private val repository: ProductRepository
) {

    operator fun invoke(): Flow<Resource<List<ProductModel>>> = combine(
        flow { emit(repository.getProducts()) },
        repository.getFavoriteProducts()
    ) { remoteResource, favoriteProducts ->
        when (remoteResource) {
            is Resource.Success -> {
                val favoriteIds = favoriteProducts.map { it.id }.toSet()
                val updatedList = remoteResource.data?.map { product ->
                    product.copy(isFavorite = favoriteIds.contains(product.id))
                } ?: emptyList()
                Resource.Success(updatedList)
            }
            is Resource.Error -> Resource.Error(remoteResource.message ?: "Unknown Error")
            is Resource.Loading -> Resource.Loading()
        }
    }

}

