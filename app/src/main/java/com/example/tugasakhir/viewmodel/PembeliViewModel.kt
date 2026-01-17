package com.example.tugasakhir.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tugasakhir.modeldata.ApiResponse
import com.example.tugasakhir.modeldata.DataPembeli
import com.example.tugasakhir.repositori.PembeliRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class PembeliUiState {
    object Idle : PembeliUiState()
    object Loading : PembeliUiState()
    data class Success(val data: List<DataPembeli>) : PembeliUiState()
    data class Error(val message: String) : PembeliUiState()
}

sealed class PembeliDetailUiState {
    object Idle : PembeliDetailUiState()
    object Loading : PembeliDetailUiState()
    data class Success(val data: DataPembeli) : PembeliDetailUiState()
    data class Error(val message: String) : PembeliDetailUiState()
}

class PembeliViewModel(private val repository: PembeliRepository) : ViewModel() {

    // State for list
    private val _uiState = MutableStateFlow<PembeliUiState>(PembeliUiState.Idle)
    val uiState: StateFlow<PembeliUiState> = _uiState.asStateFlow()

    // State for detail
    private val _detailState = MutableStateFlow<PembeliDetailUiState>(PembeliDetailUiState.Idle)
    val detailState: StateFlow<PembeliDetailUiState> = _detailState.asStateFlow()

    // State for CRUD operations
    private val _operationResult = MutableStateFlow<Result<ApiResponse<Nothing>>?>(null)
    val operationResult: StateFlow<Result<ApiResponse<Nothing>>?> = _operationResult.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    // Get all pembeli
    fun getAllPembeli() {
        viewModelScope.launch {
            _uiState.value = PembeliUiState.Loading
            try {
                val response = repository.getAllPembeli()
                if (response.isSuccessful && response.body() != null) {
                    val body = response.body()!!
                    if (body.success) {
                        _uiState.value = PembeliUiState.Success(body.data ?: emptyList())
                    } else {
                        _uiState.value = PembeliUiState.Error(body.message)
                    }
                } else {
                    _uiState.value = PembeliUiState.Error("Gagal memuat data pembeli")
                }
            } catch (e: Exception) {
                _uiState.value = PembeliUiState.Error(e.message ?: "Terjadi kesalahan")
            }
        }
    }

    // Get pembeli by ID
    fun getPembeliById(id: Int) {
        viewModelScope.launch {
            _detailState.value = PembeliDetailUiState.Loading
            try {
                val response = repository.getPembeliById(id)
                if (response.isSuccessful && response.body() != null) {
                    val body = response.body()!!
                    if (body.success && body.data != null) {
                        _detailState.value = PembeliDetailUiState.Success(body.data)
                    } else {
                        _detailState.value = PembeliDetailUiState.Error(body.message)
                    }
                } else {
                    _detailState.value = PembeliDetailUiState.Error("Gagal memuat detail pembeli")
                }
            } catch (e: Exception) {
                _detailState.value = PembeliDetailUiState.Error(e.message ?: "Terjadi kesalahan")
            }
        }
    }

    // Create pembeli
    fun createPembeli(
        namaBengkel: String,
        namaPemilik: String,
        alamat: String,
        noTelepon: String,
        email: String
    ) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = repository.createPembeli(
                    namaBengkel, namaPemilik, alamat, noTelepon, email
                )
                if (response.isSuccessful && response.body() != null) {
                    _operationResult.value = Result.success(response.body()!!)
                } else {
                    _operationResult.value = Result.failure(
                        Exception(response.errorBody()?.string() ?: "Gagal menambah pembeli")
                    )
                }
            } catch (e: Exception) {
                _operationResult.value = Result.failure(e)
            } finally {
                _isLoading.value = false
            }
        }
    }

    // Update pembeli
    fun updatePembeli(
        id: Int,
        namaBengkel: String,
        namaPemilik: String,
        alamat: String,
        noTelepon: String,
        email: String
    ) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = repository.updatePembeli(
                    id, namaBengkel, namaPemilik, alamat, noTelepon, email
                )
                if (response.isSuccessful && response.body() != null) {
                    _operationResult.value = Result.success(response.body()!!)
                } else {
                    _operationResult.value = Result.failure(
                        Exception(response.errorBody()?.string() ?: "Gagal mengupdate pembeli")
                    )
                }
            } catch (e: Exception) {
                _operationResult.value = Result.failure(e)
            } finally {
                _isLoading.value = false
            }
        }
    }

    // Delete pembeli
    fun deletePembeli(id: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = repository.deletePembeli(id)
                if (response.isSuccessful && response.body() != null) {
                    _operationResult.value = Result.success(response.body()!!)
                } else {
                    _operationResult.value = Result.failure(
                        Exception(response.errorBody()?.string() ?: "Gagal menghapus pembeli")
                    )
                }
            } catch (e: Exception) {
                _operationResult.value = Result.failure(e)
            } finally {
                _isLoading.value = false
            }
        }
    }

    // Search pembeli
    fun searchPembeli(keyword: String) {
        viewModelScope.launch {
            _uiState.value = PembeliUiState.Loading
            try {
                val response = repository.searchPembeli(keyword)
                if (response.isSuccessful && response.body() != null) {
                    val body = response.body()!!
                    if (body.success) {
                        _uiState.value = PembeliUiState.Success(body.data ?: emptyList())
                    } else {
                        _uiState.value = PembeliUiState.Error(body.message)
                    }
                } else {
                    _uiState.value = PembeliUiState.Error("Gagal mencari pembeli")
                }
            } catch (e: Exception) {
                _uiState.value = PembeliUiState.Error(e.message ?: "Terjadi kesalahan")
            }
        }
    }

    fun resetOperationResult() {
        _operationResult.value = null
    }

    fun resetDetailState() {
        _detailState.value = PembeliDetailUiState.Idle
    }
}