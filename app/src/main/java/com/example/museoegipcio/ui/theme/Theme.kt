package com.example.museoegipcio.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFFD4AF37),
    onPrimary = Color(0xFF171717),
    secondary = Color(0xFF123B50),
    onSecondary = Color(0xFFF4E4C1),
    tertiary = Color(0xFFF4E4C1),
    onTertiary = Color(0xFF171717),
    background = Color(0xFF171717),
    onBackground = Color(0xFFF4E4C1),
    surface = Color(0xFF171717),
    onSurface = Color(0xFFF4E4C1)
)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF123B50),
    onPrimary = Color(0xFFFFFFFF),
    secondary = Color(0xFF805D00),
    onSecondary = Color(0xFFFFFFFF),
    tertiary = Color(0xFF123B50),
    onTertiary = Color(0xFFFFFFFF),
    background = Color(0xFFF4E4C1),
    onBackground = Color(0xFF171717),
    surface = Color(0xFFF4E4C1),
    onSurface = Color(0xFF171717)

    /*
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
fun MuseoEgipcioTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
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