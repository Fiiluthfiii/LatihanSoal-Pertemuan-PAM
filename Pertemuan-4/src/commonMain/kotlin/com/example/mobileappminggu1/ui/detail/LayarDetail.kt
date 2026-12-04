package com.example.mobileappminggu1.ui.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.mobileappminggu1.model.StatusLaporan
import com.example.mobileappminggu1.ui.BarisLokasi
import com.example.mobileappminggu1.ui.LabelStatus

@Composable
fun LayarDetail(
    viewModel: DetailViewModel,
    onKembali: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    Column(modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        TextButton(onClick = onKembali) { Text("Kembali") }
        when (val isi = state) {
            DetailUiState.Memuat -> CircularProgressIndicator()
            is DetailUiState.TidakDitemukan -> Text("Laporan #${isi.id} tidak ditemukan.")
            is DetailUiState.Ditemukan -> {
                val laporan = isi.laporan
                Text(laporan.judul)
                LabelStatus(laporan.status)
                BarisLokasi(laporan.lokasi, "ID ${laporan.id}")
                Text(laporan.deskripsi)
                Button(onClick = { viewModel.ubahStatus(StatusLaporan.Diproses) }) { Text("Proses") }
                OutlinedButton(onClick = { viewModel.ubahStatus(StatusLaporan.Selesai) }) { Text("Selesai") }
            }
        }
    }
}
