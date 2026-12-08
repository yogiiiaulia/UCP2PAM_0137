
package com.example.ternakku.data.remote

import com.example.ternakku.data.model.ApiResponse
import com.example.ternakku.data.model.AuthResponse
import com.example.ternakku.data.model.Hewan
import com.example.ternakku.data.model.HewanRequest
import com.example.ternakku.data.model.LoginRequest
import com.example.ternakku.data.model.MessageResponse
import com.example.ternakku.data.model.RegisterRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ApiService {

    @POST("api/v1/auth/login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<AuthResponse>

    @POST("api/v1/auth/register")
    suspend fun register(
        @Body request: RegisterRequest
    ): Response<MessageResponse>

    @GET("api/v1/hewan")
    suspend fun getHewan(
        @Header("Authorization") token: String
    ): Response<ApiResponse<List<Hewan>>>

    @GET("api/v1/hewan/{id}")
    suspend fun getHewanById(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): Response<ApiResponse<Hewan>>

    @POST("api/v1/hewan")
    suspend fun tambahHewan(
        @Header("Authorization") token: String,
        @Body request: HewanRequest
    ): Response<ApiResponse<Hewan>>

    @PUT("api/v1/hewan/{id}")
    suspend fun editHewan(
        @Header("Authorization") token: String,
        @Path("id") id: Int,
        @Body request: HewanRequest
    ): Response<ApiResponse<Hewan>>

    @DELETE("api/v1/hewan/{id}")
    suspend fun hapusHewan(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): Response<MessageResponse>
}
