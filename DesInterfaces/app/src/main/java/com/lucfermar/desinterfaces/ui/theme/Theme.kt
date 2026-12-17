package com.lucfermar.desinterfaces.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = dorado,
    onPrimary = negro,
    secondary = rojo,
    onSecondary = blanco,
    background = crema,
    onBackground = negro,
    surface = blanco,
    onSurface = negro,
    onSurfaceVariant = marron,
    surfaceContainerHighest = blanco,   // fondo de los TextField
    outline = dorado,
    outlineVariant = doradoOscuro
)

// El diseño de Figma solo tiene modo claro
private val DarkColorScheme = LightColorScheme

@Composable
fun DesInterfacesTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = Typography,
        content = content
    )
}