package com.example.tugasakhir.uicontroller

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.tugasakhir.uicontroller.route.*
import com.example.tugasakhir.view.*

@Composable
fun SparePartApp(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier
) {
    HostNavigasi(navController = navController, modifier = modifier)
}

@Composable
fun HostNavigasi(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = DestinasiLogin.route,
        modifier = modifier
    ) {
        // ========================================
        // AUTH ROUTES
        // ========================================

        // Login Screen
        composable(DestinasiLogin.route) {
            LoginScreen(
                navigateToRegister = {
                    navController.navigate(DestinasiRegister.route)
                },
                navigateToHome = {
                    navController.navigate(DestinasiHome.route) {
                        popUpTo(DestinasiLogin.route) { inclusive = true }
                    }
                }
            )
        }

        // Register Screen
        composable(DestinasiRegister.route) {
            RegisterScreen(
                navigateBack = {
                    navController.navigateUp()
                },
                navigateToLogin = {
                    navController.navigate(DestinasiLogin.route) {
                        popUpTo(DestinasiRegister.route) { inclusive = true }
                    }
                }
            )
        }

        // ========================================
        // DASHBOARD
        // ========================================

        composable(DestinasiHome.route) {
            DashboardScreen(
                navigateToPembeli = {
                    navController.navigate(DestinasiPembeli.route)
                },
                navigateToSukuCadang = {
                    navController.navigate(DestinasiSukuCadang.route)
                },
                navigateToRiwayat = {
                    navController.navigate(DestinasiRiwayat.route)
                },
                onLogout = {
                    navController.navigate(DestinasiLogin.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }

        // ========================================
        // PEMBELI ROUTES (COMPLETE CRUD)
        // ========================================

        // 1. List Pembeli
        composable(route = DestinasiPembeli.route) {
            PembeliScreen(
                navigateToEntry = {
                    navController.navigate(DestinasiEntryPembeli.route)
                },
                navigateToDetail = { id ->
                    navController.navigate("${DestinasiDetailPembeli.route}/$id")
                },
                navigateBack = {
                    navController.navigateUp()
                }
            )
        }

        // 2. Entry/Tambah Pembeli
        composable(route = DestinasiEntryPembeli.route) {
            EntryPembeliScreen(
                navigateBack = {
                    navController.navigateUp()
                }
            )
        }

        // 3. Detail Pembeli (dengan ID)
        composable(
            route = DestinasiDetailPembeli.routeWithArgs,
            arguments = listOf(
                navArgument(DestinasiDetailPembeli.itemIdArg) {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val pembeliId = backStackEntry.arguments?.getInt(DestinasiDetailPembeli.itemIdArg) ?: 0

            DetailPembeliScreen(
                pembeliId = pembeliId,
                navigateToEdit = { editId ->
                    navController.navigate("${DestinasiEditPembeli.route}/$editId")
                },
                navigateBack = {
                    navController.navigateUp()
                }
            )
        }

        // 4. Edit Pembeli (dengan ID)
        composable(
            route = DestinasiEditPembeli.routeWithArgs,
            arguments = listOf(
                navArgument(DestinasiEditPembeli.itemIdArg) {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val pembeliId = backStackEntry.arguments?.getInt(DestinasiEditPembeli.itemIdArg) ?: 0

            EditPembeliScreen(
                pembeliId = pembeliId,
                navigateBack = {
                    navController.navigate("${DestinasiDetailPembeli.route}/$pembeliId") {
                        popUpTo(DestinasiEditPembeli.route) { inclusive = true }
                    }
                },
                onNavigateUp = {
                    navController.popBackStack(DestinasiPembeli.route, inclusive = false)
                }
            )
        }

        // ========================================
        // SUKU CADANG ROUTES (PLACEHOLDER)
        // ========================================

        // 1. List Suku Cadang
        composable(route = DestinasiSukuCadang.route) {
            SukuCadangScreen(
                navigateToEntry = {
                    navController.navigate(DestinasiEntrySukuCadang.route)
                },
                navigateToDetail = { id ->
                    navController.navigate("${DestinasiDetailSukuCadang.route}/$id")
                },
                navigateBack = {
                    navController.navigateUp()
                }
            )
        }

        // 2. Entry Suku Cadang
        composable(route = DestinasiEntrySukuCadang.route) {
            EntrySukuCadangScreen(
                navigateBack = {
                    navController.navigateUp()
                }
            )
        }

        // 3. Detail Suku Cadang (dengan ID)
        composable(
            route = DestinasiDetailSukuCadang.routeWithArgs,
            arguments = listOf(
                navArgument(DestinasiDetailSukuCadang.itemIdArg) {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val sukuCadangId = backStackEntry.arguments?.getInt(DestinasiDetailSukuCadang.itemIdArg) ?: 0

            DetailSukuCadangScreen(
                sukuCadangId = sukuCadangId,
                navigateToEdit = { editId ->
                    navController.navigate("${DestinasiEditSukuCadang.route}/$editId")
                },
                navigateBack = {
                    navController.navigateUp()
                }
            )
        }

        // 4. Edit Suku Cadang (dengan ID)
        composable(
            route = DestinasiEditSukuCadang.routeWithArgs,
            arguments = listOf(
                navArgument(DestinasiEditSukuCadang.itemIdArg) {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val sukuCadangId = backStackEntry.arguments?.getInt(DestinasiEditSukuCadang.itemIdArg) ?: 0

            EditSukuCadangScreen(
                sukuCadangId = sukuCadangId,
                navigateBack = {
                    navController.navigateUp()
                },
                onNavigateUp = {
                    navController.popBackStack(DestinasiSukuCadang.route, inclusive = false)
                }
            )
        }

        // ========================================
        // RIWAYAT PENJUALAN ROUTES (PLACEHOLDER)
        // ========================================

        // 1. List Riwayat
        composable(route = DestinasiRiwayat.route) {
            RiwayatScreen(
                navigateToEntry = {
                    navController.navigate(DestinasiEntryRiwayat.route)
                },
                navigateToDetail = { id ->
                    navController.navigate("${DestinasiDetailRiwayat.route}/$id")
                },
                navigateBack = {
                    navController.navigateUp()
                }
            )
        }

        // 2. Entry Riwayat
        composable(route = DestinasiEntryRiwayat.route) {
            EntryRiwayatScreen(
                navigateBack = {
                    navController.navigateUp()
                }
            )
        }

        // 3. Detail Riwayat (dengan ID)
        composable(
            route = DestinasiDetailRiwayat.routeWithArgs,
            arguments = listOf(
                navArgument(DestinasiDetailRiwayat.itemIdArg) {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val riwayatId = backStackEntry.arguments?.getInt(DestinasiDetailRiwayat.itemIdArg) ?: 0

            DetailRiwayatScreen(
                riwayatId = riwayatId,  // ✅ INI YANG DITAMBAHKAN!
                navigateBack = {
                    navController.navigateUp()
                }
            )
        }
    }
}