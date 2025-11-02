package id.antasari.p5datasave_aisyah.ui.theme // Package-mu

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// === PALET WARNA SOFT/LUCU ===
val SoftPink = Color(0xFFF4C2D8)  // Pink muda (untuk SharedPreferences)
val SoftBlue = Color(0xFFAEC6F5)  // Biru muda (untuk Files)
val SoftLavender = Color(0xFFD6C6F5) // Ungu muda (tertiary)
val SoftMint = Color(0xFFAAF0D1)   // Hijau muda (secondary)

// Warna Latar (Background)
val SoftBg = Color(0xFFFFF8FB)     // Latar belakang (sangat soft pink-putih)
val SoftOnBg = Color(0xFF1F1A1C) // Teks di atas latar

// === TEMA TERANG (LIGHT) ===
val LightColors = lightColorScheme(
    primary = SoftPink,           // Warna utama (mis. tombol)
    onPrimary = Color(0xFF4E1D31),  // Teks di atas warna utama
    secondary = SoftMint,
    onSecondary = Color(0xFF003828),
    tertiary = SoftLavender,
    background = SoftBg,          // Latar belakang aplikasi
    onBackground = SoftOnBg,      // Teks di atas latar
    surface = Color(0xFFFFFFFF),  // Warna kartu (Card)
    onSurface = SoftOnBg,
    surfaceVariant = Color(0xFFF3DFE3), // Kartu/komponen yang sedikit beda
    onSurfaceVariant = Color(0xFF504347), // Teks di atas surfaceVariant
    outline = Color(0xFF827377)
)

// === TEMA GELAP (DARK) ===
val DarkColors = darkColorScheme(
    primary = SoftPink,           // Warna utama tetap pink di dark mode
    onPrimary = Color(0xFF4E1D31),
    secondary = SoftMint,
    onSecondary = Color(0xFF003828),
    tertiary = SoftLavender,
    background = Color(0xFF1F1A1C), // Latar belakang gelap
    onBackground = Color(0xFFEBE0E2), // Teks di atas latar gelap
    surface = Color(0xFF241F21),  // Warna kartu (Card) di dark mode
    onSurface = Color(0xFFEBE0E2),
    surfaceVariant = Color(0xFF504347),
    onSurfaceVariant = Color(0xFFD4C2C7),
    outline = Color(0xFF9C8D91)
)