
package com.example.ternakku.data.repository

import com.example.ternakku.data.model.Hewan
import com.example.ternakku.data.model.HewanRequest
import com.example.ternakku.data.remote.ApiConfig

class HewanRepository {

    private val apiService = ApiConfig.apiService

    suspend fun getHewan(token: String): List<Hewan> {
        val response = apiService.getHewan(token)

        if (response.isSuccessful) {
            return response.body()?.data ?: emptyList()
        }

        throw Exception("Gagal mengambil data (${response.code()})")
    }

    suspend fun tambahHewan(
        token: String,
        request: HewanRequest
    ): String {
        val response = apiService.tambahHewan(token, request)

        if (response.isSuccessful) {
            return response.body()?.message ?: "Data berhasil ditambahkan"
        }

        throw Exception("Gagal menambahkan data (${response.code()})")
    }

    suspend fun editHewan(
        token: String,
        id: Int,
        request: HewanRequest
    ): String {
        val response = apiService.editHewan(token, id, request)

        if (response.isSuccessful) {
            return response.body()?.message ?: "Data berhasil diperbarui"
        }

        throw Exception("Gagal memperbarui data (${response.code()})")
    }

    suspend fun hapusHewan(
        token: String,
        id: Int
    ): String {
        val response = apiService.hapusHewan(token, id)

        if (response.isSuccessful) {
            return response.body()?.message ?: "Data berhasil dihapus"
        }

        throw Exception("Gagal menghapus data (${response.code()})")
    }
}
