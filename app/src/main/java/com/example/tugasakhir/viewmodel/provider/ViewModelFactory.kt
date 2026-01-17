package com.example.tugasakhir.viewmodel.provider

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.tugasakhir.repositori.AuthRepository
import com.example.tugasakhir.repositori.PembeliRepository
import com.example.tugasakhir.repositori.RiwayatRepository
import com.example.tugasakhir.repositori.SukuCadangRepository
import com.example.tugasakhir.viewmodel.PembeliViewModel
import com.example.tugasakhir.viewmodel.RiwayatViewModel
import com.example.tugasakhir.viewmodel.AuthViewModel
import com.example.tugasakhir.viewmodel.SukuCadangViewModel

class ViewModelFactory(
    private val authRepository: AuthRepository? = null,
    private val sukuCadangRepository: SukuCadangRepository? = null,
    private val pembeliRepository: PembeliRepository? = null,
    private val riwayatRepository: RiwayatRepository? = null // TAMBAHKAN INI
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(AuthViewModel::class.java) -> {
                AuthViewModel(authRepository!!) as T
            }
            modelClass.isAssignableFrom(PembeliViewModel::class.java) -> {
                PembeliViewModel(pembeliRepository!!) as T
            }
            modelClass.isAssignableFrom(SukuCadangViewModel::class.java) -> {
                SukuCadangViewModel(sukuCadangRepository!!) as T
            }
            modelClass.isAssignableFrom(RiwayatViewModel::class.java) -> {
                RiwayatViewModel(riwayatRepository!!) as T
            }
            else -> throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }
}