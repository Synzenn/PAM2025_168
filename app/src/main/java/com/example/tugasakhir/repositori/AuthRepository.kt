package com.example.tugasakhir.repositori

import com.example.tugasakhir.apiservice.RetrofitClient
import com.example.tugasakhir.modeldata.LoginRequest
import com.example.tugasakhir.modeldata.RegisterRequest

class AuthRepository {

    private val apiService = RetrofitClient.instance

    suspend fun login(username: String, password: String) =  // Changed parameter
        apiService.login(LoginRequest(username, password))

    suspend fun register(username: String, email: String, password: String) =
        apiService.register(RegisterRequest(username, email, password))
}