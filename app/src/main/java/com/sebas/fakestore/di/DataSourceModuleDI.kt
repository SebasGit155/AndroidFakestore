package com.sebas.fakestore.di

import com.sebas.fakestore.data.dataSource.ProductLocalDataSource
import com.sebas.fakestore.data.dataSource.ProductLocalDataSourceImpl
import com.sebas.fakestore.data.dataSource.ProductRemoteDataSource
import com.sebas.fakestore.data.dataSource.ProductRemoteDataSourceImpl
import com.sebas.fakestore.data.dataSource.UserRemoteDataSource
import com.sebas.fakestore.data.dataSource.UserRemoteDataSourceImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DataSourceModuleDI {

    @Binds
    @Singleton
    abstract fun bindProductLocalDataSource(
        productLocalDataSourceImpl: ProductLocalDataSourceImpl
    ): ProductLocalDataSource

    @Binds
    @Singleton
    abstract fun bindProductRemoteDataSource(
        productRemoteDataSourceImpl: ProductRemoteDataSourceImpl
    ): ProductRemoteDataSource

    @Binds
    @Singleton
    abstract fun bindUserRemoteDataSource(
        userRemoteDataSourceImpl: UserRemoteDataSourceImpl
    ): UserRemoteDataSource
}