package com.sebas.fakestore.data.local.mapper

import com.sebas.fakestore.testutil.productEntity
import com.sebas.fakestore.testutil.productModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ProductMapperLocalTest {

    @Test
    fun `toDomain marca isFavorite en true porque estar en la tabla es ser favorito`() {
        val domain = productEntity(id = 1, userId = 8).toDomain()

        assertTrue(domain.isFavorite)
        assertEquals(1, domain.id)
    }

    @Test
    fun `toEntity conserva el userId recibido`() {
        val entity = productModel(id = 1).toEntity(userId = 3)

        assertEquals(3, entity.userId)
        assertEquals(1, entity.id)
    }

    @Test
    fun `toEntity no pierde datos del producto`() {
        val model = productModel(id = 9, title = "Mochila", price = 109.95, category = "bags")

        val entity = model.toEntity(userId = 8)

        assertEquals(model.title, entity.title)
        assertEquals(model.price, entity.price, 0.0)
        assertEquals(model.category, entity.category)
        assertEquals(model.description, entity.description)
        assertEquals(model.image, entity.image)
    }

}