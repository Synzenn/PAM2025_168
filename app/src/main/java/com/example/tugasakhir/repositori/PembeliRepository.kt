package com.example.tugasakhir.repositori

import com.example.tugasakhir.apiservice.RetrofitClient
import com.example.tugasakhir.modeldata.PembeliRequest

class PembeliRepository {

    private val apiService = RetrofitClient.instance

    suspend fun getAllPembeli() = apiService.getAllPembeli()

    suspend fun getPembeliById(id: Int) = apiService.getPembeliById(id)

    suspend fun createPembeli(
        namaBengkel: String,
        namaPemilik: String,
        alamat: String,
        noTelepon: String,
        email: String
    ) = apiService.createPembeli(
        PembeliRequest(
            nama_bengkel = namaBengkel,
            nama_pemilik = namaPemilik,
            alamat = alamat,
            no_telepon = noTelepon,
            email = email
        )
    )

    suspend fun updatePembeli(
        id: Int,
        namaBengkel: String,
        namaPemilik: String,
        alamat: String,
        noTelepon: String,
        email: String
    ) = apiService.updatePembeli(
        PembeliRequest(
            id_pembeli = id,
            nama_bengkel = namaBengkel,
            nama_pemilik = namaPemilik,
            alamat = alamat,
            no_telepon = noTelepon,
            email = email
        )
    )

    suspend fun deletePembeli(id: Int) =
        apiService.deletePembeli(mapOf("id_pembeli" to id))

    suspend fun searchPembeli(keyword: String) =
        apiService.searchPembeli(keyword)
}