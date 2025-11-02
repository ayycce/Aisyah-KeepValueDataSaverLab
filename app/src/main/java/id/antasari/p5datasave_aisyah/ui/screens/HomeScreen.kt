package id.antasari.p5datasave_aisyah.ui.screens // <-- Package-mu

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Folder
import androidx.compose.material.icons.outlined.Storage
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign // <-- Import TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import id.antasari.p5datasave_aisyah.navigation.Dest
import id.antasari.p5datasave_aisyah.ui.components.GradientCard
import id.antasari.p5datasave_aisyah.ui.components.AisyahChip // <-- Chip-mu
import id.antasari.p5datasave_aisyah.ui.components.InfoBanner // <-- Banner baru
import id.antasari.p5datasave_aisyah.ui.theme.SoftBlue // <-- Warna soft-mu
import id.antasari.p5datasave_aisyah.ui.theme.SoftPink // <-- Warna soft-mu
import id.antasari.p5datasave_aisyah.navigation.navigateSingleTopTo // <-- TAMBAH INI

@Composable
fun HomeScreen(nav: NavController) {
    val scroll = rememberScrollState()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scroll)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Title & badge
        Text(
            text = "Keep-Value Data Saver Lab",
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurface, // <-- FIXED: Comma added here
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )
        AisyahChip("Educational Practicum Project") // <-- Chip-mu

        // Card: SharedPreferences (PINK)
        GradientCard(
            icon = Icons.Outlined.Storage,
            title = "SharedPreferences Demo",
            subtitle = "Save small data like name & NIM using key-value pairs",
            chips = listOf("Key-Value", "Persistent"),
            from = SoftPink, // <-- Warna-mu
            to = SoftPink.copy(alpha = .82f),
            onClick = { nav.navigateSingleTopTo(Dest.SP.route) } // <-- GANTI INI
        )

        // Card: File Handling (BIRU)
        GradientCard(
            icon = Icons.Outlined.Folder,
            title = "File Handling Demo",
            subtitle = "Write & read notes in internal storage",
            chips = listOf("Text Files", "Storage"),
            from = SoftBlue, // <-- Warna-mu
            to = SoftBlue.copy(alpha = .85f),
            onClick = { nav.navigateSingleTopTo(Dest.Files.route) } // <-- GANTI INI
        )

        // Info banner quick tips kecil
        Spacer(Modifier.height(4.dp))
        InfoBanner("Tip: SharedPreferences cocok untuk data kecil (string/boolean). File lebih fleksibel untuk teks panjang.")
    }
}
