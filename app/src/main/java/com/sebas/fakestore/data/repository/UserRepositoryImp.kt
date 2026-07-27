package com.sebas.fakestore.data.repository

import com.sebas.fakestore.data.dataSource.UserRemoteDataSource
import com.sebas.fakestore.data.remote.mapper.toDomain
import com.sebas.fakestore.domain.model.UserModel
import com.sebas.fakestore.domain.repository.UserRepository
import com.sebas.fakestore.util.ErrorMessages
import com.sebas.fakestore.util.Resource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.IOException
import java.util.concurrent.CancellationException
import javax.inject.Inject


class UserRepositoryImpl @Inject constructor(
    private val remoteDataSource: UserRemoteDataSource,
) : UserRepository {

    override suspend fun getUserProfile(userId: Int): Resource<UserModel> = withContext(Dispatchers.IO) {
         try {
            val user = remoteDataSource.getUser(userId)
             Resource.Success(user.toDomain())
         } catch (e: CancellationException) {
             throw e
         } catch (e: IOException) {
             Resource.Error(ErrorMessages.NO_INTERNET)
         } catch (e: retrofit2.HttpException) {
             Resource.Error(ErrorMessages.serverError(e.code()))
         } catch (e: Exception) {
             Resource.Error(e.message ?: ErrorMessages.UNKNOWN)
         }
    }

}