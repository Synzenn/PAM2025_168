package com.example.tugasakhir.view

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tugasakhir.repositori.AuthRepository
import com.example.tugasakhir.utils.SessionManager
import com.example.tugasakhir.view.components.CustomTextField
import com.example.tugasakhir.view.components.LoadingDialog
import com.example.tugasakhir.viewmodel.AuthViewModel
import com.example.tugasakhir.viewmodel.provider.ViewModelFactory

@Composable
fun LoginScreen(
    navigateToRegister: () -> Unit,
    navigateToHome: () -> Unit
) {
    val context = LocalContext.current
    val sessionManager = remember { SessionManager(context) }

    // Check if already logged in
    LaunchedEffect(Unit) {
        if (sessionManager.isLoggedIn()) {
            navigateToHome()
        }
    }

    val factory = remember { ViewModelFactory(AuthRepository()) }
    val viewModel: AuthViewModel = viewModel(factory = factory)

    var username by remember { mutableStateOf("") }  // Changed from email
    var password by remember { mutableStateOf("") }
    var usernameError by remember { mutableStateOf(false) }  // Changed from emailError
    var passwordError by remember { mutableStateOf(false) }

    val loginResult by viewModel.loginResult.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    // Handle login result
    LaunchedEffect(loginResult) {
        loginResult?.let { result ->
            result.onSuccess { response ->
                if (response.success) {
                    response.data?.let { admin ->
                        sessionManager.saveLoginSession(admin)
                        Toast.makeText(context, "Login berhasil!", Toast.LENGTH_SHORT).show()
                        navigateToHome()
                    }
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
        }
    }

    LoadingDialog(isLoading = isLoading, message = "Login...")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Logo or Icon
        Icon(
            imageVector = Icons.Default.Person,
            contentDescription = "App Icon",
            modifier = Modifier.size(80.dp),
            tint = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Selamat Datang!",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Text(
            text = "Aplikasi Pencatatan Suku Cadang AC Mobil",
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Username Field (Changed from Email)
        CustomTextField(
            value = username,
            onValueChange = {
                username = it
                usernameError = false
            },
            label = "Username",
            isError = usernameError,
            errorMessage = if (usernameError) "Username tidak boleh kosong" else null,
            enabled = !isLoading,
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Username Icon"
                )
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Password Field
        CustomTextField(
            value = password,
            onValueChange = {
                password = it
                passwordError = false
            },
            label = "Password",
            isPassword = true,
            isError = passwordError,
            errorMessage = if (passwordError) "Password tidak boleh kosong" else null,
            enabled = !isLoading
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Login Button
        Button(
            onClick = {
                // Validation
                usernameError = username.isEmpty()
                passwordError = password.isEmpty()

                if (!usernameError && !passwordError) {
                    viewModel.login(username, password)  // Changed parameter
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            enabled = !isLoading,
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text(
                text = "Login",
                style = MaterialTheme.typography.labelLarge
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Register Link
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Belum punya akun?",
                style = MaterialTheme.typography.bodyMedium
            )

            TextButton(
                onClick = navigateToRegister,
                enabled = !isLoading
            ) {
                Text(
                    text = "Daftar Sekarang",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}