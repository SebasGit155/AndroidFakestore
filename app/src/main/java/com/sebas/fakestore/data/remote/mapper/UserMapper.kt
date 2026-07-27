package com.sebas.fakestore.data.remote.mapper

import com.sebas.fakestore.data.remote.modelDto.UserDto
import com.sebas.fakestore.domain.model.UserModel


fun UserDto.toDomain(): UserModel {
    return UserModel(
        id = this.id,
        email = this.email,
        username = this.username,
        firstName = this.name.firstname,
        lastName = this.name.lastname,
        phone = this.phone,
        city = this.address.city
    )
}