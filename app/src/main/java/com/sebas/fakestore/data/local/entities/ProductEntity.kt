package com.sebas.fakestore.data.local.entities

import androidx.room.Entity

@Entity(
    tableName = "favorites_table",
    primaryKeys = ["id", "userId"]
)
data class ProductEntity(
    val id: Int,
    val userId: Int,
    val title: String,
    val price: Double,
    val image: String,
    val category: String,
    val description: String
)