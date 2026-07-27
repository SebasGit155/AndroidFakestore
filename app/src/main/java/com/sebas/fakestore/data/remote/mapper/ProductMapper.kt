package com.sebas.fakestore.data.remote.mapper

import com.sebas.fakestore.data.remote.modelDto.ProductDto
import com.sebas.fakestore.domain.model.ProductModel

fun ProductDto.toDomain(): ProductModel{
    return ProductModel(
        id = id,
        title = title,
        price = price,
        description = description,
        category = category,
        image = image,
        isFavorite = false
    )
}
