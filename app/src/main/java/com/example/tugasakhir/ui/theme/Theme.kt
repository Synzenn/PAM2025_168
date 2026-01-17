package com.example.tugasakhir.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = GreenPrimary,
    onPrimary = Surface,
    primaryContainer = GreenLight,
    onPrimaryContainer = Grey900,
    secondary = Grey200,
    onSecondary = Grey900,
    background = Background,
    onBackground = Grey900,
    surface = Surface,
    onSurface = Grey900,
    error = Red,
    onError = Surface
)

private val LightColorScheme = lightColorScheme(
    primary = GreenLight,
    onPrimary = Grey900,
    primaryContainer = GreenDark,
    onPrimaryContainer = Surface,
    secondary = Grey800,
    onSecondary = Surface,
    background = Grey900,
    onBackground = Surface,
    surface = Grey800,
    onSurface = Surface,
    error = Red,
    onError = Grey900

    /* Other default colors to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */
)

@Composable
fun TugasAkhirTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}