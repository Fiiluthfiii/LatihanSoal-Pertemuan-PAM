package com.example.mobileappminggu1.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mobileappminggu1.model.Laporan
import com.example.mobileappminggu1.model.StatusLaporan

fun laporanBelumSelesaiTerbaru(daftar: List<Laporan>): List<Laporan> = daftar
    .filter { it.status != StatusLaporan.Selesai }
    .sortedByDescending { it.waktu }

@Composable
fun LayarUtama(
    daftar: List<Laporan>,
    modifier: Modifier = Modifier,
    onKlikLaporan: (Laporan) -> Unit = {},
) {
    val hasil = laporanBelumSelesaiTerbaru(daftar)
    LazyColumn(modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { SapaanPelapor("Firman", daftar.size) }
        item { Text("Belum selesai - terbaru di atas") }
        items(hasil, key = { it.id }) { KartuLaporan(it, onKlik = { onKlikLaporan(it) }) }
    }
}
