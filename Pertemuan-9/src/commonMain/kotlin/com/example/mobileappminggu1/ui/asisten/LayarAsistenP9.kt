package com.example.mobileappminggu1.ui.asisten

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun LayarAsistenP9(viewModel: AsistenViewModel, modifier: Modifier = Modifier) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    var judul by remember { mutableStateOf("") }
    var lokasi by remember { mutableStateOf("") }
    var deskripsi by remember { mutableStateOf("") }
    Column(modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text("Asisten Laporan", style = MaterialTheme.typography.titleLarge)
        Kolom("Judul", judul) { judul = it }
        Kolom("Lokasi", lokasi) { lokasi = it }
        Kolom("Deskripsi", deskripsi) { deskripsi = it }
        Button(onClick = { viewModel.minta(judul, lokasi, deskripsi) }, enabled = state !is AsistenUiState.Memuat) {
            Text("Minta saran")
        }
        when (val hasil = state) {
            AsistenUiState.Kosong -> Text("Isi laporan lalu tekan Minta saran.")
            AsistenUiState.Memuat -> CircularProgressIndicator()
            is AsistenUiState.Gagal -> Text("Gagal: ${hasil.pesan}", color = MaterialTheme.colorScheme.error)
            is AsistenUiState.Saran -> Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("Kategori: ${hasil.data.kategori}")
                    Text("Urgensi: ${hasil.data.urgensi}")
                    Text(hasil.data.alasan)
                }
            }
        }
    }
}

@Composable
private fun Kolom(label: String, value: String, onValueChange: (String) -> Unit) {
    OutlinedTextField(value, onValueChange, label = { Text(label) }, modifier = Modifier.fillMaxWidth())
}
