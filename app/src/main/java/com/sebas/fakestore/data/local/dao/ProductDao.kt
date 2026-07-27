package com.sebas.fakestore.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.sebas.fakestore.data.local.entities.ProductEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductDao {

    @Query("SELECT * FROM favorites_table WHERE userId = :userId")
    fun getAllFavorites(userId: Int): Flow<List<ProductEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(product: ProductEntity)

    @Query("DELETE FROM favorites_table WHERE id = :productId AND userId = :userId")
    suspend fun deleteFavorite(productId: Int, userId: Int)

}