package com.example.tugasakhir.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tugasakhir.modeldata.ApiResponse
import com.example.tugasakhir.modeldata.DataSukuCadang
import com.example.tugasakhir.repositori.SukuCadangRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class SukuCadangUiState {
    object Idle : SukuCadangUiState()
    object Loading : SukuCadangUiState()
    data class Success(val data: List<DataSukuCadang>) : SukuCadangUiState()
    data class Error(val message: String) : SukuCadangUiState()
}

sealed class SukuCadangDetailUiState {
    object Idle : SukuCadangDetailUiState()
    object Loading : SukuCadangDetailUiState()
    data class Success(val data: DataSukuCadang) : SukuCadangDetailUiState()
    data class Error(val message: String) : SukuCadangDetailUiState()
}

class SukuCadangViewModel(private val repository: SukuCadangRepository) : ViewModel() {

    // State for list
    private val _uiState = MutableStateFlow<SukuCadangUiState>(SukuCadangUiState.Idle)
    val uiState: StateFlow<SukuCadangUiState> = _uiState.asStateFlow()

    // State for detail
    private val _detailState = MutableStateFlow<SukuCadangDetailUiState>(SukuCadangDetailUiState.Idle)
    val detailState: StateFlow<SukuCadangDetailUiState> = _detailState.asStateFlow()

    // State for CRUD operations
    private val _operationResult = MutableStateFlow<Result<ApiResponse<Nothing>>?>(null)
    val operationResult: StateFlow<Result<ApiResponse<Nothing>>?> = _operationResult.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    // Get all suku cadang
    fun getAllSukuCadang() {
        viewModelScope.launch {
            _uiState.value = SukuCadangUiState.Loading
            try {
                val response = repository.getAllSukuCadang()
                if (response.isSuccessful && response.body() != null) {
                    val body = response.body()!!
                    if (body.success) {
                        _uiState.value = SukuCadangUiState.Success(body.data ?: emptyList())
                    } else {
                        _uiState.value = SukuCadangUiState.Error(body.message)
                    }
                } else {
                    _uiState.value = SukuCadangUiState.Error("Gagal memuat data suku cadang")
                }
            } catch (e: Exception) {
                _uiState.value = SukuCadangUiState.Error(e.message ?: "Terjadi kesalahan")
            }
        }
    }

    // Get suku cadang by ID
    fun getSukuCadangById(id: Int) {
        viewModelScope.launch {
            _detailState.value = SukuCadangDetailUiState.Loading
            try {
                val response = repository.getSukuCadangById(id)
                if (response.isSuccessful && response.body() != null) {
                    val body = response.body()!!
                    if (body.success && body.data != null) {
                        _detailState.value = SukuCadangDetailUiState.Success(body.data)
                    } else {
                        _detailState.value = SukuCadangDetailUiState.Error(body.message)
                    }
                } else {
                    _detailState.value = SukuCadangDetailUiState.Error("Gagal memuat detail suku cadang")
                }
            } catch (e: Exception) {
                _detailState.value = SukuCadangDetailUiState.Error(e.message ?: "Terjadi kesalahan")
            }
        }
    }

    // Create suku cadang
    fun createSukuCadang(
        kodeSukuCadang: String,
        namaSukuCadang: String,
        merk: String,
        tipeAc: String,
        stok: Int,
        hargaSatuan: Double,
        lokasiRak: String,
        tanggalMasuk: String
    ) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = repository.createSukuCadang(
                    kodeSukuCadang, namaSukuCadang, merk, tipeAc, stok, hargaSatuan, lokasiRak, tanggalMasuk
                )
                if (response.isSuccessful && response.body() != null) {
                    _operationResult.value = Result.success(response.body()!!)
                } else {
                    _operationResult.value = Result.failure(
                        Exception(response.errorBody()?.string() ?: "Gagal menambah suku cadang")
                    )
                }
            } catch (e: Exception) {
                _operationResult.value = Result.failure(e)
            } finally {
                _isLoading.value = false
            }
        }
    }

    // Update suku cadang
    fun updateSukuCadang(
        id: Int,
        kodeSukuCadang: String,
        namaSukuCadang: String,
        merk: String,
        tipeAc: String,
        stok: Int,
        hargaSatuan: Double,
        lokasiRak: String,
        tanggalMasuk: String
    ) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = repository.updateSukuCadang(
                    id, kodeSukuCadang, namaSukuCadang, merk, tipeAc, stok, hargaSatuan, lokasiRak, tanggalMasuk
                )
                if (response.isSuccessful && response.body() != null) {
                    _operationResult.value = Result.success(response.body()!!)
                } else {
                    _operationResult.value = Result.failure(
                        Exception(response.errorBody()?.string() ?: "Gagal mengupdate suku cadang")
                    )
                }
            } catch (e: Exception) {
                _operationResult.value = Result.failure(e)
            } finally {
                _isLoading.value = false
            }
        }
    }

    // Delete suku cadang
    fun deleteSukuCadang(id: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = repository.deleteSukuCadang(id)
                if (response.isSuccessful && response.body() != null) {
                    _operationResult.value = Result.success(response.body()!!)
                } else {
                    _operationResult.value = Result.failure(
                        Exception(response.errorBody()?.string() ?: "Gagal menghapus suku cadang")
                    )
                }
            } catch (e: Exception) {
                _operationResult.value = Result.failure(e)
            } finally {
                _isLoading.value = false
            }
        }
    }

    // Search suku cadang
    fun searchSukuCadang(keyword: String) {
        viewModelScope.launch {
            _uiState.value = SukuCadangUiState.Loading
            try {
                val response = repository.searchSukuCadang(keyword)
                if (response.isSuccessful && response.body() != null) {
                    val body = response.body()!!
                    if (body.success) {
                        _uiState.value = SukuCadangUiState.Success(body.data ?: emptyList())
                    } else {
                        _uiState.value = SukuCadangUiState.Error(body.message)
                    }
                } else {
                    _uiState.value = SukuCadangUiState.Error("Gagal mencari suku cadang")
                }
            } catch (e: Exception) {
                _uiState.value = SukuCadangUiState.Error(e.message ?: "Terjadi kesalahan")
            }
        }
    }

    fun resetOperationResult() {
        _operationResult.value = null
    }

    fun resetDetailState() {
        _detailState.value = SukuCadangDetailUiState.Idle
    }
}