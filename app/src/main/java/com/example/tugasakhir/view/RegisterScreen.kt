package com.example.tugasakhir.view


import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tugasakhir.repositori.AuthRepository
import com.example.tugasakhir.view.components.CustomTextField
import com.example.tugasakhir.view.components.LoadingDialog
import com.example.tugasakhir.viewmodel.AuthViewModel
import com.example.tugasakhir.viewmodel.provider.ViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(
    navigateBack: () -> Unit,
    navigateToLogin: () -> Unit
) {
    val context = LocalContext.current
    val factory = remember { ViewModelFactory(AuthRepository()) }
    val viewModel: AuthViewModel = viewModel(factory = factory)

    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    var usernameError by remember { mutableStateOf(false) }
    var emailError by remember { mutableStateOf(false) }
    var passwordError by remember { mutableStateOf(false) }
    var confirmPasswordError by remember { mutableStateOf(false) }
    var passwordMatchError by remember { mutableStateOf(false) }

    val registerResult by viewModel.registerResult.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    // Handle register result
    LaunchedEffect(registerResult) {
        registerResult?.let { result ->
            result.onSuccess { response ->
                if (response.success) {
                    Toast.makeText(
                        context,
                        "Registrasi berhasil! Silakan login.",
                        Toast.LENGTH_LONG
                    ).show()
                    navigateToLogin()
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

    LoadingDialog(isLoading = isLoading, message = "Mendaftar...")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Registrasi") },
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
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Buat Akun Baru",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Text(
                text = "Isi data di bawah untuk mendaftar",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Username Field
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

            // Email Field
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
                        contentDescription = "Email Icon"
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
                    passwordMatchError = false
                },
                label = "Password",
                isPassword = true,
                isError = passwordError,
                errorMessage = if (passwordError) "Password minimal 6 karakter" else null,
                enabled = !isLoading
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Confirm Password Field
            CustomTextField(
                value = confirmPassword,
                onValueChange = {
                    confirmPassword = it
                    confirmPasswordError = false
                    passwordMatchError = false
                },
                label = "Konfirmasi Password",
                isPassword = true,
                isError = confirmPasswordError || passwordMatchError,
                errorMessage = when {
                    confirmPasswordError -> "Konfirmasi password tidak boleh kosong"
                    passwordMatchError -> "Password tidak cocok"
                    else -> null
                },
                enabled = !isLoading
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Register Button
            Button(
                onClick = {
                    // Validation
                    usernameError = username.isEmpty()
                    emailError = email.isEmpty() || !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
                    passwordError = password.length < 6
                    confirmPasswordError = confirmPassword.isEmpty()
                    passwordMatchError = password != confirmPassword

                    if (!usernameError && !emailError && !passwordError &&
                        !confirmPasswordError && !passwordMatchError) {
                        viewModel.register(username, email, password)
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
                    text = "Daftar",
                    style = MaterialTheme.typography.labelLarge
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Login Link
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Sudah punya akun?",
                    style = MaterialTheme.typography.bodyMedium
                )

                TextButton(
                    onClick = navigateToLogin,
                    enabled = !isLoading
                ) {
                    Text(
                        text = "Login",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}