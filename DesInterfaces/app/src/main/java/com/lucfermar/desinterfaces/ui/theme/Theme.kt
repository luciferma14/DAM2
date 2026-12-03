package com.lucfermar.desinterfaces.ui.theme

import android.os.Build
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.platform.LocalContext

@Immutable
data class ExtendedColors(
    val primary: Color,
    val accent: Color,
    val background: Color,
    val text: Color,
    val secondary1: Color,
    val secondary2: Color,
    val secondary3: Color,
    val secondary4: Color
)

private val DarkColorScheme = ExtendedColors(
    primary = dorado,
    accent = rojo,
    background = crema,
    text = negro,
    secondary1 = azulMarino,
    secondary2 = marron,
    secondary3 = blanco,
    secondary4 = doradoOscuro
)

private val LightColorScheme = ExtendedColors(
    primary = dorado,
    accent = rojo,
    background = crema,
    text = negro,
    secondary1 = azulMarino,
    secondary2 = marron,
    secondary3 = blanco,
    secondary4 = doradoOscuro
)

@Composable
fun DesInterfacesTheme(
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
        colorScheme = colorScheme as ColorScheme,
        typography = Typography,
        content = content
    )
}