package id.antasari.p5datasave_aisyah.ui.screens // <-- Package-mu

import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Spa // <-- Ikon bungamu
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import id.antasari.p5datasave_aisyah.ui.components.InfoBanner // <-- Import-mu
import id.antasari.p5datasave_aisyah.ui.components.AisyahChip // <-- Import-mu

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AboutScreen() {
    val ctx = LocalContext.current
    val pkg = ctx.packageName

    // Ambil versionName & versionCode via PackageManager
    val pm = ctx.packageManager
    val pInfo = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        pm.getPackageInfo(pkg, PackageManager.PackageInfoFlags.of(0))
    } else {
        @Suppress("DEPRECATION")
        pm.getPackageInfo(pkg, 0)
    }
    val versionName = pInfo.versionName ?: "-"
    val versionCode: Long = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
        pInfo.longVersionCode
    } else {
        @Suppress("DEPRECATION")
        pInfo.versionCode.toLong()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()) // Bikin halaman bisa scroll
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Kartu utama About
        Surface(shape = MaterialTheme.shapes.large, tonalElevation = 1.dp) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text(
                    "About Aisyah App", // <-- Kustomisasi
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )

                // Header ikon nama app
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Start
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Spa, // <-- Ikon bungamu
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Spacer(Modifier.width(8.dp))
                    Column {
                        Text("Aisyah App", style = MaterialTheme.typography.titleSmall) // <-- Kustomisasi
                        Text(
                            "Keep-Value Data Saver",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                // App info
                Surface(
                    shape = MaterialTheme.shapes.medium,
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                    tonalElevation = 0.dp
                ) {
                    Column(
                        Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        RowInfo("Package", pkg)
                        RowInfo("Version", "$versionName ($versionCode)")
                    }
                }

                // Quick Tips (chips)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Outlined.Info,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Spacer(Modifier.width(6.dp))
                    Text("Quick Tips", style = MaterialTheme.typography.titleSmall)
                }
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    AisyahChip("SharedPreferences = key-value") // <-- Chip-mu
                    AisyahChip("Cocok: data kecil")
                    AisyahChip("File Handling = teks panjang")
                    AisyahChip("Internal storage (aman)")
                    AisyahChip("Tanpa runtime permission")
                    AisyahChip("Material 3 + Compose")
                }

                // Banner catatan singkat
                InfoBanner(
                    text = "Praktikum menekankan pemisahan layer: UI -> ViewModel -> Repository agar kode mudah diuji & dipelihara."
                )

                // Share App
                FilledTonalButton(
                    onClick = {
                        val intent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(
                                Intent.EXTRA_TEXT,
                                "Cek aplikasi Aisyah App: praktik menyimpan data sederhana (SharedPreferences & File Handling).\nPackage: $pkg, Version: $versionName ($versionCode)."
                            )
                        }
                        ctx.startActivity(Intent.createChooser(intent, "Share Aisyah App"))
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Share App")
                }
            }
        }
    }
}

@Composable
private fun RowInfo(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, style = MaterialTheme.typography.labelMedium)
        Text(value, style = MaterialTheme.typography.bodySmall, color = Color.Unspecified)
    }
}