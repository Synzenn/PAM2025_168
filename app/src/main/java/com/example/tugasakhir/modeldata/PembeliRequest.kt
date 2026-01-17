package com.example.tugasakhir.modeldata

data class PembeliRequest(
    val id_pembeli: Int? = null,
    val nama_bengkel: String,
    val nama_pemilik: String,
    val alamat: String,
    val no_telepon: String,
    val email: String
)