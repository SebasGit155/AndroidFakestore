package com.sebas.fakestore.data.session

import kotlinx.coroutines.test.runTest
import org.junit.Assert
import org.junit.Test

class SessionManagerTest {

    @Test
    fun `arranca con el usuario 8 quemado para la prueba`() {
        val session = SessionManager()

        Assert.assertEquals(8, SessionManager.DEFAULT_USER_ID)
        Assert.assertEquals(8, session.currentUserId.value)
        Assert.assertEquals(8, session.currentUserIdValue)
    }

    @Test
    fun `setCurrentUser emite el nuevo usuario`() = runTest {
        val session = SessionManager()

        session.setCurrentUser(3)

        Assert.assertEquals(3, session.currentUserId.value)
        Assert.assertEquals(3, session.currentUserIdValue)
    }

}