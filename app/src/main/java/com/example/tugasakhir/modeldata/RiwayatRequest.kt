package com.example.tugasakhir.modeldata

data class RiwayatRequest(
    val id_riwayat: Int? = null,
    val id_pembeli: Int,
    val id_suku_cadang: Int,
    val jumlah: Int,
    val harga_satuan: Double,
    val total_harga: Double,
    val status: String = "Lunas",
    val catatan: String = ""
)