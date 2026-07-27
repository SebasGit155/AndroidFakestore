package com.sebas.fakestore.data.remote.modelDto

import com.google.gson.annotations.SerializedName

data class UserDto(
    @SerializedName("id") val id: Int,
    @SerializedName("email") val email: String,
    @SerializedName("username") val username: String,
    @SerializedName("name") val name: NameDto,
    @SerializedName("phone") val phone: String,
    @SerializedName("address") val address: AddressDto
)

data class NameDto(
    @SerializedName("firstname") val firstname: String,
    @SerializedName("lastname") val lastname: String
)

data class AddressDto(
    @SerializedName("city") val city: String
)
