package com.example.tugasakhir.modeldata

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class DataRiwayat(
    val id_riwayat: Int = 0,
    val id_pembeli: Int = 0,
    val nama_bengkel: String = "",
    val nama_pemilik: String = "",
    val alamat: String = "",
    val no_telepon: String = "",
    val id_suku_cadang: Int = 0,
    val kode_suku_cadang: String = "",
    val nama_suku_cadang: String = "",
    val merk: String = "",
    val tipe_ac: String = "",
    val tanggal_transaksi: String? = null,  // ✅ NULLABLE!
    val jumlah: Int = 0,
    val harga_satuan: Double = 0.0,
    val total_harga: Double = 0.0,
    val status: String = "Lunas",
    val catatan: String = ""
) : Parcelable