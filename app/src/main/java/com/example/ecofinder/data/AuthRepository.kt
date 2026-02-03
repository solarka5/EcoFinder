package com.example.ecofinder.data

object AuthRepository {

    private var isRegistered = false
    private var pendingEmail: String? = null
    private var pendingCode: String? = null

    fun isUserRegistered(): Boolean = isRegistered

    fun setRegistered(value: Boolean) {
        isRegistered = value
    }

    /** INF123-17: Automatyczne wysyłanie kodu weryfikacyjnego (symulacja – w produkcji integracja z backendem/e-mail). */
    fun requestVerificationCode(email: String): String {
        val code = (100000..999999).random().toString()
        pendingEmail = email
        pendingCode = code
        return code
    }

    fun verifyAndRegister(code: String): Boolean {
        if (pendingCode == code) {
            isRegistered = true
            pendingEmail = null
            pendingCode = null
            return true
        }
        return false
    }

    fun getPendingEmail(): String? = pendingEmail
}
