package pnm.tigad.artspace.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

// 🎨 Palet warna maroon
val MaroonLight = Color(0xFF6A0D0D)
val MaroonDark = Color(0xFF4A0707)
val MaroonGrey = Color(0xFFB38B8B)
val PinkAccent = Color(0xFFFFC1C1)

// 🌙 Tema Dark
private val DarkColorScheme = darkColorScheme(
    primary = MaroonDark,
    onPrimary = Color.White,
    secondary = MaroonGrey,
    tertiary = PinkAccent
)

// ☀️ Tema Light
private val LightColorScheme = lightColorScheme(
    primary = MaroonLight,
    onPrimary = Color.White,
    secondary = MaroonGrey,
    tertiary = PinkAccent,
    background = Color(0xFFFFF9F9),
    surface = Color.White
)

@Composable
fun ArtSpaceTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // ⛔ Dinonaktifkan agar tidak ambil warna dari wallpaper
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view)
                .isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
