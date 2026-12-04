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
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mobileappminggu1.data.DraftLaporan
import com.example.mobileappminggu1.data.PenyimpananDraft
import com.example.mobileappminggu1.data.RepositoriLaporan
import com.example.mobileappminggu1.data.jaringan.pesanUntuk
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class FormJaringanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val deskripsi: String = "",
    val sedangKirim: Boolean = false,
    val pesan: String? = null,
    val terkirim: Boolean = false,
) {
    val valid: Boolean get() = judul.trim().length >= 3 && lokasi.isNotBlank() && deskripsi.isNotBlank()
}

class FormLaporanJaringanViewModel(
    private val repository: RepositoriLaporan,
    private val penyimpananDraft: PenyimpananDraft? = null,
) : ViewModel() {
    private val draft = penyimpananDraft?.ambil() ?: DraftLaporan()
    private val _state = MutableStateFlow(FormJaringanUiState(draft.judul, draft.lokasi, draft.deskripsi))
    val state = _state.asStateFlow()

    fun judul(nilai: String) = ubah { copy(judul = nilai, pesan = null) }
    fun lokasi(nilai: String) = ubah { copy(lokasi = nilai, pesan = null) }
    fun deskripsi(nilai: String) = ubah { copy(deskripsi = nilai, pesan = null) }

    fun kosongkan() {
        penyimpananDraft?.hapus()
        _state.value = FormJaringanUiState()
    }

    private fun ubah(perbarui: FormJaringanUiState.() -> FormJaringanUiState) {
        val baru = _state.value.perbarui()
        _state.value = baru
        penyimpananDraft?.simpan(DraftLaporan(baru.judul, baru.lokasi, baru.deskripsi))
    }

    fun kirim() {
        val isi = _state.value
        if (!isi.valid) {
            _state.value = isi.copy(pesan = "Judul minimal 3 huruf, lokasi, dan deskripsi wajib diisi")
            return
        }
        _state.value = isi.copy(sedangKirim = true, pesan = null)
        viewModelScope.launch {
            try {
                repository.kirim(isi.judul.trim(), isi.lokasi.trim(), isi.deskripsi.trim())
                penyimpananDraft?.hapus()
                _state.value = FormJaringanUiState(pesan = "Laporan terkirim", terkirim = true)
            } catch (galat: Throwable) {
                _state.value = isi.copy(sedangKirim = false, pesan = pesanUntuk(galat))
            }
        }
    }
}

@Composable
fun FormLaporanJaringanScreen(
    repository: RepositoriLaporan,
    selesai: () -> Unit,
    onBatal: () -> Unit,
    penyimpananDraft: PenyimpananDraft? = null,
    modifier: Modifier = Modifier,
    viewModel: FormLaporanJaringanViewModel = viewModel {
        FormLaporanJaringanViewModel(repository, penyimpananDraft)
    },
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    LaunchedEffect(state.terkirim) { if (state.terkirim) selesai() }
    Column(modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Kirim Laporan")
        KolomTeks(state.judul, "Judul", viewModel::judul)
        KolomTeks(state.lokasi, "Lokasi", viewModel::lokasi)
        KolomTeks(state.deskripsi, "Deskripsi", viewModel::deskripsi)
        state.pesan?.let { Text(it) }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
            Button(onClick = viewModel::kirim, enabled = !state.sedangKirim, modifier = Modifier.weight(1f)) { Text("Kirim") }
            OutlinedButton(onClick = viewModel::kosongkan, modifier = Modifier.weight(1f)) { Text("Kosongkan") }
        }
        OutlinedButton(onClick = onBatal, modifier = Modifier.fillMaxWidth()) { Text("Batal") }
    }
}
