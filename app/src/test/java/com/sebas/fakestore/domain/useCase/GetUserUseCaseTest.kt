package com.sebas.fakestore.domain.useCase

import com.sebas.fakestore.data.dataSource.UserRemoteDataSource
import com.sebas.fakestore.data.repository.UserRepositoryImpl
import com.sebas.fakestore.domain.repository.UserRepository
import com.sebas.fakestore.testutil.userDto
import com.sebas.fakestore.util.Resource
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import retrofit2.HttpException
import retrofit2.Response
import java.io.IOException

class GetUserUseCaseTest {

    private lateinit var remote: UserRemoteDataSource
    private lateinit var repository: UserRepository
    private lateinit var useCase: GetUserUseCase

    @Before
    fun setUp() {
        remote = mockk()
        repository = UserRepositoryImpl(remote)
        useCase = GetUserUseCase(repository)
    }

    @Test
    fun `consulta el API con el id que recibe`() = runTest {
        coEvery { remote.getUser(8) } returns userDto(id = 8)

        useCase(8)

        coVerify(exactly = 1) { remote.getUser(8) }
    }

    @Test
    fun `aplana el nombre y la ciudad anidados del DTO`() = runTest {
        coEvery { remote.getUser(8) } returns userDto(
            id = 8,
            username = "kate_h",
            firstname = "Kate",
            lastname = "Hernandez",
            city = "Pereira",
            phone = "555-0199"
        )

        val result = useCase(8) as Resource.Success
        val user = result.data!!

        assertEquals(8, user.id)
        assertEquals("kate_h", user.username)
        assertEquals("Kate", user.firstName)
        assertEquals("Hernandez", user.lastName)
        assertEquals("Pereira", user.city)
        assertEquals("555-0199", user.phone)
        assertEquals("kate_h@fake.com", user.email)
    }

    @Test
    fun `ids distintos devuelven usuarios distintos`() = runTest {
        coEvery { remote.getUser(8) } returns userDto(id = 8, username = "johnd")
        coEvery { remote.getUser(3) } returns userDto(id = 3, username = "kate_h")

        val usuario8 = (useCase(8) as Resource.Success).data!!
        val usuario3 = (useCase(3) as Resource.Success).data!!

        assertEquals("johnd", usuario8.username)
        assertEquals("kate_h", usuario3.username)
    }


    @Test
    fun `traduce IOException a mensaje de sin conexion`() = runTest {
        coEvery { remote.getUser(any()) } throws IOException("socket cerrado")

        val result = useCase(8)

        assertTrue(result is Resource.Error)
        assertEquals("No internet connection", result.message)
        assertNull(result.data)
    }


    @Test
    fun `incluye el codigo HTTP cuando el usuario no existe`() = runTest {
        coEvery { remote.getUser(any()) } throws HttpException(
            Response.error<Any>(404, "".toResponseBody("text/plain".toMediaTypeOrNull()))
        )

        val result = useCase(999)

        assertTrue(result is Resource.Error)
        assertEquals("Server error: 404", result.message)
    }


}