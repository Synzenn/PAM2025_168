package com.example.tugasakhir.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tugasakhir.repositori.SukuCadangRepository
import com.example.tugasakhir.view.components.EmptyState
import com.example.tugasakhir.view.components.SukuCadangCard
import com.example.tugasakhir.viewmodel.SukuCadangUiState
import com.example.tugasakhir.viewmodel.SukuCadangViewModel
import com.example.tugasakhir.viewmodel.provider.ViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SukuCadangScreen(
    navigateToEntry: () -> Unit,
    navigateToDetail: (Int) -> Unit,
    navigateBack: () -> Unit
) {
    val context = LocalContext.current
    val factory = remember { ViewModelFactory(sukuCadangRepository = SukuCadangRepository()) }
    val viewModel: SukuCadangViewModel = viewModel(factory = factory)

    val uiState by viewModel.uiState.collectAsState()
    var searchQuery by remember { mutableStateOf("") }
    var isSearching by remember { mutableStateOf(false) }
    var selectedFilter by remember { mutableStateOf("Semua") }

    // Filter options
    val filterOptions = listOf(
        FilterOption("Semua", Icons.Default.Apps),
        FilterOption("Stok < 10", Icons.Default.Warning),
        FilterOption("Kompresor", Icons.Default.Build),
        FilterOption("Evaporator", Icons.Default.AcUnit),
        FilterOption("Condenser", Icons.Default.Bolt),
        FilterOption("Filter", Icons.Default.FilterAlt),
        FilterOption("Blower", Icons.Default.Air)
    )

    // Load data on first composition
    LaunchedEffect(Unit) {
        viewModel.getAllSukuCadang()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Data Suku Cadang",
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
                actions = {
                    IconButton(onClick = { isSearching = !isSearching }) {
                        Icon(
                            imageVector = if (isSearching) Icons.Default.Close else Icons.Default.Search,
                            contentDescription = if (isSearching) "Close Search" else "Search"
                        )
                    }
                    IconButton(onClick = {
                        selectedFilter = "Semua"
                        viewModel.getAllSukuCadang()
                    }) {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = "Refresh"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary,
                    actionIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = navigateToEntry,
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Tambah Suku Cadang"
                )
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Search Bar
            if (isSearching) {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = {
                        searchQuery = it
                        if (it.isEmpty()) {
                            selectedFilter = "Semua"
                            viewModel.getAllSukuCadang()
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    placeholder = { Text("Cari kode, nama, merk, atau tipe AC...") },
                    leadingIcon = {
                        Icon(Icons.Default.Search, contentDescription = "Search")
                    },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = {
                                searchQuery = ""
                                selectedFilter = "Semua"
                                viewModel.getAllSukuCadang()
                            }) {
                                Icon(Icons.Default.Clear, contentDescription = "Clear")
                            }
                        }
                    },
                    singleLine = true
                )

                // Search Button
                if (searchQuery.isNotEmpty()) {
                    Button(
                        onClick = {
                            selectedFilter = "Search: $searchQuery"
                            viewModel.searchSukuCadang(searchQuery)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary
                        )
                    ) {
                        Icon(Icons.Default.Search, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Cari")
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }

            // FILTER CHIPS (HORIZONTAL SCROLL)
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(filterOptions) { filter ->
                    FilterChip(
                        selected = selectedFilter == filter.label,
                        onClick = {
                            selectedFilter = filter.label
                            searchQuery = "" // Reset search when filter

                            when (filter.label) {
                                "Semua" -> viewModel.getAllSukuCadang()
                                "Stok < 10" -> {
                                    // Filter akan dilakukan di UI state
                                    viewModel.getAllSukuCadang()
                                }
                                else -> viewModel.searchSukuCadang(filter.label.lowercase())
                            }
                        },
                        label = {
                            Text(
                                text = filter.label,
                                style = MaterialTheme.typography.labelMedium
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = filter.icon,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = when (filter.label) {
                                "Stok < 10" -> MaterialTheme.colorScheme.errorContainer
                                else -> MaterialTheme.colorScheme.primaryContainer
                            },
                            selectedLabelColor = when (filter.label) {
                                "Stok < 10" -> MaterialTheme.colorScheme.onErrorContainer
                                else -> MaterialTheme.colorScheme.onPrimaryContainer
                            }
                        )
                    )
                }
            }

            // Content based on state
            when (val state = uiState) {
                is SukuCadangUiState.Loading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }

                is SukuCadangUiState.Success -> {
                    // Apply filter for "Stok < 10"
                    val filteredData = if (selectedFilter == "Stok < 10") {
                        state.data.filter { it.stok < 10 }
                    } else {
                        state.data
                    }

                    if (filteredData.isEmpty()) {
                        EmptyState(
                            message = when {
                                searchQuery.isNotEmpty() -> "Suku cadang tidak ditemukan"
                                selectedFilter != "Semua" -> "Tidak ada suku cadang untuk filter \"$selectedFilter\""
                                else -> "Belum ada data suku cadang"
                            }
                        )
                    } else {
                        // Result info
                        if (selectedFilter != "Semua" || searchQuery.isNotEmpty()) {
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 8.dp),
                                color = MaterialTheme.colorScheme.secondaryContainer,
                                shape = MaterialTheme.shapes.small
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Info,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp),
                                        tint = MaterialTheme.colorScheme.onSecondaryContainer
                                    )
                                    Text(
                                        text = "Menampilkan ${filteredData.size} hasil",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSecondaryContainer
                                    )
                                }
                            }
                        }

                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(filteredData) { sukuCadang ->
                                SukuCadangCard(
                                    sukuCadang = sukuCadang,
                                    onClick = { navigateToDetail(sukuCadang.id_suku_cadang) }
                                )
                            }
                        }
                    }
                }

                is SukuCadangUiState.Error -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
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
                            text = state.message,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.error
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(onClick = {
                            selectedFilter = "Semua"
                            viewModel.getAllSukuCadang()
                        }) {
                            Text("Coba Lagi")
                        }
                    }
                }

                else -> {}
            }
        }
    }
}

// Data class for filter options
data class FilterOption(
    val label: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)