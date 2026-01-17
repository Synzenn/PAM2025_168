package com.example.tugasakhir.utils

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Warning
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

object StokHelper {

    // Threshold stok
    const val STOK_HABIS = 0
    const val STOK_KRITIS = 5
    const val STOK_RENDAH = 10

    data class StokStatus(
        val level: StokLevel,
        val color: Color,
        val icon: ImageVector,
        val label: String,
        val description: String
    )

    enum class StokLevel {
        HABIS, KRITIS, RENDAH, AMAN
    }

    fun getStokStatus(stok: Int): StokStatus {
        return when {
            stok == STOK_HABIS -> StokStatus(
                level = StokLevel.HABIS,
                color = Color(0xFFD32F2F), // Red
                icon = Icons.Default.Warning,
                label = "Habis",
                description = "Stok kosong! Segera restock"
            )
            stok < STOK_KRITIS -> StokStatus(
                level = StokLevel.KRITIS,
                color = Color(0xFFF57C00), // Orange
                icon = Icons.Default.Error,
                label = "Kritis",
                description = "Stok sangat rendah"
            )
            stok < STOK_RENDAH -> StokStatus(
                level = StokLevel.RENDAH,
                color = Color(0xFFFBC02D), // Yellow/Amber
                icon = Icons.Default.Info,
                label = "Rendah",
                description = "Perlu restock segera"
            )
            else -> StokStatus(
                level = StokLevel.AMAN,
                color = Color(0xFF388E3C), // Green
                icon = Icons.Default.CheckCircle,
                label = "Aman",
                description = "Stok mencukupi"
            )
        }
    }
}