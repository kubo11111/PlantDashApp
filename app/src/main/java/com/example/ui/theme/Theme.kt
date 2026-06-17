package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val EmeraldMossLight = lightColorScheme(
    primary = Color(0xFF3A6931),
    secondary = Color(0xFF424940),
    tertiary = Color(0xFFD8E7D1),
    background = Color(0xFFFBFCF8),
    surface = Color.White,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = Color(0xFF191C19),
    onSurface = Color(0xFF191C19)
)

private val EmeraldMossDark = darkColorScheme(
    primary = Color(0xFF4ADE80),
    secondary = Color(0xFF424940),
    tertiary = Color(0xFFD8E7D1),
    background = Color(0xFF111F0E),
    surface = Color(0xFF1D2A1C),
    onPrimary = Color.Black,
    onSecondary = Color.White,
    onBackground = Color(0xFFE2EAF0),
    onSurface = Color(0xFFE2EAF0)
)

private val RusticAmberLight = lightColorScheme(
    primary = Color(0xFFD97706),
    secondary = Color(0xFF78350F),
    tertiary = Color(0xFFFEF3C7),
    background = Color(0xFFFFFBEB),
    surface = Color.White,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = Color(0xFF291A07),
    onSurface = Color(0xFF291A07)
)

private val RusticAmberDark = darkColorScheme(
    primary = Color(0xFFFBBF24),
    secondary = Color(0xFFB45309),
    tertiary = Color(0xFFFEF3C7),
    background = Color(0xFF1C130C),
    surface = Color(0xFF2E1F14),
    onPrimary = Color.Black,
    onSecondary = Color.White,
    onBackground = Color(0xFFFFFBEB),
    onSurface = Color(0xFFFFFBEB)
)

private val LavenderMistLight = lightColorScheme(
    primary = Color(0xFF8B5CF6),
    secondary = Color(0xFF4C1D95),
    tertiary = Color(0xFFEDE9FE),
    background = Color(0xFFFAFAFE),
    surface = Color.White,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = Color(0xFF1B1439),
    onSurface = Color(0xFF1B1439)
)

private val LavenderMistDark = darkColorScheme(
    primary = Color(0xFFA78BFA),
    secondary = Color(0xFF7C3AED),
    tertiary = Color(0xFFEDE9FE),
    background = Color(0xFF0F0B1E),
    surface = Color(0xFF1B1439),
    onPrimary = Color.Black,
    onSecondary = Color.White,
    onBackground = Color(0xFFFAFAFE),
    onSurface = Color(0xFFFAFAFE)
)

private val CoralReefLight = lightColorScheme(
    primary = Color(0xFFF43F5E),
    secondary = Color(0xFF881337),
    tertiary = Color(0xFFFFE4E6),
    background = Color(0xFFFFFDFD),
    surface = Color.White,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = Color(0xFF37121A),
    onSurface = Color(0xFF37121A)
)

private val CoralReefDark = darkColorScheme(
    primary = Color(0xFFFDA4AF),
    secondary = Color(0xFFE11D48),
    tertiary = Color(0xFFFFE4E6),
    background = Color(0xFF1E0A0E),
    surface = Color(0xFF37121A),
    onPrimary = Color.Black,
    onSecondary = Color.White,
    onBackground = Color(0xFFFFFDFD),
    onSurface = Color(0xFFFFFDFD)
)

private val CosmicSlateLight = lightColorScheme(
    primary = Color(0xFF0D9488),
    secondary = Color(0xFF115E59),
    tertiary = Color(0xFFCCFBF1),
    background = Color(0xFFF0FDFA),
    surface = Color.White,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = Color(0xFF142424),
    onSurface = Color(0xFF142424)
)

private val CosmicSlateDark = darkColorScheme(
    primary = Color(0xFF2DD4BF),
    secondary = Color(0xFF14B8A6),
    tertiary = Color(0xFFCCFBF1),
    background = Color(0xFF0B1414),
    surface = Color(0xFF142424),
    onPrimary = Color.Black,
    onSecondary = Color.White,
    onBackground = Color(0xFFF0FDFA),
    onSurface = Color(0xFFF0FDFA)
)

@Composable
fun MyApplicationTheme(
    themeName: String = "Emerald Moss",
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // Preserve our beautiful crafted botanical brand colors
    content: @Composable () -> Unit,
) {
    val colorScheme = when (themeName) {
        "Rustic Amber" -> if (darkTheme) RusticAmberDark else RusticAmberLight
        "Lavender Mist" -> if (darkTheme) LavenderMistDark else LavenderMistLight
        "Coral Reef" -> if (darkTheme) CoralReefDark else CoralReefLight
        "Cosmic Slate" -> if (darkTheme) CosmicSlateDark else CosmicSlateLight
        else -> if (darkTheme) EmeraldMossDark else EmeraldMossLight
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
