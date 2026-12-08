
package com.example.ternakku.data.repository

import com.example.ternakku.data.model.AuthResponse
import com.example.ternakku.data.model.LoginRequest
import com.example.ternakku.data.model.RegisterRequest
import com.example.ternakku.data.remote.ApiConfig

class AuthRepository {

    private val apiService = ApiConfig.apiService

    suspend fun login(
        email: String,
        password: String
    ): AuthResponse {
        val response = apiService.login(
            LoginRequest(email, password)
        )

        if (response.isSuccessful) {
            return response.body()
                ?: throw Exception("Respons login kosong")
        }

        throw Exception("Login gagal (${response.code()})")
    }

    suspend fun register(
        username: String,
        email: String,
        password: String
    ): String {
        val response = apiService.register(
            RegisterRequest(username, email, password)
        )

        if (response.isSuccessful) {
            return response.body()?.message
                ?: "Registrasi berhasil"
        }

        throw Exception("Registrasi gagal (${response.code()})")
    }
}
