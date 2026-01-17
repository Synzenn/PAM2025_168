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
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.tugasakhir.repositori.PembeliRepository
import com.example.tugasakhir.view.components.CustomTextField
import com.example.tugasakhir.view.components.LoadingDialog
import com.example.tugasakhir.viewmodel.PembeliDetailUiState
import com.example.tugasakhir.viewmodel.PembeliViewModel
import com.example.tugasakhir.viewmodel.provider.ViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditPembeliScreen(
    pembeliId: Int,
    navigateBack: () -> Unit,
    onNavigateUp: () -> Unit
) {
    val context = LocalContext.current

    val factory = remember { ViewModelFactory(pembeliRepository = PembeliRepository()) }
    val viewModel: PembeliViewModel = viewModel(factory = factory)

    var namaBengkel by remember { mutableStateOf("") }
    var namaPemilik by remember { mutableStateOf("") }
    var alamat by remember { mutableStateOf("") }
    var noTelepon by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }

    var namaBengkelError by remember { mutableStateOf(false) }
    var namaPemilikError by remember { mutableStateOf(false) }
    var alamatError by remember { mutableStateOf(false) }
    var noTeleponError by remember { mutableStateOf(false) }
    var emailError by remember { mutableStateOf(false) }

    var namaPemilikErrorMsg by remember { mutableStateOf("") }
    var alamatErrorMsg by remember { mutableStateOf("") }
    var noTeleponErrorMsg by remember { mutableStateOf("") }

    var isDataLoaded by remember { mutableStateOf(false) }

    val detailState by viewModel.detailState.collectAsState()
    val operationResult by viewModel.operationResult.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    // Load existing data
    LaunchedEffect(pembeliId) {
        if (pembeliId > 0) {
            viewModel.getPembeliById(pembeliId)
        }
    }

    // Populate fields when data is loaded
    LaunchedEffect(detailState) {
        if (detailState is PembeliDetailUiState.Success && !isDataLoaded) {
            val pembeli = (detailState as PembeliDetailUiState.Success).data
            namaBengkel = pembeli.nama_bengkel
            namaPemilik = pembeli.nama_pemilik
            alamat = pembeli.alamat
            noTelepon = pembeli.no_telepon
            email = pembeli.email
            isDataLoaded = true
        }
    }

    // Handle update result
    LaunchedEffect(operationResult) {
        operationResult?.let { result ->
            result.onSuccess { response ->
                if (response.success) {
                    Toast.makeText(
                        context,
                        "Pembeli berhasil diupdate!",
                        Toast.LENGTH_SHORT
                    ).show()
                    onNavigateUp()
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

    LoadingDialog(isLoading = isLoading, message = "Mengupdate pembeli...")

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Edit Pembeli",
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateUp) {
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
        when (detailState) {
            is PembeliDetailUiState.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            is PembeliDetailUiState.Success -> {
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
                            containerColor = MaterialTheme.colorScheme.tertiaryContainer
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Edit,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onTertiaryContainer
                            )
                            Text(
                                text = "Perbarui data pembeli dengan informasi yang benar",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onTertiaryContainer
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Form Fields
                    CustomTextField(
                        value = namaBengkel,
                        onValueChange = {
                            namaBengkel = it
                            namaBengkelError = false
                        },
                        label = "Nama Bengkel",
                        isError = namaBengkelError,
                        errorMessage = if (namaBengkelError) "Nama bengkel tidak boleh kosong" else null,
                        enabled = !isLoading,
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Store,
                                contentDescription = "Bengkel"
                            )
                        }
                    )

                    CustomTextField(
                        value = namaPemilik,
                        onValueChange = {
                            namaPemilik = it
                            namaPemilikError = false
                        },
                        label = "Nama Pemilik",
                        isError = namaPemilikError,
                        errorMessage = if (namaPemilikError) namaPemilikErrorMsg else null,
                        enabled = !isLoading,
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = "Pemilik"
                            )
                        }
                    )

                    CustomTextField(
                        value = alamat,
                        onValueChange = {
                            alamat = it
                            alamatError = false
                        },
                        label = "Alamat",
                        isError = alamatError,
                        errorMessage = if (alamatError) alamatErrorMsg else null,
                        enabled = !isLoading,
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.LocationOn,
                                contentDescription = "Alamat"
                            )
                        }
                    )

                    CustomTextField(
                        value = noTelepon,
                        onValueChange = {
                            // Only allow numbers and max 13 digits
                            if (it.all { char -> char.isDigit() } && it.length <= 13) {
                                noTelepon = it
                                noTeleponError = false
                            }
                        },
                        label = "No. Telepon",
                        keyboardType = KeyboardType.Phone,
                        isError = noTeleponError,
                        errorMessage = if (noTeleponError) noTeleponErrorMsg else null,
                        enabled = !isLoading,
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Phone,
                                contentDescription = "Telepon"
                            )
                        }
                    )

                    CustomTextField(
                        value = email,
                        onValueChange = {
                            email = it
                            emailError = false
                        },
                        label = "Email",
                        keyboardType = KeyboardType.Email,
                        isError = emailError,
                        errorMessage = if (emailError) "Email tidak valid" else null,
                        enabled = !isLoading,
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Email,
                                contentDescription = "Email"
                            )
                        }
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // Buttons
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedButton(
                            onClick = onNavigateUp,
                            modifier = Modifier.weight(1f),
                            enabled = !isLoading
                        ) {
                            Text("Batal")
                        }

                        Button(
                            onClick = {
                                // Validation
                                namaBengkelError = namaBengkel.isEmpty()
                                // Nama pemilik tidak boleh angka
                                namaPemilikError = namaPemilik.isEmpty() || namaPemilik.any { it.isDigit() }
                                namaPemilikErrorMsg = when {
                                    namaPemilik.isEmpty() -> "Nama pemilik tidak boleh kosong"
                                    namaPemilik.any { it.isDigit() } -> "Nama pemilik tidak boleh mengandung angka"
                                    else -> ""
                                }
                                // Alamat tidak boleh angka
                                alamatError = alamat.isEmpty() || alamat.all { it.isDigit() || it.isWhitespace() }
                                alamatErrorMsg = when {
                                    alamat.isEmpty() -> "Alamat tidak boleh kosong"
                                    alamat.all { it.isDigit() || it.isWhitespace() } -> "Alamat tidak boleh hanya angka"
                                    else -> ""
                                }

                                // No telepon harus diawali 0
                                noTeleponError = noTelepon.isEmpty() || noTelepon.length < 10 || !noTelepon.startsWith("0")
                                noTeleponErrorMsg = when {
                                    noTelepon.isEmpty() -> "No. telepon tidak boleh kosong"
                                    !noTelepon.startsWith("0") -> "No. telepon harus diawali dengan 0"
                                    noTelepon.length < 10 -> "No. telepon minimal 10 digit"
                                    else -> ""
                                }
                                emailError = email.isEmpty() ||
                                        !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()

                                if (!namaBengkelError && !namaPemilikError && !alamatError &&
                                    !noTeleponError && !emailError) {
                                    viewModel.updatePembeli(
                                        id = pembeliId,
                                        namaBengkel = namaBengkel,
                                        namaPemilik = namaPemilik,
                                        alamat = alamat,
                                        noTelepon = noTelepon,
                                        email = email
                                    )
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
                            Text("Update")
                        }
                    }
                }
            }

            is PembeliDetailUiState.Error -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                        .padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Warning,
                        contentDescription = "Error",
                        modifier = Modifier.size(80.dp),
                        tint = MaterialTheme.colorScheme.error
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = (detailState as PembeliDetailUiState.Error).message,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.error
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(onClick = {
                        if (pembeliId > 0) {
                            viewModel.getPembeliById(pembeliId)
                        }
                    }) {
                        Text("Coba Lagi")
                    }
                }
            }

            else -> {
                // Idle state - should not happen as we load data immediately
            }
        }
    }
}