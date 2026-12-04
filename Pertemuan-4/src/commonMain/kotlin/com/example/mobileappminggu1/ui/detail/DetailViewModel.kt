package com.example.mobileappminggu1.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mobileappminggu1.data.RepositoriPertemuan4
import com.example.mobileappminggu1.model.Laporan
import com.example.mobileappminggu1.model.StatusLaporan
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

sealed interface DetailUiState {
    data object Memuat : DetailUiState
    data class Ditemukan(val laporan: Laporan) : DetailUiState
    data class TidakDitemukan(val id: Int) : DetailUiState
}

class DetailViewModel(
    private val id: Int,
    private val repositori: RepositoriPertemuan4,
) : ViewModel() {
    val state: StateFlow<DetailUiState> = repositori.pantauSatu(id)
        .map { laporan ->
            if (laporan == null) DetailUiState.TidakDitemukan(id)
            else DetailUiState.Ditemukan(laporan)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), DetailUiState.Memuat)

    fun ubahStatus(status: StatusLaporan) = repositori.ubahStatus(id, status)
}
