package id.antasari.p5datasave_aisyah.navigation // <-- Package-mu

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import id.antasari.p5datasave_aisyah.ui.screens.AboutScreen
import id.antasari.p5datasave_aisyah.ui.screens.FilesScreen
import id.antasari.p5datasave_aisyah.ui.screens.HomeScreen
import id.antasari.p5datasave_aisyah.ui.screens.SharedPrefsScreen

@Composable
fun NavGraph(
    nav: NavHostController,
    pad: PaddingValues,
    onDarkChanged: (Boolean) -> Unit // <-- TAMBAHKAN INI
) {
    NavHost(
        navController = nav,
        startDestination = Dest.startRoute,
        modifier = Modifier.padding(pad)
    ) {
        composable(Dest.Home.route) { HomeScreen(nav) }
        // Berikan callback-nya ke SharedPrefsScreen
        composable(Dest.SP.route) { SharedPrefsScreen(onDarkChanged = onDarkChanged) } // <-- UBAH INI
        composable(Dest.Files.route) { FilesScreen() }
        composable(Dest.About.route) { AboutScreen() }
    }
}