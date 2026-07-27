package com.sebas.fakestore.domain.useCase

import com.sebas.fakestore.testutil.ProductTestStack
import com.sebas.fakestore.testutil.productModel
import kotlinx.coroutines.test.runTest
import org.junit.Assert
import org.junit.Before
import org.junit.Test

class ToggleFavoriteUseCaseTest {

    private lateinit var stack: ProductTestStack
    private lateinit var useCase: ToggleFavoriteUseCase

    @Before
    fun setUp() {
        stack = ProductTestStack()
        useCase = ToggleFavoriteUseCase(stack.repository)
    }

    @Test
    fun `si la sesion cambia de usuario el favorito se guarda para el nuevo`() = runTest {
        stack.session.setCurrentUser(3)

        useCase(productModel(id = 5, isFavorite = false))

        Assert.assertEquals(listOf(5), stack.favoriteIdsOf(3)) // el unico favorito de la sesion debe ser el producto 5
        Assert.assertTrue(stack.favoriteIdsOf(8).isEmpty())
    }

    @Test
    fun `dos usuarios pueden marcar el mismo producto sin pisarse`() = runTest {
        useCase(productModel(id = 5, isFavorite = false))   // usuario 8

        stack.session.setCurrentUser(3)
        useCase(productModel(id = 5, isFavorite = false))   // usuario 3

        Assert.assertEquals(listOf(5), stack.favoriteIdsOf(8))
        Assert.assertEquals(listOf(5), stack.favoriteIdsOf(3))
    }


    @Test
    fun `guarda todos los campos del producto y no solo el id`() = runTest {
        val producto = productModel(id = 9, title = "Mochila", price = 109.95, category = "bags")

        useCase(producto)

        val guardado = stack.local.favoritesOf(8).first()
        Assert.assertEquals(producto.title, guardado.title)
        Assert.assertEquals(producto.price, guardado.price, 0.0)
        Assert.assertEquals(producto.category, guardado.category)
        Assert.assertEquals(producto.description, guardado.description)
        Assert.assertEquals(producto.image, guardado.image)
    }

    @Test
    fun `quita el producto cuando ya era favorito`() = runTest {
        stack.givenFavorite(productId = 5, userId = 8)

        useCase(productModel(id = 5, isFavorite = true))

        Assert.assertTrue(stack.favoriteIdsOf(8).isEmpty())
    }

    @Test
    fun `al quitar no toca el mismo producto guardado por otro usuario`() = runTest {
        stack.givenFavorite(productId = 5, userId = 8)
        stack.givenFavorite(productId = 5, userId = 3)

        useCase(productModel(id = 5, isFavorite = true))   // sesion es 8

        Assert.assertTrue(stack.favoriteIdsOf(8).isEmpty())
        Assert.assertEquals(listOf(5), stack.favoriteIdsOf(3))
    }

}