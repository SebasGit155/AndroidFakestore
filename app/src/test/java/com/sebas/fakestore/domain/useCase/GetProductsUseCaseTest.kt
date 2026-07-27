package com.sebas.fakestore.domain.useCase

import com.sebas.fakestore.testutil.ProductTestStack
import com.sebas.fakestore.util.Resource
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class GetProductsUseCaseTest {

    private lateinit var stack: ProductTestStack
    private lateinit var useCase: GetProductsUseCase

    @Before
    fun setUp() {
        stack = ProductTestStack()
        useCase = GetProductsUseCase(stack.repository)
    }

    @Test
    fun `solo marca como favoritos los productos guardados por el usuario activo`() = runTest {
        stack.givenRemoteProducts(1, 2, 3)
        stack.givenFavorite(productId = 2, userId = 8)  // el de la sesion
        stack.givenFavorite(productId = 3, userId = 3)  // otro usuario

        val result = useCase().first() as Resource.Success

        assertEquals(
            mapOf(1 to false, 2 to true, 3 to false),
            result.data!!.associate { it.id to it.isFavorite }
        )
    }

    @Test
    fun `los favoritos de otro usuario no marcan ningun producto`() = runTest {
        stack.givenRemoteProducts(1, 2)
        stack.givenFavorite(productId = 1, userId = 3)
        stack.givenFavorite(productId = 2, userId = 3)

        val result = useCase().first() as Resource.Success

        assertTrue(result.data!!.none { it.isFavorite })
    }

    @Test
    fun `sin favoritos ningun producto queda marcado`() = runTest {
        stack.givenRemoteProducts(1, 2)

        val result = useCase().first() as Resource.Success

        assertTrue(result.data!!.none { it.isFavorite })
    }

}