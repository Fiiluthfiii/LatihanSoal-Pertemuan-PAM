package com.example.mobileappminggu1.ui.asisten

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mobileappminggu1.ai.AsistenLaporan
import com.example.mobileappminggu1.ai.SaranLaporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface AsistenUiState {
    data object Kosong : AsistenUiState
    data object Memuat : AsistenUiState
    data class Saran(val data: SaranLaporan) : AsistenUiState
    data class Gagal(val pesan: String) : AsistenUiState
}

class AsistenViewModel(private val asisten: AsistenLaporan) : ViewModel() {
    private val _state = MutableStateFlow<AsistenUiState>(AsistenUiState.Kosong)
    val state: StateFlow<AsistenUiState> = _state.asStateFlow()

    fun minta(judul: String, lokasi: String, deskripsi: String) {
        if (judul.isBlank() && deskripsi.isBlank()) return
        _state.value = AsistenUiState.Memuat
        viewModelScope.launch {
            _state.value = asisten.sarankan(judul, lokasi, deskripsi).fold(
                onSuccess = { AsistenUiState.Saran(it) },
                onFailure = { AsistenUiState.Gagal(it.message ?: "Asisten gagal menjawab") },
            )
        }
    }
}
