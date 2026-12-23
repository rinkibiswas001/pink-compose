package com.pinkcompose.domain.use_case

import com.pinkcompose.domain.model.Login
import com.pinkcompose.domain.repository.AuthRepository
import com.pinkcompose.util.Resource
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.any
import org.mockito.kotlin.never
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

class LoginUseCaseTest {

    private lateinit var repository: AuthRepository
    private lateinit var loginUseCase: LoginUseCase

    @Before
    fun setup() {
        repository = mock()
        loginUseCase = LoginUseCase(repository)
    }

    @Test
    fun invoke_emptyEmail_returnsError() = runTest {
        val result = loginUseCase("", "123456")

        assertTrue(result is Resource.Error)
        assertEquals(
            "Email or password cannot be empty",
            (result as Resource.Error).message
        )

        verify(repository, never()).login(any(), any())
    }

    @Test
    fun invoke_emptyPassword_returnsError() = runTest {
        val result = loginUseCase("demo@gmail.com", "")

        assertTrue(result is Resource.Error)
        assertEquals(
            "Email or password cannot be empty",
            (result as Resource.Error).message
        )

        verify(repository, never()).login(any(), any())
    }

    @Test
    fun invoke_validCredentials_callsRepository() = runTest {
        val login = Login(
            id = "1",
            username = "Rinki",
            email = "demo@gmail.com",
            password = "123456"
        )
        whenever(
            repository.login("demo@gmail.com", "123456")
        ).thenReturn(Resource.Success(login))

        val result = loginUseCase(
            "demo@gmail.com",
            "123456"
        )

        verify(repository).login(
            "demo@gmail.com",
            "123456"
        )
        assertTrue(result is Resource.Success)
        assertEquals(login, result.data)
    }

}