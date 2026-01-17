package com.example.tugasakhir.utils

object ProductHelper {

    // Kategori Suku Cadang AC Mobil
    data class Kategori(
        val nama: String,
        val prefix: String,
        val icon: String
    )

    val kategoriList = listOf(
        Kategori("Kompresor", "CMP", "🔩"),
        Kategori("Evaporator", "EVP", "❄️"),
        Kategori("Condenser/Kondensor", "CND", "🌡️"),
        Kategori("Filter AC", "FLT", "🔍"),
        Kategori("Blower Motor", "BLW", "💨"),
        Kategori("Freon/Refrigerant", "FRN", "🧪"),
        Kategori("Selang AC", "SLG", "🔗"),
        Kategori("Expansion Valve", "EXP", "🔧"),
        Kategori("Magnetic Clutch", "MCL", "🧲"),
        Kategori("Belt/V-Belt", "BLT", "⚙️"),
        Kategori("Lain-lain", "GEN", "📦")
    )

    fun getKategoriByPrefix(prefix: String): Kategori? {
        return kategoriList.find { it.prefix == prefix }
    }

    fun getKategoriByName(nama: String): Kategori? {
        return kategoriList.find {
            it.nama.equals(nama, ignoreCase = true) ||
                    nama.contains(it.nama.split("/").first(), ignoreCase = true)
        }
    }

    // Merk AC Mobil (Aftermarket & OEM)
    val merkList = listOf(
        // Merk Jepang
        "Denso",
        "Sanden",
        "Panasonic",
        "Mitsubishi Heavy Industries",
        "Zexel",

        // Merk Eropa
        "Valeo",
        "Behr",
        "Mahle",

        // Merk Korea
        "Halla",
        "Hanon Systems",

        // Merk China/Universal
        "Universal",
        "Aftermarket",
        "OEM",

        // Brand Populer
        "NRF",
        "Delphi",
        "Nissens",
        "Four Seasons",

        // Lainnya
        "Lain-lain"
    )

    // Tipe AC berdasarkan Mobil Populer di Indonesia
    val tipeAcList = listOf(
        // Universal
        "Universal",

        // Toyota
        "Toyota Avanza/Xenia",
        "Toyota Innova",
        "Toyota Fortuner",
        "Toyota Rush",
        "Toyota Agya/Ayla",
        "Toyota Yaris",
        "Toyota Camry",
        "Toyota Alphard/Vellfire",

        // Honda
        "Honda Brio",
        "Honda Jazz",
        "Honda Mobilio",
        "Honda BR-V",
        "Honda CR-V",
        "Honda Civic",
        "Honda Accord",
        "Honda HR-V",

        // Mitsubishi
        "Mitsubishi Xpander",
        "Mitsubishi Pajero Sport",
        "Mitsubishi Outlander",
        "Mitsubishi Mirage",

        // Suzuki
        "Suzuki Ertiga",
        "Suzuki APV",
        "Suzuki Baleno",
        "Suzuki Ignis",
        "Suzuki Swift",

        // Daihatsu
        "Daihatsu Terios",
        "Daihatsu Luxio",
        "Daihatsu Sigra",
        "Daihatsu Sirion",

        // Nissan
        "Nissan Grand Livina",
        "Nissan X-Trail",
        "Nissan Serena",

        // Mazda
        "Mazda CX-5",
        "Mazda 2",
        "Mazda 3",

        // Lainnya
        "Lain-lain"
    )

    /**
     * Generate kode suku cadang otomatis
     * Format: PREFIX-NUMBER (contoh: CMP-001, EVP-015)
     */
    fun generateKodeSukuCadang(
        kategori: Kategori,
        existingCodes: List<String>
    ): String {
        val prefix = kategori.prefix

        // Filter kode yang sama prefix-nya
        val samePrefixCodes = existingCodes.filter { it.startsWith(prefix) }

        // Ambil nomor terbesar
        val maxNumber = samePrefixCodes.mapNotNull { code ->
            code.substringAfter("-").toIntOrNull()
        }.maxOrNull() ?: 0

        // Generate nomor baru
        val newNumber = maxNumber + 1

        // Format dengan leading zeros (3 digit)
        return "$prefix-${newNumber.toString().padStart(3, '0')}"
    }

    /**
     * Parse kode untuk mendapatkan kategori
     */
    fun parseKodeToKategori(kode: String): Kategori? {
        val prefix = kode.substringBefore("-")
        return getKategoriByPrefix(prefix)
    }
}