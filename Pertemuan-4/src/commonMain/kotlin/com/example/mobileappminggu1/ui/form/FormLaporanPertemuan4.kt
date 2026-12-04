package com.example.mobileappminggu1.ui.form

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun FormLaporanPertemuan4(
    selesai: (judul: String, lokasi: String, deskripsi: String) -> Unit,
    onBatal: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: FormLaporanViewModel = viewModel { FormLaporanViewModel() },
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(state.berhasil) {
        if (state.berhasil) selesai(state.judul, state.lokasi, state.deskripsi)
    }

    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Text("Form Laporan Pertemuan 4")
        KolomTeks(state.judul, "Judul", viewModel::ubahJudul, error = state.pesanError?.takeIf { state.judul.length < 3 })
        KolomTeks(state.lokasi, "Lokasi", viewModel::ubahLokasi)
        KolomTeks(state.deskripsi, "Deskripsi", viewModel::ubahDeskripsi)
        state.pesanError?.let { Text(it) }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
            Button(onClick = { viewModel.kirim() }, modifier = Modifier.weight(1f)) { Text("Kirim") }
            OutlinedButton(onClick = viewModel::kosongkan, modifier = Modifier.weight(1f)) { Text("Kosongkan") }
        }
        OutlinedButton(onClick = onBatal, modifier = Modifier.fillMaxWidth()) { Text("Batal") }
    }
}
