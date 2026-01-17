package com.example.tugasakhir.modeldata


import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class DataAdmin(
    val id_admin: Int = 0,
    val username: String = "",
    val email: String = "",
    val tanggal_dibuat: String = ""
) : Parcelable