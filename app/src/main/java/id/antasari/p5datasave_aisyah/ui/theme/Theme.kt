package id.antasari.p5datasave_aisyah.ui.theme // <-- Perhatikan ini

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable

@Composable
fun AisyahTheme( // <-- Ganti nama fungsi
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val scheme = if (darkTheme) DarkColors else LightColors

    MaterialTheme(
        colorScheme = scheme,
        typography = AisyahTypography, // <-- Ganti ke Typography-mu
        shapes = AisyahShapes, // <-- Ganti ke Shapes-mu
        content = content
    )
}