package com.example.tugasakhir.repositori

import com.example.tugasakhir.apiservice.RetrofitClient
import com.example.tugasakhir.modeldata.SukuCadangRequest

class SukuCadangRepository {

    private val apiService = RetrofitClient.instance

    suspend fun getAllSukuCadang() = apiService.getAllSukuCadang()

    suspend fun getSukuCadangById(id: Int) = apiService.getSukuCadangById(id)

    suspend fun createSukuCadang(
        kodeSukuCadang: String,
        namaSukuCadang: String,
        merk: String,
        tipeAc: String,
        stok: Int,
        hargaSatuan: Double,
        lokasiRak: String,
        tanggalMasuk: String
    ) = apiService.createSukuCadang(
        SukuCadangRequest(
            kode_suku_cadang = kodeSukuCadang,
            nama_suku_cadang = namaSukuCadang,
            merk = merk,
            tipe_ac = tipeAc,
            stok = stok,
            harga_satuan = hargaSatuan,
            lokasi_rak = lokasiRak,
            tanggal_masuk = tanggalMasuk
        )
    )

    suspend fun updateSukuCadang(
        id: Int,
        kodeSukuCadang: String,
        namaSukuCadang: String,
        merk: String,
        tipeAc: String,
        stok: Int,
        hargaSatuan: Double,
        lokasiRak: String,
        tanggalMasuk: String
    ) = apiService.updateSukuCadang(
        SukuCadangRequest(
            id_suku_cadang = id,
            kode_suku_cadang = kodeSukuCadang,
            nama_suku_cadang = namaSukuCadang,
            merk = merk,
            tipe_ac = tipeAc,
            stok = stok,
            harga_satuan = hargaSatuan,
            lokasi_rak = lokasiRak,
            tanggal_masuk = tanggalMasuk
        )
    )

    suspend fun deleteSukuCadang(id: Int) =
        apiService.deleteSukuCadang(mapOf("id_suku_cadang" to id))

    suspend fun searchSukuCadang(keyword: String) =
        apiService.searchSukuCadang(keyword)
}