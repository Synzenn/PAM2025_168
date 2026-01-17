package com.example.tugasakhir.repositori

import com.example.tugasakhir.apiservice.RetrofitClient
import com.example.tugasakhir.modeldata.RiwayatRequest

class RiwayatRepository {

    private val apiService = RetrofitClient.instance

    suspend fun getAllRiwayat() = apiService.getAllRiwayat()

    suspend fun getRiwayatById(id: Int) = apiService.getRiwayatById(id)

    suspend fun createRiwayat(
        idPembeli: Int,
        idSukuCadang: Int,
        jumlah: Int,
        hargaSatuan: Double,
        totalHarga: Double,
        status: String,
        catatan: String
    ) = apiService.createRiwayat(
        RiwayatRequest(
            id_pembeli = idPembeli,
            id_suku_cadang = idSukuCadang,
            jumlah = jumlah,
            harga_satuan = hargaSatuan,
            total_harga = totalHarga,
            status = status,
            catatan = catatan
        )
    )

    suspend fun deleteRiwayat(id: Int) =
        apiService.deleteRiwayat(mapOf("id_riwayat" to id))

    suspend fun searchRiwayat(keyword: String) =
        apiService.searchRiwayat(keyword)
}