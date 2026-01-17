package com.example.tugasakhir.modeldata

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class DataSukuCadang(
    val id_suku_cadang: Int = 0,
    val kode_suku_cadang: String = "",
    val nama_suku_cadang: String = "",
    val merk: String = "",
    val tipe_ac: String = "",
    val stok: Int = 0,
    val harga_satuan: Double = 0.0,
    val lokasi_rak: String = "",
    val tanggal_masuk: String = ""
) : Parcelable