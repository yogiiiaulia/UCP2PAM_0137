
package com.example.ternakku.data.remote

import com.example.ternakku.data.model.ApiResponse
import com.example.ternakku.data.model.Hewan
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Header

interface ApiService {

    @GET("api/v1/hewan")
    suspend fun getHewan(
        @Header("Authorization") token: String
    ): Response<ApiResponse<List<Hewan>>>
}
