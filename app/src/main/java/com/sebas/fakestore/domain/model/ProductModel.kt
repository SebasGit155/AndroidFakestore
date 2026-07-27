package com.sebas.fakestore.domain.model

data class ProductModel(
    val id: Int,
    val title: String,
    val price: Double,
    val description: String,
    val category: String,
    val image: String,
    val isFavorite: Boolean = false
)