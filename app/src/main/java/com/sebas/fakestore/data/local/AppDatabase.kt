package com.sebas.fakestore.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.sebas.fakestore.data.local.dao.ProductDao
import com.sebas.fakestore.data.local.entities.ProductEntity

@Database(entities = [ProductEntity::class], version = 2)
abstract class AppDatabase : RoomDatabase() {
    abstract fun productDao(): ProductDao
}