package com.sebas.fakestore.testutil

import com.sebas.fakestore.data.local.entities.ProductEntity
import com.sebas.fakestore.domain.model.ProductModel

fun productModel(
    id: Int,
    isFavorite: Boolean = false,
    title: String = "Producto $id",
    price: Double = 10.0,
    category: String = "test"
) = ProductModel(
    id = id,
    title = title,
    price = price,
    description = "Descripcion de $id",
    category = category,
    image = "https://fake/$id.png",
    isFavorite = isFavorite
)

fun productEntity(
    id: Int,
    userId: Int,
    title: String = "Producto $id",
    price: Double = 10.0
) = ProductEntity(
    id = id,
    userId = userId,
    title = title,
    price = price,
    image = "https://fake/$id.png",
    category = "test",
    description = "Descripcion de $id"
)

fun productDto(
    id: Int,
    title: String = "Producto $id",
    price: Double = 10.0,
    category: String = "test"
) = com.sebas.fakestore.data.remote.modelDto.ProductDto(
    id = id,
    title = title,
    price = price,
    description = "Descripcion de $id",
    category = category,
    image = "https://fake/$id.png"
)

fun userDto(
    id: Int,
    username: String = "johnd",
    firstname: String = "John",
    lastname: String = "Doe",
    city: String = "Pereira",
    phone: String = "555-0100"
) = com.sebas.fakestore.data.remote.modelDto.UserDto(
    id = id,
    email = "$username@fake.com",
    username = username,
    name = com.sebas.fakestore.data.remote.modelDto.NameDto(
        firstname = firstname,
        lastname = lastname
    ),
    phone = phone,
    address = com.sebas.fakestore.data.remote.modelDto.AddressDto(city = city)
)
