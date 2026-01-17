package com.example.tugasakhir.modeldata

data class SukuCadangRequest(
    val id_suku_cadang: Int? = null,
    val kode_suku_cadang: String,
    val nama_suku_cadang: String,
    val merk: String,
    val tipe_ac: String,
    val stok: Int,
    val harga_satuan: Double,
    val lokasi_rak: String,
    val tanggal_masuk: String
)