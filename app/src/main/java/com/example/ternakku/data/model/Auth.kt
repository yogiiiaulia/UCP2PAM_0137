
package com.example.ternakku.data.model

data class LoginRequest(
    val email: String,
    val password: String
)

data class RegisterRequest(
    val username: String,
    val email: String,
    val password: String
)

data class AuthResponse(
    val message: String,
    val token: String,
    val user: AuthUser
)

data class AuthUser(
    val id: String,
    val username: String
)
