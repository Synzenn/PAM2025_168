package com.example.tugasakhir.modeldata

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class DataPembeli(
    val id_pembeli: Int = 0,
    val nama_bengkel: String = "",
    val nama_pemilik: String = "",
    val alamat: String = "",
    val no_telepon: String = "",
    val email: String = "",
    val tanggal_registrasi: String = ""
) : Parcelable