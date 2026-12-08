
package com.example.ternakku.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiConfig {

    // Ganti IP ini dengan IPv4 laptop jika menggunakan HP fisik.
    // Contoh: http://192.168.1.10:3000/
    // Untuk emulator Android: http://10.0.2.2:3000/
    private const val BASE_URL = "http://10.0.2.2:3000/"

    val apiService: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}
