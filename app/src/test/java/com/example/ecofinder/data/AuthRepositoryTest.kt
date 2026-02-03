package com.example.ecofinder.data

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

/**
 * INF123-11: Testy funkcjonalne – rejestracja i weryfikacja kodem.
 */
class AuthRepositoryTest {

    @Before
    fun reset() {
        AuthRepository.setRegistered(false)
    }

    @Test
    fun requestVerificationCode_returnsSixDigitCode() {
        val code = AuthRepository.requestVerificationCode("test@example.com")
        assertTrue(code.length == 6)
        assertTrue(code.all { it.isDigit() })
    }

    @Test
    fun verifyAndRegister_withCorrectCode_registersUser() {
        val code = AuthRepository.requestVerificationCode("user@test.com")
        val result = AuthRepository.verifyAndRegister(code)
        assertTrue(result)
        assertTrue(AuthRepository.isUserRegistered())
    }

    @Test
    fun verifyAndRegister_withWrongCode_returnsFalse() {
        AuthRepository.requestVerificationCode("user@test.com")
        val result = AuthRepository.verifyAndRegister("000000")
        assertFalse(result)
        assertFalse(AuthRepository.isUserRegistered())
    }
}
