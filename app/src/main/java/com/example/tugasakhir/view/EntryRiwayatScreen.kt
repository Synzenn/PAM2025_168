package com.example.tugasakhir.view

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tugasakhir.modeldata.DataPembeli
import com.example.tugasakhir.modeldata.DataSukuCadang
import com.example.tugasakhir.repositori.PembeliRepository
import com.example.tugasakhir.repositori.RiwayatRepository
import com.example.tugasakhir.repositori.SukuCadangRepository
import com.example.tugasakhir.view.components.CustomTextField
import com.example.tugasakhir.view.components.LoadingDialog
import com.example.tugasakhir.viewmodel.PembeliUiState
import com.example.tugasakhir.viewmodel.PembeliViewModel
import com.example.tugasakhir.viewmodel.RiwayatViewModel
import com.example.tugasakhir.viewmodel.SukuCadangUiState
import com.example.tugasakhir.viewmodel.SukuCadangViewModel
import com.example.tugasakhir.viewmodel.provider.ViewModelFactory
import java.text.NumberFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EntryRiwayatScreen(
    navigateBack: () -> Unit
) {
    val context = LocalContext.current

    // ViewModels
    val riwayatFactory = remember { ViewModelFactory(riwayatRepository = RiwayatRepository()) }
    val riwayatViewModel: RiwayatViewModel = viewModel(factory = riwayatFactory)

    val pembeliFactory = remember { ViewModelFactory(pembeliRepository = PembeliRepository()) }
    val pembeliViewModel: PembeliViewModel = viewModel(factory = pembeliFactory)

    val sukuCadangFactory = remember { ViewModelFactory(sukuCadangRepository = SukuCadangRepository()) }
    val sukuCadangViewModel: SukuCadangViewModel = viewModel(factory = sukuCadangFactory)

    // States
    var selectedPembeli by remember { mutableStateOf<DataPembeli?>(null) }
    var selectedSukuCadang by remember { mutableStateOf<DataSukuCadang?>(null) }
    var jumlah by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("Lunas") }
    var catatan by remember { mutableStateOf("") }

    var pembeliError by remember { mutableStateOf(false) }
    var sukuCadangError by remember { mutableStateOf(false) }
    var jumlahError by remember { mutableStateOf(false) }

    var expandedPembeli by remember { mutableStateOf(false) }
    var expandedSukuCadang by remember { mutableStateOf(false) }
    var expandedStatus by remember { mutableStateOf(false) }

    val pembeliState by pembeliViewModel.uiState.collectAsState()
    val sukuCadangState by sukuCadangViewModel.uiState.collectAsState()
    val operationResult by riwayatViewModel.operationResult.collectAsState()
    val isLoading by riwayatViewModel.isLoading.collectAsState()

    val rupiahFormat = NumberFormat.getCurrencyInstance(Locale("id", "ID"))

    // Hitung total otomatis
    val totalHarga = remember(selectedSukuCadang, jumlah) {
        val qty = jumlah.toIntOrNull() ?: 0
        val harga = selectedSukuCadang?.harga_satuan ?: 0.0
        qty * harga
    }

    // Load data
    LaunchedEffect(Unit) {
        pembeliViewModel.getAllPembeli()
        sukuCadangViewModel.getAllSukuCadang()
    }

    // Handle operation result
    LaunchedEffect(operationResult) {
        operationResult?.let { result ->
            result.onSuccess { response ->
                if (response.success) {
                    Toast.makeText(
                        context,
                        response.message,
                        Toast.LENGTH_LONG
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
            riwayatViewModel.resetOperationResult()
        }
    }

    LoadingDialog(isLoading = isLoading, message = "Memproses transaksi...")

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Transaksi Baru",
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
                        text = "Stok suku cadang akan otomatis berkurang setelah transaksi berhasil",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // DROPDOWN PEMBELI
            ExposedDropdownMenuBox(
                expanded = expandedPembeli,
                onExpandedChange = { expandedPembeli = !expandedPembeli }
            ) {
                OutlinedTextField(
                    value = selectedPembeli?.nama_bengkel ?: "",
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Pilih Pembeli (Bengkel)") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedPembeli) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(),
                    isError = pembeliError,
                    supportingText = if (pembeliError) {
                        { Text("Pembeli harus dipilih", color = MaterialTheme.colorScheme.error) }
                    } else null,
                    leadingIcon = {
                        Icon(Icons.Default.Store, contentDescription = null)
                    },
                    colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors()
                )

                ExposedDropdownMenu(
                    expanded = expandedPembeli,
                    onDismissRequest = { expandedPembeli = false },
                    modifier = Modifier.heightIn(max = 300.dp)
                ) {
                    when (val state = pembeliState) {
                        is PembeliUiState.Success -> {
                            if (state.data.isEmpty()) {
                                DropdownMenuItem(
                                    text = { Text("Belum ada data pembeli") },
                                    onClick = {},
                                    enabled = false
                                )
                            } else {
                                state.data.forEach { pembeli ->
                                    DropdownMenuItem(
                                        text = {
                                            Column {
                                                Text(
                                                    text = pembeli.nama_bengkel,
                                                    fontWeight = FontWeight.Bold
                                                )
                                                Text(
                                                    text = pembeli.nama_pemilik,
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            }
                                        },
                                        onClick = {
                                            selectedPembeli = pembeli
                                            pembeliError = false
                                            expandedPembeli = false
                                        },
                                        leadingIcon = {
                                            Icon(Icons.Default.CheckCircle, null, Modifier.size(18.dp))
                                        }
                                    )
                                }
                            }
                        }
                        is PembeliUiState.Loading -> {
                            DropdownMenuItem(
                                text = { Text("Memuat data...") },
                                onClick = {},
                                enabled = false
                            )
                        }
                        else -> {}
                    }
                }
            }

            // Detail Pembeli (jika sudah dipilih)
            selectedPembeli?.let { pembeli ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "Info Pembeli",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "📍 ${pembeli.alamat}",
                            style = MaterialTheme.typography.bodySmall
                        )
                        Text(
                            text = "📞 ${pembeli.no_telepon}",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }

            // DROPDOWN SUKU CADANG
            ExposedDropdownMenuBox(
                expanded = expandedSukuCadang,
                onExpandedChange = { expandedSukuCadang = !expandedSukuCadang }
            ) {
                OutlinedTextField(
                    value = selectedSukuCadang?.nama_suku_cadang ?: "",
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Pilih Suku Cadang") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedSukuCadang) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(),
                    isError = sukuCadangError,
                    supportingText = if (sukuCadangError) {
                        { Text("Suku cadang harus dipilih", color = MaterialTheme.colorScheme.error) }
                    } else null,
                    leadingIcon = {
                        Icon(Icons.Default.Build, contentDescription = null)
                    },
                    colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors()
                )

                ExposedDropdownMenu(
                    expanded = expandedSukuCadang,
                    onDismissRequest = { expandedSukuCadang = false },
                    modifier = Modifier.heightIn(max = 300.dp)
                ) {
                    when (val state = sukuCadangState) {
                        is SukuCadangUiState.Success -> {
                            if (state.data.isEmpty()) {
                                DropdownMenuItem(
                                    text = { Text("Belum ada data suku cadang") },
                                    onClick = {},
                                    enabled = false
                                )
                            } else {
                                state.data.forEach { sukuCadang ->
                                    DropdownMenuItem(
                                        text = {
                                            Column {
                                                Text(
                                                    text = sukuCadang.nama_suku_cadang,
                                                    fontWeight = FontWeight.Bold
                                                )
                                                Text(
                                                    text = "${sukuCadang.kode_suku_cadang} • ${sukuCadang.merk}",
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                                Text(
                                                    text = "Stok: ${sukuCadang.stok} • ${rupiahFormat.format(sukuCadang.harga_satuan)}",
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = if (sukuCadang.stok > 0)
                                                        MaterialTheme.colorScheme.primary
                                                    else
                                                        MaterialTheme.colorScheme.error
                                                )
                                            }
                                        },
                                        onClick = {
                                            selectedSukuCadang = sukuCadang
                                            sukuCadangError = false
                                            expandedSukuCadang = false
                                        },
                                        enabled = sukuCadang.stok > 0
                                    )
                                }
                            }
                        }
                        is SukuCadangUiState.Loading -> {
                            DropdownMenuItem(
                                text = { Text("Memuat data...") },
                                onClick = {},
                                enabled = false
                            )
                        }
                        else -> {}
                    }
                }
            }

            // Detail Suku Cadang (jika sudah dipilih)
            selectedSukuCadang?.let { sukuCadang ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "Stok Tersedia",
                                style = MaterialTheme.typography.labelMedium
                            )
                            Text(
                                text = "${sukuCadang.stok} Unit",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text(
                                text = "Harga Satuan",
                                style = MaterialTheme.typography.labelMedium
                            )
                            Text(
                                text = rupiahFormat.format(sukuCadang.harga_satuan),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // JUMLAH
            CustomTextField(
                value = jumlah,
                onValueChange = {
                    if (it.all { char -> char.isDigit() }) {
                        jumlah = it
                        jumlahError = false

                        // Validasi stok
                        selectedSukuCadang?.let { sukuCadang ->
                            val qty = it.toIntOrNull() ?: 0
                            if (qty > sukuCadang.stok) {
                                jumlahError = true
                            }
                        }
                    }
                },
                label = "Jumlah Unit",
                keyboardType = KeyboardType.Number,
                isError = jumlahError,
                errorMessage = if (jumlahError) {
                    "Jumlah melebihi stok tersedia!"
                } else null,
                enabled = !isLoading && selectedSukuCadang != null,
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.ShoppingCart,
                        contentDescription = "Jumlah"
                    )
                }
            )

            // TOTAL HARGA (Auto Calculate)
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.tertiaryContainer
                ),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Payment,
                            contentDescription = null,
                            modifier = Modifier.size(32.dp),
                            tint = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                        Text(
                            text = "Total Harga",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                    }
                    Text(
                        text = rupiahFormat.format(totalHarga),
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            // STATUS
            ExposedDropdownMenuBox(
                expanded = expandedStatus,
                onExpandedChange = { expandedStatus = !expandedStatus }
            ) {
                OutlinedTextField(
                    value = status,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Status Pembayaran") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedStatus) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(),
                    leadingIcon = {
                        Icon(Icons.Default.CheckCircle, contentDescription = null)
                    },
                    colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors()
                )

                ExposedDropdownMenu(
                    expanded = expandedStatus,
                    onDismissRequest = { expandedStatus = false }
                ) {
                    listOf("Lunas", "Belum Lunas").forEach { statusOption ->
                        DropdownMenuItem(
                            text = { Text(statusOption) },
                            onClick = {
                                status = statusOption
                                expandedStatus = false
                            }
                        )
                    }
                }
            }

            // CATATAN
            OutlinedTextField(
                value = catatan,
                onValueChange = { catatan = it },
                label = { Text("Catatan (Opsional)") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3,
                maxLines = 5,
                leadingIcon = {
                    Icon(Icons.Default.Note, contentDescription = null)
                },
                placeholder = { Text("Contoh: Pengiriman express, Garansi 1 tahun") }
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
                        pembeliError = selectedPembeli == null
                        sukuCadangError = selectedSukuCadang == null
                        jumlahError = jumlah.isEmpty() || jumlah.toIntOrNull() == null || jumlah.toInt() <= 0

                        // Validasi stok
                        selectedSukuCadang?.let { sukuCadang ->
                            val qty = jumlah.toIntOrNull() ?: 0
                            if (qty > sukuCadang.stok) {
                                jumlahError = true
                                Toast.makeText(
                                    context,
                                    "Jumlah melebihi stok! Tersedia: ${sukuCadang.stok}",
                                    Toast.LENGTH_SHORT
                                ).show()
                                return@Button
                            }
                        }

                        if (!pembeliError && !sukuCadangError && !jumlahError && selectedPembeli != null && selectedSukuCadang != null) {
                            riwayatViewModel.createRiwayat(
                                idPembeli = selectedPembeli!!.id_pembeli,
                                idSukuCadang = selectedSukuCadang!!.id_suku_cadang,
                                jumlah = jumlah.toInt(),
                                hargaSatuan = selectedSukuCadang!!.harga_satuan,
                                totalHarga = totalHarga,
                                status = status,
                                catatan = catatan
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
                    Text("Simpan Transaksi")
                }
            }
        }
    }
}