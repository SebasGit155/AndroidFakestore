package com.sebas.fakestore.data.session

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SessionManager @Inject constructor() {

    private val _currentUserId = MutableStateFlow(DEFAULT_USER_ID)
    val currentUserId: StateFlow<Int> = _currentUserId.asStateFlow()

    val currentUserIdValue: Int
        get() = _currentUserId.value

    fun setCurrentUser(userId: Int) {
        _currentUserId.value = userId
    }

    companion object {
        const val DEFAULT_USER_ID = 8
    }
}