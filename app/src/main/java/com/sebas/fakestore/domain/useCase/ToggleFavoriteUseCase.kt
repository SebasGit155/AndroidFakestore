package com.sebas.fakestore.domain.useCase

import com.sebas.fakestore.domain.model.ProductModel
import com.sebas.fakestore.domain.repository.ProductRepository
import com.sebas.fakestore.util.Resource
import javax.inject.Inject

class ToggleFavoriteUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(product: ProductModel): Resource<Unit> =
        repository.toggleFavorite(product)
}
