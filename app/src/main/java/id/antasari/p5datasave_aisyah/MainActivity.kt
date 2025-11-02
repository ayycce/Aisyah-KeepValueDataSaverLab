package id.antasari.p5datasave_aisyah // <-- Package-mu

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape // <-- Baru
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Spa // <-- Ikon bungamu
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource // <-- Baru
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import id.antasari.p5datasave_aisyah.data.prefs.PreferencesRepository
import id.antasari.p5datasave_aisyah.navigation.Dest
import id.antasari.p5datasave_aisyah.navigation.NavGraph
import id.antasari.p5datasave_aisyah.navigation.navigateSingleTopTo // <-- Helper navigasimu
import id.antasari.p5datasave_aisyah.ui.theme.AisyahTheme

// Ukuran AppBar baru
private val APP_BAR_HEIGHT = 128.dp
private val LOGO_BADGE_SIZE = 56.dp
private val LOGO_BADGE_PADDING = 12.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { AisyahApp() }
    }
}

@Composable
private fun AisyahApp() {
    val nav = rememberNavController()
    val ctx = LocalContext.current
    val repo = remember { PreferencesRepository(ctx) }
    var dark by rememberSaveable { mutableStateOf(repo.load().dark) }

    // Ambil route saat ini untuk status 'selected' di BottomBar
    val backStackEntry by nav.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    AisyahTheme(darkTheme = dark) {
        Scaffold(
            topBar = { AisyahTopBar() }, // <-- TopBar baru kita
            bottomBar = {
                NavigationBar {
                    Dest.all.forEach { d ->
                        NavigationBarItem(
                            selected = currentRoute == d.route,
                            onClick = { nav.navigateSingleTopTo(d.route) }, // <-- Pakai helper
                            icon = { Icon(d.icon, contentDescription = d.label) },
                            label = { Text(d.label) }
                        )
                    }
                }
            }
        ) { pad ->
            NavGraph(
                nav = nav,
                pad = pad,
                onDarkChanged = { isDark ->
                    dark = isDark
                    val current = repo.load()
                    repo.save(current.copy(dark = isDark))
                }
            )
        }
    }
}

// === INI ADALAH TOPBAR FINAL YANG SUDAH DIPOLES ===
@Composable
private fun AisyahTopBar() {
    val ctx = LocalContext.current

    // Logika untuk mencari logo 'ic_aisyah_foreground'
    // Ini dicari di folder 'drawable', BUKAN 'mipmap'
    val logoDrawableId = run {
        val p = ctx.packageName
        fun id(name: String, type: String) = ctx.resources.getIdentifier(name, type, p)

        // Coba cari 'ic_aisyah_foreground'
        id("ic_aisyah_foreground", "drawable").takeIf { it != 0 }
        // Jika tidak ada, cari 'ic_launcher_foreground'
            ?: id("ic_launcher_foreground", "drawable").takeIf { it != 0 }
            ?: 0
    }

    Surface(
        tonalElevation = 3.dp, // Sedikit bayangan
        color = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .windowInsetsPadding(WindowInsets.statusBars) // Aman dari notch
                .height(APP_BAR_HEIGHT) // Tinggi baru
                .padding(top = 8.dp, bottom = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Badge bulat untuk logo
            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.primary // Warna pink soft-mu
            ) {
                // Jika logo (ic_aisyah_foreground) ditemukan di 'drawable'
                if (logoDrawableId != 0) {
                    Icon(
                        painter = painterResource(id = logoDrawableId),
                        contentDescription = "Aisyah Logo",
                        tint = MaterialTheme.colorScheme.onPrimary, // Warna teks di atas pink
                        modifier = Modifier
                            .size(LOGO_BADGE_SIZE)
                            .padding(LOGO_BADGE_PADDING)
                    )
                } else {
                    // Fallback jika logo tidak ditemukan (pakai ikon bunga 🌸)
                    Icon(
                        imageVector = Icons.Outlined.Spa,
                        contentDescription = "Aisyah Logo",
                        tint = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier
                            .size(LOGO_BADGE_SIZE)
                            .padding(LOGO_BADGE_PADDING)
                    )
                }
            }
            Spacer(Modifier.height(8.dp))
            Text(
                text = "Aisyah", // Nama App
                style = MaterialTheme.typography.headlineSmall // Teks lebih besar
            )
        }
    }
}