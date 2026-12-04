package com.example.mobileappminggu1.ui.form

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val deskripsi: String = "",
    val pesanError: String? = null,
    val berhasil: Boolean = false,
)

class FormLaporanViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState: StateFlow<FormLaporanUiState> = _uiState.asStateFlow()

    fun ubahJudul(nilai: String) {
        _uiState.value = _uiState.value.copy(judul = nilai, pesanError = null)
    }

    fun ubahLokasi(nilai: String) {
        _uiState.value = _uiState.value.copy(lokasi = nilai)
    }

    fun ubahDeskripsi(nilai: String) {
        _uiState.value = _uiState.value.copy(deskripsi = nilai)
    }

    fun kosongkan() {
        _uiState.value = FormLaporanUiState()
    }

    fun kirim(): Boolean {
        val state = _uiState.value
        if (state.judul.trim().length < 3) {
            _uiState.value = state.copy(pesanError = "Judul minimal 3 huruf")
            return false
        }
        if (state.lokasi.isBlank() || state.deskripsi.isBlank()) {
            _uiState.value = state.copy(pesanError = "Lokasi dan deskripsi wajib diisi")
            return false
        }
        _uiState.value = state.copy(pesanError = null, berhasil = true)
        return true
    }
}
