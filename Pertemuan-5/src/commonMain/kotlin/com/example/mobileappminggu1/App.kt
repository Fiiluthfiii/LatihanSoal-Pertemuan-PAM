package com.example.mobileappminggu1

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.mobileappminggu1.data.RepositoriLaporanOffline
import com.example.mobileappminggu1.data.SumberLaporanJaringanApi
import com.example.mobileappminggu1.data.jaringan.Api
import com.example.mobileappminggu1.data.jaringan.buatHttpClient
import com.example.mobileappminggu1.data.local.DatabaseDriverFactory
import com.example.mobileappminggu1.data.local.LaporanDatabase
import com.example.mobileappminggu1.data.SumberLaporanOffline
import com.example.mobileappminggu1.di.semuaModule
import com.example.mobileappminggu1.navigasi.RuteBeranda
import com.example.mobileappminggu1.navigasi.RuteAsisten
import com.example.mobileappminggu1.navigasi.RuteDetail
import com.example.mobileappminggu1.navigasi.RuteForm
import com.example.mobileappminggu1.navigasi.RuteProfil
import com.example.mobileappminggu1.navigasi.RuteRiwayat
import com.example.mobileappminggu1.navigasi.pindahTab
import com.example.mobileappminggu1.ui.form.FormLaporanJaringanScreen
import com.example.mobileappminggu1.ui.LayarDaftarJaringan
import com.example.mobileappminggu1.ui.detail.DetailViewModel
import com.example.mobileappminggu1.ui.detail.LayarDetail
import com.example.mobileappminggu1.ui.asisten.AsistenViewModel
import com.example.mobileappminggu1.ui.asisten.LayarAsistenP9
import org.koin.compose.KoinApplication
import org.koin.compose.viewmodel.koinViewModel
import kotlinx.coroutines.launch

private data class Tab(val nama: String, val rute: Any)

private val tabBawah = listOf(
    Tab("Beranda", RuteBeranda),
    Tab("Riwayat", RuteRiwayat),
    Tab("Profil", RuteProfil),
)

@Composable
fun App(databaseDriverFactory: DatabaseDriverFactory) {
    KoinApplication(application = { modules(semuaModule) }) {
        MaterialTheme {
        val nav = rememberNavController()
        val scope = rememberCoroutineScope()
        val database = remember { LaporanDatabase(databaseDriverFactory.createDriver()) }
        val penyimpananDraft = remember { PenyimpananDraft(database) }
        val repository = remember {
            val api = Api(buatHttpClient())
            val jaringan = SumberLaporanJaringanApi(api)
            RepositoriLaporanOffline(
                lokal = SumberLaporanOffline(database, jaringan),
                scope = scope,
            )
        }
        val daftarState by repository.state.collectAsStateWithLifecycle()
        LaunchedEffect(repository) { repository.segarkan() }
        val entri by nav.currentBackStackEntryAsState()
        val tujuan = entri?.destination
        val diTab = tabBawah.any { tujuan?.hasRoute(it.rute::class) == true }

        Scaffold(
            bottomBar = {
                if (diTab) {
                    NavigationBar {
                        tabBawah.forEach { tab ->
                            NavigationBarItem(
                                selected = tujuan?.hasRoute(tab.rute::class) == true,
                                onClick = { pindahTab(nav, tab.rute) },
                                icon = { Text(tab.nama.take(1)) },
                                label = { Text(tab.nama) },
                            )
                        }
                    }
                }
            },
            floatingActionButton = {
                if (tujuan?.hasRoute(RuteBeranda::class) == true) {
                    FloatingActionButton(onClick = { nav.navigate(RuteForm) }) { Text("+") }
                }
            },
        ) { jarak ->
            NavHost(
                navController = nav,
                startDestination = RuteBeranda,
                modifier = Modifier.padding(jarak),
            ) {
                composable<RuteBeranda> {
                    LayarDaftarJaringan(
                        state = daftarState,
                        onCobaLagi = { scope.launch { repository.segarkan() } },
                        onKlikLaporan = { nav.navigate(RuteDetail(it.id)) },
                    )
                }
                composable<RuteRiwayat> {
                    LayarDaftarJaringan(
                        state = daftarState,
                        onCobaLagi = { scope.launch { repository.segarkan() } },
                        onKlikLaporan = { nav.navigate(RuteDetail(it.id)) },
                    )
                }
                composable<RuteProfil> {
                    androidx.compose.foundation.layout.Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(12.dp),
                    ) {
                        Text("Profil Firman Luthfiansyah\nNIM: 124140044")
                        androidx.compose.material3.Button(onClick = { nav.navigate(RuteAsisten) }) {
                            Text("Buka Asisten Laporan")
                        }
                    }
                }
                composable<RuteAsisten> {
                    val viewModel: AsistenViewModel = koinViewModel()
                    LayarAsistenP9(viewModel)
                }
                composable<RuteForm> {
                    FormLaporanJaringanScreen(
                        repository = repository,
                        penyimpananDraft = penyimpananDraft,
                        selesai = { nav.popBackStack() },
                        onBatal = { nav.popBackStack() },
                    )
                }
                composable<RuteDetail> { backStackEntry ->
                    val rute = backStackEntry.toRoute<RuteDetail>()
                    val viewModel = remember(rute.id) { DetailViewModel(rute.id, repository) }
                    LayarDetail(viewModel, onKembali = { nav.popBackStack() })
                }
            }
        }
        }
    }
}
