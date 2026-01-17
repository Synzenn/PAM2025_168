package com.example.tugasakhir.view

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tugasakhir.repositori.SukuCadangRepository
import com.example.tugasakhir.utils.ProductHelper
import com.example.tugasakhir.view.components.CustomTextField
import com.example.tugasakhir.view.components.LoadingDialog
import com.example.tugasakhir.viewmodel.SukuCadangUiState
import com.example.tugasakhir.viewmodel.SukuCadangViewModel
import com.example.tugasakhir.viewmodel.provider.ViewModelFactory
import java.time.LocalDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EntrySukuCadangScreen(
    navigateBack: () -> Unit
) {
    val context = LocalContext.current
    val factory = remember { ViewModelFactory(sukuCadangRepository = SukuCadangRepository()) }
    val viewModel: SukuCadangViewModel = viewModel(factory = factory)

    var selectedKategori by remember { mutableStateOf<ProductHelper.Kategori?>(null) }
    var kodeSukuCadang by remember { mutableStateOf("") }
    var namaSukuCadang by remember { mutableStateOf("") }
    var selectedMerk by remember { mutableStateOf("") }
    var selectedTipeAc by remember { mutableStateOf("") }
    var stok by remember { mutableStateOf("") }
    var hargaSatuan by remember { mutableStateOf("") }
    var lokasiRak by remember { mutableStateOf("") }
    var tanggalMasuk by remember { mutableStateOf(LocalDate.now().toString()) }

    var kategoriError by remember { mutableStateOf(false) }
    var kodeSukuCadangError by remember { mutableStateOf(false) }
    var namaSukuCadangError by remember { mutableStateOf(false) }
    var merkError by remember { mutableStateOf(false) }
    var tipeAcError by remember { mutableStateOf(false) }
    var stokError by remember { mutableStateOf(false) }
    var hargaSatuanError by remember { mutableStateOf(false) }
    var lokasiRakError by remember { mutableStateOf(false) }

    var merkErrorMsg by remember { mutableStateOf("") }
    var tipeAcErrorMsg by remember { mutableStateOf("") }
    var hargaSatuanErrorMsg by remember { mutableStateOf("") }

    // Dropdown states
    var expandedKategori by remember { mutableStateOf(false) }

    val operationResult by viewModel.operationResult.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val uiState by viewModel.uiState.collectAsState()

    // Get existing codes for auto-generate
    val existingCodes = remember {
        when (val state = uiState) {
            is SukuCadangUiState.Success -> state.data.map { it.kode_suku_cadang }
            else -> emptyList()
        }
    }

    // Load all data to get existing codes
    LaunchedEffect(Unit) {
        viewModel.getAllSukuCadang()
    }

    // Handle operation result
    LaunchedEffect(operationResult) {
        operationResult?.let { result ->
            result.onSuccess { response ->
                if (response.success) {
                    Toast.makeText(
                        context,
                        "Suku cadang berhasil ditambahkan!",
                        Toast.LENGTH_SHORT
                    ).show()
                    navigateBack()
                } else {
                    Toast.makeText(context, response.message, Toast.LENGTH_LONG).show()
                }
            }
            result.onFailure { error ->
                Toast.makeText(
                    context,
                    "Error: ${error.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
            viewModel.resetOperationResult()
        }
    }

    LoadingDialog(isLoading = isLoading, message = "Menambahkan suku cadang...")

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Tambah Suku Cadang",
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = navigateBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Info Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Info,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Text(
                        text = "Pilih kategori terlebih dahulu, lalu kode akan di-generate otomatis",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // DROPDOWN KATEGORI
            ExposedDropdownMenuBox(
                expanded = expandedKategori,
                onExpandedChange = { expandedKategori = !expandedKategori }
            ) {
                OutlinedTextField(
                    value = selectedKategori?.let { "${it.icon} ${it.nama}" } ?: "",
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Kategori Produk") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedKategori) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(),
                    isError = kategoriError,
                    supportingText = if (kategoriError) {
                        { Text("Kategori harus dipilih", color = MaterialTheme.colorScheme.error) }
                    } else null,
                    leadingIcon = {
                        Icon(Icons.Default.Category, contentDescription = null)
                    },
                    colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors()
                )

                ExposedDropdownMenu(
                    expanded = expandedKategori,
                    onDismissRequest = { expandedKategori = false }
                ) {
                    ProductHelper.kategoriList.forEach { kategori ->
                        DropdownMenuItem(
                            text = {
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Text(kategori.icon)
                                    Text(kategori.nama)
                                }
                            },
                            onClick = {
                                selectedKategori = kategori
                                kategoriError = false
                                expandedKategori = false

                                // AUTO-GENERATE KODE
                                val codes = when (val state = uiState) {
                                    is SukuCadangUiState.Success -> state.data.map { it.kode_suku_cadang }
                                    else -> emptyList()
                                }
                                kodeSukuCadang = ProductHelper.generateKodeSukuCadang(kategori, codes)
                            },
                            leadingIcon = {
                                Icon(Icons.Default.CheckCircle, null, Modifier.size(18.dp))
                            }
                        )
                    }
                }
            }

            // KODE SUKU CADANG (Auto-Generated, but editable)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                CustomTextField(
                    value = kodeSukuCadang,
                    onValueChange = {
                        kodeSukuCadang = it.uppercase()
                        kodeSukuCadangError = false
                    },
                    label = "Kode Suku Cadang",
                    isError = kodeSukuCadangError,
                    errorMessage = if (kodeSukuCadangError) "Kode tidak boleh kosong" else null,
                    enabled = selectedKategori != null && !isLoading,
                    modifier = Modifier.weight(1f),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.QrCode,
                            contentDescription = "Kode"
                        )
                    }
                )

                // Button untuk re-generate kode
                Button(
                    onClick = {
                        selectedKategori?.let { kategori ->
                            val codes = when (val state = uiState) {
                                is SukuCadangUiState.Success -> state.data.map { it.kode_suku_cadang }
                                else -> emptyList()
                            }
                            kodeSukuCadang = ProductHelper.generateKodeSukuCadang(kategori, codes)
                        }
                    },
                    enabled = selectedKategori != null && !isLoading,
                    modifier = Modifier
                        .height(56.dp)
                        .padding(top = 8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = "Generate Ulang",
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            // NAMA SUKU CADANG
            CustomTextField(
                value = namaSukuCadang,
                onValueChange = {
                    namaSukuCadang = it
                    namaSukuCadangError = false
                },
                label = "Nama Suku Cadang",
                isError = namaSukuCadangError,
                errorMessage = if (namaSukuCadangError) "Nama tidak boleh kosong" else null,
                enabled = !isLoading,
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Build,
                        contentDescription = "Nama"
                    )
                }
            )

            // MERK (TEXTFIELD )
            CustomTextField(
                value = selectedMerk,
                onValueChange = {
                    selectedMerk = it
                    merkError = false
                },
                label = "Merk",
                isError = merkError,
                errorMessage = if (merkError) merkErrorMsg else null,
                enabled = !isLoading,
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Bookmark,
                        contentDescription = "Merk"
                    )
                }
            )

            // TIPE AC (TEXTFIELD )
            CustomTextField(
                value = selectedTipeAc,
                onValueChange = {
                    selectedTipeAc = it
                    tipeAcError = false
                },
                label = "Tipe AC / Model Mobil",
                isError = tipeAcError,
                errorMessage = if (tipeAcError) tipeAcErrorMsg else null,
                enabled = !isLoading,
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.AcUnit,
                        contentDescription = "Tipe AC"
                    )
                }
            )

            // STOK & LOKASI RAK
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                CustomTextField(
                    value = stok,
                    onValueChange = {
                        if (it.all { char -> char.isDigit() }) {
                            stok = it
                            stokError = false
                        }
                    },
                    label = "Stok",
                    keyboardType = KeyboardType.Number,
                    isError = stokError,
                    errorMessage = if (stokError) "Stok harus diisi" else null,
                    enabled = !isLoading,
                    modifier = Modifier.weight(1f),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Inventory,
                            contentDescription = "Stok"
                        )
                    }
                )

                CustomTextField(
                    value = lokasiRak,
                    onValueChange = {
                        lokasiRak = it.uppercase()
                        lokasiRakError = false
                    },
                    label = "Lokasi Rak",
                    isError = lokasiRakError,
                    errorMessage = if (lokasiRakError) "Lokasi rak tidak boleh kosong" else null,
                    enabled = !isLoading,
                    modifier = Modifier.weight(1f),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Place,
                            contentDescription = "Lokasi"
                        )
                    }
                )
            }

            // HARGA SATUAN
            CustomTextField(
                value = hargaSatuan,
                onValueChange = {
                    if (it.all { char -> char.isDigit() || char == '.' }) {
                        hargaSatuan = it
                        hargaSatuanError = false
                    }
                },
                label = "Harga Satuan (Rp)",
                keyboardType = KeyboardType.Number,
                isError = hargaSatuanError,
                errorMessage = if (hargaSatuanError) hargaSatuanErrorMsg else null,
                enabled = !isLoading,
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.AttachMoney,
                        contentDescription = "Harga"
                    )
                }
            )

            Spacer(modifier = Modifier.height(8.dp))

            // BUTTONS
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = navigateBack,
                    modifier = Modifier.weight(1f),
                    enabled = !isLoading
                ) {
                    Text("Batal")
                }

                Button(
                    onClick = {
                        // Validation
                        kategoriError = selectedKategori == null
                        kodeSukuCadangError = kodeSukuCadang.isEmpty()
                        namaSukuCadangError = namaSukuCadang.isEmpty()

                        // Merk tidak boleh angka
                        merkError = selectedMerk.isEmpty() || selectedMerk.all { it.isDigit() || it.isWhitespace() }
                        merkErrorMsg = when {
                            selectedMerk.isEmpty() -> "Merk harus diisi"
                            selectedMerk.all { it.isDigit() || it.isWhitespace() } -> "Merk tidak boleh hanya angka"
                            else -> ""
                        }

                        // Tipe AC boleh angka tapi tidak boleh angka semua
                        tipeAcError = selectedTipeAc.isEmpty() || selectedTipeAc.all { it.isDigit() || it.isWhitespace() }
                        tipeAcErrorMsg = when {
                            selectedTipeAc.isEmpty() -> "Tipe AC harus diisi"
                            selectedTipeAc.all { it.isDigit() || it.isWhitespace() } -> "Tipe AC tidak boleh hanya angka"
                            else -> ""
                        }

                        stokError = stok.isEmpty()

                        // Harga minimal 50000
                        val hargaValue = hargaSatuan.toDoubleOrNull() ?: 0.0
                        hargaSatuanError = hargaSatuan.isEmpty() || hargaValue < 50000
                        hargaSatuanErrorMsg = when {
                            hargaSatuan.isEmpty() -> "Harga harus diisi"
                            hargaValue < 50000 -> "Harga minimal Rp 50.000"
                            else -> ""
                        }
                        lokasiRakError = lokasiRak.isEmpty()

                        if (!kategoriError && !kodeSukuCadangError && !namaSukuCadangError &&
                            !merkError && !tipeAcError && !stokError && !hargaSatuanError && !lokasiRakError) {
                            viewModel.createSukuCadang(
                                kodeSukuCadang = kodeSukuCadang,
                                namaSukuCadang = namaSukuCadang,
                                merk = selectedMerk,
                                tipeAc = selectedTipeAc,
                                stok = stok.toInt(),
                                hargaSatuan = hargaSatuan.toDouble(),
                                lokasiRak = lokasiRak,
                                tanggalMasuk = tanggalMasuk
                            )
                        } else {
                            Toast.makeText(
                                context,
                                "Mohon lengkapi semua field",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    },
                    modifier = Modifier.weight(1f),
                    enabled = !isLoading
                ) {
                    Icon(
                        imageVector = Icons.Default.Save,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Simpan")
                }
            }
        }
    }
}