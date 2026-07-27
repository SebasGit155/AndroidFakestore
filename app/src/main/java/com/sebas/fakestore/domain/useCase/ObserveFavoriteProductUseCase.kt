package com.sebas.fakestore.domain.useCase

import com.sebas.fakestore.domain.model.ProductModel
import com.sebas.fakestore.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveFavoriteProductsUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    operator fun invoke(): Flow<List<ProductModel>> = repository.getFavoriteProducts()
}