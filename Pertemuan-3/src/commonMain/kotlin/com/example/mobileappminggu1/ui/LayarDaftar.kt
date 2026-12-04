package com.example.mobileappminggu1.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mobileappminggu1.model.Laporan

@Composable
fun LayarDaftar(daftar: List<Laporan>, modifier: Modifier = Modifier) {
    LayarDaftar(daftar, Arrangement.spacedBy(12.dp), modifier)
}

@Composable
fun LayarDaftar(daftar: List<Laporan>, susunan: Arrangement.Vertical,
                modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().padding(16.dp), verticalArrangement = susunan) {
        Text("Daftar Laporan")
        daftar.forEach { KartuLaporan(it, ringkas = true) }
    }
}

@Composable
fun LayarDaftarLazy(daftar: List<Laporan>, modifier: Modifier = Modifier) {
    LazyColumn(modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { Text("Daftar Laporan (LazyColumn)") }
        items(daftar, key = { it.id }) { KartuLaporan(it, ringkas = true) }
    }
}
