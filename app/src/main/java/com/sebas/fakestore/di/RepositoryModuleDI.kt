package com.sebas.fakestore.di

import com.sebas.fakestore.data.repository.ProductRepositoryImpl
import com.sebas.fakestore.data.repository.UserRepositoryImpl
import com.sebas.fakestore.domain.repository.ProductRepository
import com.sebas.fakestore.domain.repository.UserRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

//Cuando ProductRepository, se da ProductRepositoryImpl

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModuleDI {

    @Binds
    @Singleton
    abstract fun bindProductRepository(
        productRepositoryImpl: ProductRepositoryImpl
    ): ProductRepository

    @Binds
    @Singleton
    abstract fun bindUserRepository(
        userRepositoryImpl: UserRepositoryImpl
    ): UserRepository
}