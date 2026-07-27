package com.sebas.fakestore.data.local.mapper

import com.sebas.fakestore.data.local.entities.ProductEntity
import com.sebas.fakestore.domain.model.ProductModel

fun ProductEntity.toDomain() = ProductModel(
    id = id,
    title = title,
    price = price,
    image = image,
    category = category,
    description = description,
    isFavorite = true
)

fun ProductModel.toEntity(userId: Int) = ProductEntity(
    id = id,
    userId = userId,
    title = title,
    price = price,
    image = image,
    category = category,
    description = description
)
