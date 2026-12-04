package com.example.mobileappminggu1.data

import com.example.mobileappminggu1.data.jaringan.pesanUntuk
import com.example.mobileappminggu1.model.Laporan
import com.example.mobileappminggu1.model.StatusLaporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map

sealed interface DaftarLaporanUiState {
    data object Memuat : DaftarLaporanUiState
    data object Kosong : DaftarLaporanUiState
    data class Berhasil(val daftar: List<Laporan>) : DaftarLaporanUiState
    data class Error(val pesan: String) : DaftarLaporanUiState
}

interface RepositoriLaporan {
    suspend fun kirim(judul: String, lokasi: String, deskripsi: String): Laporan
}

interface RepositoriDetail {
    fun pantauSatu(id: Int): kotlinx.coroutines.flow.Flow<Laporan?>
    fun ubahStatus(id: Int, status: StatusLaporan)
}

class RepositoriLaporanJaringan(
    private val sumber: SumberLaporanJaringan,
) : RepositoriDetail, RepositoriLaporan {
    private val _state = MutableStateFlow<DaftarLaporanUiState>(DaftarLaporanUiState.Memuat)
    val state: StateFlow<DaftarLaporanUiState> = _state.asStateFlow()
    private val _daftar = MutableStateFlow<List<Laporan>>(emptyList())

    suspend fun segarkan() {
        _state.value = DaftarLaporanUiState.Memuat
        try {
            val data = sumber.ambilSemua()
            _daftar.value = data
            _state.value = if (data.isEmpty()) DaftarLaporanUiState.Kosong else DaftarLaporanUiState.Berhasil(data)
        } catch (galat: Throwable) {
            _state.value = DaftarLaporanUiState.Error(pesanUntuk(galat))
        }
    }

    override suspend fun kirim(judul: String, lokasi: String, deskripsi: String): Laporan {
        val baru = sumber.kirim(judul, lokasi, deskripsi)
        _daftar.value = listOf(baru) + _daftar.value
        _state.value = DaftarLaporanUiState.Berhasil(_daftar.value)
        return baru
    }

    override fun pantauSatu(id: Int) = _daftar.map { semua -> semua.find { it.id == id } }

    override fun ubahStatus(id: Int, status: StatusLaporan) {
        _daftar.value = _daftar.value.map { if (it.id == id) it.copy(status = status) else it }
        _state.value = DaftarLaporanUiState.Berhasil(_daftar.value)
    }

    fun daftarSekarang(): StateFlow<List<Laporan>> = _daftar.asStateFlow()
}
