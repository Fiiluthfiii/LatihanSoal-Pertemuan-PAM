package com.example.mobileappminggu1.latihan

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.material3.Text
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

/** Contoh tiga cara menyimpan state Compose sesuai soal Pertemuan 4. */
@Composable
fun ContohTigaState() {
    var biasa by remember { mutableStateOf("") }
    var tersimpanSaatRotasi by rememberSaveable { mutableStateOf("") }
    var stateHoisting by rememberSaveable { mutableStateOf("") }
    Text("remember=$biasa | rememberSaveable=$tersimpanSaatRotasi | hoisting=$stateHoisting")
}

/** StateFlow selalu mengirim nilai terbaru kepada collector; contoh pembalikan urutan ada di sini. */
fun contohStateFlowTerbalik(): StateFlow<List<String>> {
    val state = MutableStateFlow(listOf("judul", "lokasi", "deskripsi"))
    state.value = state.value.reversed()
    return state
}
