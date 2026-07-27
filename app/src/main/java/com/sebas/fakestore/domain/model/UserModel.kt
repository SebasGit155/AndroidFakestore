package com.sebas.fakestore.domain.model

data class UserModel(
    val id: Int,
    val email: String,
    val username: String,
    val firstName: String,
    val lastName: String,
    val phone: String,
    val city: String
)