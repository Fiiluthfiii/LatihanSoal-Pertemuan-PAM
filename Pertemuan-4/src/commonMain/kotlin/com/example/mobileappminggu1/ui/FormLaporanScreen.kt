package com.example.mobileappminggu1.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun FormLaporanScreen(
    selesai: () -> Unit,
    onBatal: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var terkirim by remember { mutableStateOf(false) }
    LaunchedEffect(terkirim) {
        if (terkirim) selesai()
    }
    var judul by remember { mutableStateOf("") }
    Column(modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Form Laporan")
        TextField(judul, { judul = it }, label = { Text("Judul") }, modifier = Modifier.fillMaxWidth())
        Button(onClick = { terkirim = true }, enabled = judul.isNotBlank()) { Text("Kirim") }
        OutlinedButton(onClick = onBatal) { Text("Batal") }
    }
}
