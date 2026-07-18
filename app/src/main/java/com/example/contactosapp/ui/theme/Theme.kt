package com.example.contactosapp.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val AzulOscuro = Color(0xFF1A237E)
val AzulMedio = Color(0xFF3949AB)
val AzulClaro = Color(0xFF5C6BC0)
val VerdeExito = Color(0xFF2E7D32)
val RojoError = Color(0xFFC62828)
val NaranjaAdvertencia = Color(0xFFE65100)
val FondoGris = Color(0xFFF5F5F5)
val TextoOscuro = Color(0xFF212121)
val TextoClaro = Color(0xFFFAFAFA)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF6C63FF),
    secondary = Color(0xFF8B8B8B),
    tertiary = Color(0xFFEF233C),
    background = Color(0xFF121212),
    surface = Color(0xFF1E1E1E),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = Color.White,
    onSurface = Color.White
)

private val LightColorScheme = lightColorScheme(
    primary = AzulMedio,
    secondary = AzulClaro,
    tertiary = Color(0xFF03DAC5),
    background = FondoGris,
    surface = Color.White,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = TextoOscuro,
    onSurface = TextoOscuro,
    surfaceTint = AzulMedio
)

@Composable
fun ContactosTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography(),
        content = content
    )
}