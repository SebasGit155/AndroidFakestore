package com.sebas.fakestore.util

object ErrorMessages {

    const val NO_INTERNET = "No internet connection"
    const val UNKNOWN = "Unknown error"
    const val FAVORITES_READ = "Couldn't load your favorites"
    const val FAVORITES_WRITE = "Couldn't save this favorite"

    fun serverError(code: Int): String = "Server error: $code"
}
