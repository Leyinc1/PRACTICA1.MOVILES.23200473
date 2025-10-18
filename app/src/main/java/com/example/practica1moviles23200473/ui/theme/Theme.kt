package com.example.practica1moviles23200473.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = PrimaryBlue,
    onPrimary = Color.Black,
    primaryContainer = PrimaryBlueDark,
    onPrimaryContainer = Color.White,

    secondary = SecondaryPurple,
    onSecondary = Color.Black,
    secondaryContainer = SecondaryPurpleDark,
    onSecondaryContainer = Color.White,

    tertiary = TertiaryGreen,
    onTertiary = Color.Black,
    tertiaryContainer = TertiaryGreenDark,
    onTertiaryContainer = Color.White,

    background = BackgroundDark,
    onBackground = Color.White,
    surface = SurfaceDark,
    onSurface = Color.White,
    surfaceVariant = SurfaceVariantDark,
    onSurfaceVariant = Color(0xFFCACACA),

    error = ErrorRed,
    onError = Color.Black,

    outline = Color(0xFF6B6B6B),
    outlineVariant = Color(0xFF3D3D3D),
)

private val LightColorScheme = lightColorScheme(
    primary = PrimaryBlueLight,
    onPrimary = Color.White,
    primaryContainer = PrimaryBlue,
    onPrimaryContainer = Color.Black,

    secondary = SecondaryPurpleLight,
    onSecondary = Color.White,
    secondaryContainer = SecondaryPurple,
    onSecondaryContainer = Color.Black,

    tertiary = TertiaryGreenLight,
    onTertiary = Color.White,
    tertiaryContainer = TertiaryGreen,
    onTertiaryContainer = Color.Black,

    background = BackgroundLight,
    onBackground = Color.Black,
    surface = SurfaceLight,
    onSurface = Color.Black,

    error = ErrorRed,
    onError = Color.White,
)

@Composable
fun PRACTICA1MOVILES23200473Theme(
    darkTheme: Boolean = true, // Forzar tema oscuro por defecto
    dynamicColor: Boolean = false, // Desactivar colores dinámicos para usar nuestra paleta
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

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}