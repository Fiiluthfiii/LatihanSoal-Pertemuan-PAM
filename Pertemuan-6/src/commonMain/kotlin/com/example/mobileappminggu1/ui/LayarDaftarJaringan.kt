package com.example.mobileappminggu1.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mobileappminggu1.data.DaftarLaporanUiState
import com.example.mobileappminggu1.model.Laporan

@Composable
fun LayarDaftarJaringan(
    state: DaftarLaporanUiState,
    onCobaLagi: () -> Unit,
    onKlikLaporan: (Laporan) -> Unit = {},
    modifier: Modifier = Modifier,
) {
    when (state) {
        DaftarLaporanUiState.Memuat -> Box(modifier.fillMaxSize(), Alignment.Center) { CircularProgressIndicator() }
        DaftarLaporanUiState.Kosong -> Box(modifier.fillMaxSize(), Alignment.Center) { Text("Belum ada laporan") }
        is DaftarLaporanUiState.Error -> Box(modifier.fillMaxSize().padding(16.dp), Alignment.Center) {
            androidx.compose.foundation.layout.Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Gagal memuat: ${state.pesan}")
                Button(onClick = onCobaLagi) { Text("Coba lagi") }
            }
        }
        is DaftarLaporanUiState.Berhasil -> androidx.compose.foundation.lazy.LazyColumn(
            modifier = modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item { Text("Daftar Laporan dari Jaringan") }
            items(state.daftar.size, key = { state.daftar[it].id }) { indeks ->
                KartuLaporan(state.daftar[indeks], onKlik = { onKlikLaporan(state.daftar[indeks]) })
            }
        }
    }
}
