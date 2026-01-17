package com.example.tugasakhir.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tugasakhir.modeldata.ApiResponse
import com.example.tugasakhir.modeldata.DataRiwayat
import com.example.tugasakhir.repositori.RiwayatRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class RiwayatUiState {
    object Idle : RiwayatUiState()
    object Loading : RiwayatUiState()
    data class Success(val data: List<DataRiwayat>) : RiwayatUiState()
    data class Error(val message: String) : RiwayatUiState()
}

sealed class RiwayatDetailUiState {
    object Idle : RiwayatDetailUiState()
    object Loading : RiwayatDetailUiState()
    data class Success(val data: DataRiwayat) : RiwayatDetailUiState()
    data class Error(val message: String) : RiwayatDetailUiState()
}

class RiwayatViewModel(private val repository: RiwayatRepository) : ViewModel() {

    // State for list
    private val _uiState = MutableStateFlow<RiwayatUiState>(RiwayatUiState.Idle)
    val uiState: StateFlow<RiwayatUiState> = _uiState.asStateFlow()

    // State for detail
    private val _detailState = MutableStateFlow<RiwayatDetailUiState>(RiwayatDetailUiState.Idle)
    val detailState: StateFlow<RiwayatDetailUiState> = _detailState.asStateFlow()

    // State for CRUD operations
    private val _operationResult = MutableStateFlow<Result<ApiResponse<Nothing>>?>(null)
    val operationResult: StateFlow<Result<ApiResponse<Nothing>>?> = _operationResult.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    // Get all riwayat
    fun getAllRiwayat() {
        viewModelScope.launch {
            _uiState.value = RiwayatUiState.Loading
            try {
                val response = repository.getAllRiwayat()
                if (response.isSuccessful && response.body() != null) {
                    val body = response.body()!!
                    if (body.success) {
                        _uiState.value = RiwayatUiState.Success(body.data ?: emptyList())
                    } else {
                        _uiState.value = RiwayatUiState.Error(body.message)
                    }
                } else {
                    _uiState.value = RiwayatUiState.Error("Gagal memuat data riwayat")
                }
            } catch (e: Exception) {
                _uiState.value = RiwayatUiState.Error(e.message ?: "Terjadi kesalahan")
            }
        }
    }

    // Get riwayat by ID
    fun getRiwayatById(id: Int) {
        viewModelScope.launch {
            _detailState.value = RiwayatDetailUiState.Loading
            try {
                val response = repository.getRiwayatById(id)
                if (response.isSuccessful && response.body() != null) {
                    val body = response.body()!!
                    if (body.success && body.data != null) {
                        _detailState.value = RiwayatDetailUiState.Success(body.data)
                    } else {
                        _detailState.value = RiwayatDetailUiState.Error(body.message)
                    }
                } else {
                    _detailState.value = RiwayatDetailUiState.Error("Gagal memuat detail riwayat")
                }
            } catch (e: Exception) {
                _detailState.value = RiwayatDetailUiState.Error(e.message ?: "Terjadi kesalahan")
            }
        }
    }

    // Create riwayat
    fun createRiwayat(
        idPembeli: Int,
        idSukuCadang: Int,
        jumlah: Int,
        hargaSatuan: Double,
        totalHarga: Double,
        status: String,
        catatan: String
    ) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = repository.createRiwayat(
                    idPembeli, idSukuCadang, jumlah, hargaSatuan, totalHarga, status, catatan
                )
                if (response.isSuccessful && response.body() != null) {
                    _operationResult.value = Result.success(response.body()!!)
                } else {
                    _operationResult.value = Result.failure(
                        Exception(response.errorBody()?.string() ?: "Gagal menambah transaksi")
                    )
                }
            } catch (e: Exception) {
                _operationResult.value = Result.failure(e)
            } finally {
                _isLoading.value = false
            }
        }
    }

    // Delete riwayat
    fun deleteRiwayat(id: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = repository.deleteRiwayat(id)
                if (response.isSuccessful && response.body() != null) {
                    _operationResult.value = Result.success(response.body()!!)
                } else {
                    _operationResult.value = Result.failure(
                        Exception(response.errorBody()?.string() ?: "Gagal menghapus transaksi")
                    )
                }
            } catch (e: Exception) {
                _operationResult.value = Result.failure(e)
            } finally {
                _isLoading.value = false
            }
        }
    }

    // Search riwayat
    fun searchRiwayat(keyword: String) {
        viewModelScope.launch {
            _uiState.value = RiwayatUiState.Loading
            try {
                val response = repository.searchRiwayat(keyword)
                if (response.isSuccessful && response.body() != null) {
                    val body = response.body()!!
                    if (body.success) {
                        _uiState.value = RiwayatUiState.Success(body.data ?: emptyList())
                    } else {
                        _uiState.value = RiwayatUiState.Error(body.message)
                    }
                } else {
                    _uiState.value = RiwayatUiState.Error("Gagal mencari riwayat")
                }
            } catch (e: Exception) {
                _uiState.value = RiwayatUiState.Error(e.message ?: "Terjadi kesalahan")
            }
        }
    }

    fun resetOperationResult() {
        _operationResult.value = null
    }

    fun resetDetailState() {
        _detailState.value = RiwayatDetailUiState.Idle
    }
}
