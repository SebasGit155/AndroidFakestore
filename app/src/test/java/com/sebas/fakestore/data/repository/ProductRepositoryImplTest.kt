package com.sebas.fakestore.data.repository

import com.sebas.fakestore.data.dataSource.ProductRemoteDataSource
import com.sebas.fakestore.data.session.SessionManager
import com.sebas.fakestore.fake.FakeProductLocalDataSource
import com.sebas.fakestore.testutil.productEntity
import com.sebas.fakestore.testutil.productModel
import com.sebas.fakestore.util.Resource
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Assert
import org.junit.Before
import org.junit.Test
import retrofit2.HttpException
import retrofit2.Response
import java.io.IOException

class ProductRepositoryImplTest {

    private lateinit var remote: ProductRemoteDataSource
    private lateinit var local: FakeProductLocalDataSource
    private lateinit var session: SessionManager
    private lateinit var repository: ProductRepositoryImpl

    @Before
    fun setUp() {
        remote = mockk()
        local = FakeProductLocalDataSource()
        session = SessionManager()
        repository = ProductRepositoryImpl(remote, local, session)
    }


    @Test
    fun `toggleFavorite guarda el producto con el userId de la sesion`() = runTest {
        session.setCurrentUser(3)

        repository.toggleFavorite(productModel(id = 7, isFavorite = false))

        Assert.assertEquals(listOf(7), local.favoritesOf(3).map { it.id })
        Assert.assertEquals(3, local.favoritesOf(3).first().userId)
        Assert.assertTrue(local.favoritesOf(8).isEmpty())
    }

    @Test
    fun `toggleFavorite solo borra el favorito del usuario activo`() = runTest {
        // El mismo producto marcado por dos usuarios distintos.
        local.insertFavorite(productEntity(id = 5, userId = 8))
        local.insertFavorite(productEntity(id = 5, userId = 3))

        repository.toggleFavorite(productModel(id = 5, isFavorite = true))

        Assert.assertTrue(local.favoritesOf(8).isEmpty())
        Assert.assertEquals(listOf(5), local.favoritesOf(3).map { it.id })
    }


    @Test
    fun `getProducts traduce IOException a mensaje de sin conexion`() = runTest {
        coEvery { remote.getProducts() } throws IOException("socket cerrado")

        val result = repository.getProducts()

        Assert.assertTrue(result is Resource.Error)
        Assert.assertEquals("No internet connection", result.message)
    }

    @Test
    fun `getProducts incluye el codigo HTTP cuando el servidor falla`() = runTest {
        coEvery { remote.getProducts() } throws HttpException(
            Response.error<Any>(500, "".toResponseBody("text/plain".toMediaTypeOrNull()))
        )

        val result = repository.getProducts()

        Assert.assertTrue(result is Resource.Error)
        Assert.assertEquals("Server error: 500", result.message)
    }

    @Test
    fun `getProductById devuelve el producto mapeado a dominio`() = runTest {
        coEvery { remote.getProductById(4) } returns com.sebas.fakestore.data.remote.modelDto.ProductDto(
            id = 4,
            title = "Mochila",
            price = 109.95,
            description = "Una mochila",
            category = "men's clothing",
            image = "https://fake/4.png"
        )

        val result = repository.getProductById(4)

        Assert.assertTrue(result is Resource.Success)
        Assert.assertEquals(4, result.data?.id)
        Assert.assertEquals("Mochila", result.data?.title)
    }

}