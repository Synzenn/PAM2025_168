package com.example.tugasakhir.uicontroller.route

interface DestinasiNavigasi {
    val route: String
    val titleRes: String
}

// Destinasi Login
object DestinasiLogin : DestinasiNavigasi {
    override val route = "login"
    override val titleRes = "Login"
}

// Destinasi Register
object DestinasiRegister : DestinasiNavigasi {
    override val route = "register"
    override val titleRes = "Register"
}

// Destinasi Dashboard/Home
object DestinasiHome : DestinasiNavigasi {
    override val route = "home"
    override val titleRes = "Dashboard"
}

// Destinasi Pembeli
object DestinasiPembeli : DestinasiNavigasi {
    override val route = "pembeli"
    override val titleRes = "Data Pembeli"
}

object DestinasiEntryPembeli : DestinasiNavigasi {
    override val route = "entry_pembeli"
    override val titleRes = "Tambah Pembeli"
}

object DestinasiDetailPembeli : DestinasiNavigasi {
    override val route = "detail_pembeli"
    override val titleRes = "Detail Pembeli"
    const val itemIdArg = "id"
    val routeWithArgs = "$route/{$itemIdArg}"
}

object DestinasiEditPembeli : DestinasiNavigasi {
    override val route = "edit_pembeli"
    override val titleRes = "Edit Pembeli"
    const val itemIdArg = "id"
    val routeWithArgs = "$route/{$itemIdArg}"
}

// Destinasi Suku Cadang
object DestinasiSukuCadang : DestinasiNavigasi {
    override val route = "suku_cadang"
    override val titleRes = "Data Suku Cadang"
}

object DestinasiEntrySukuCadang : DestinasiNavigasi {
    override val route = "entry_suku_cadang"
    override val titleRes = "Tambah Suku Cadang"
}

object DestinasiDetailSukuCadang : DestinasiNavigasi {
    override val route = "detail_suku_cadang"
    override val titleRes = "Detail Suku Cadang"
    const val itemIdArg = "id"
    val routeWithArgs = "$route/{$itemIdArg}"
}

object DestinasiEditSukuCadang : DestinasiNavigasi {
    override val route = "edit_suku_cadang"
    override val titleRes = "Edit Suku Cadang"
    const val itemIdArg = "id"
    val routeWithArgs = "$route/{$itemIdArg}"
}

// Destinasi Riwayat Penjualan
object DestinasiRiwayat : DestinasiNavigasi {
    override val route = "riwayat"
    override val titleRes = "Riwayat Penjualan"
}

object DestinasiEntryRiwayat : DestinasiNavigasi {
    override val route = "entry_riwayat"
    override val titleRes = "Tambah Riwayat"
}

object DestinasiDetailRiwayat : DestinasiNavigasi {
    override val route = "detail_riwayat"
    override val titleRes = "Detail Riwayat"
    const val itemIdArg = "id"
    val routeWithArgs = "$route/{$itemIdArg}"
}