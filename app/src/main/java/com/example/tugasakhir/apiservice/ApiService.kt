package com.example.tugasakhir.apiservice

import com.example.tugasakhir.modeldata.*
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    // ===== AUTH ENDPOINTS =====
    @POST("api/login.php")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<ApiResponse<DataAdmin>>

    @POST("api/register.php")
    suspend fun register(
        @Body request: RegisterRequest
    ): Response<ApiResponse<Nothing>>

    // ===== PEMBELI ENDPOINTS =====
    @GET("api/pembeli/read.php")
    suspend fun getAllPembeli(): Response<ApiResponse<List<DataPembeli>>>

    @GET("api/pembeli/read_one.php")
    suspend fun getPembeliById(
        @Query("id") id: Int
    ): Response<ApiResponse<DataPembeli>>

    @POST("api/pembeli/create.php")
    suspend fun createPembeli(
        @Body request: PembeliRequest
    ): Response<ApiResponse<Nothing>>

    @PUT("api/pembeli/update.php")
    suspend fun updatePembeli(
        @Body request: PembeliRequest
    ): Response<ApiResponse<Nothing>>

    @HTTP(method = "DELETE", path = "api/pembeli/delete.php", hasBody = true)
    suspend fun deletePembeli(
        @Body request: Map<String, Int>
    ): Response<ApiResponse<Nothing>>

    @GET("api/pembeli/search.php")
    suspend fun searchPembeli(
        @Query("keyword") keyword: String
    ): Response<ApiResponse<List<DataPembeli>>>

    // ===== SUKU CADANG ENDPOINTS =====
    @GET("api/suku_cadang/read.php")
    suspend fun getAllSukuCadang(): Response<ApiResponse<List<DataSukuCadang>>>

    @GET("api/suku_cadang/read_one.php")
    suspend fun getSukuCadangById(
        @Query("id") id: Int
    ): Response<ApiResponse<DataSukuCadang>>

    @POST("api/suku_cadang/create.php")
    suspend fun createSukuCadang(
        @Body request: SukuCadangRequest
    ): Response<ApiResponse<Nothing>>

    @PUT("api/suku_cadang/update.php")
    suspend fun updateSukuCadang(
        @Body request: SukuCadangRequest
    ): Response<ApiResponse<Nothing>>

    @HTTP(method = "DELETE", path = "api/suku_cadang/delete.php", hasBody = true)
    suspend fun deleteSukuCadang(
        @Body request: Map<String, Int>
    ): Response<ApiResponse<Nothing>>

    @GET("api/suku_cadang/search.php")
    suspend fun searchSukuCadang(
        @Query("keyword") keyword: String
    ): Response<ApiResponse<List<DataSukuCadang>>>

    @GET("api/riwayat/read.php")
    suspend fun getAllRiwayat(): Response<ApiResponse<List<DataRiwayat>>>

    @GET("api/riwayat/read_one.php")
    suspend fun getRiwayatById(
        @Query("id_riwayat") id: Int
    ): Response<ApiResponse<DataRiwayat>>

    @POST("api/riwayat/create.php")
    suspend fun createRiwayat(
        @Body request: RiwayatRequest
    ): Response<ApiResponse<Nothing>>

    @HTTP(method = "DELETE", path = "api/riwayat/delete.php", hasBody = true)
    suspend fun deleteRiwayat(
        @Body params: Map<String, Int>
    ): Response<ApiResponse<Nothing>>

    @GET("api/riwayat/search.php")
    suspend fun searchRiwayat(
        @Query("keyword") keyword: String
    ): Response<ApiResponse<List<DataRiwayat>>>
}