package com.example.mobileappminggu1.data

import com.example.mobileappminggu1.data.jaringan.pesanUntuk
import com.example.mobileappminggu1.model.Laporan
import com.example.mobileappminggu1.model.StatusLaporan
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.CoroutineScope
import kotlin.time.Clock

class RepositoriLaporanOffline(
    private val lokal: SumberLaporanOffline,
    private val scope: CoroutineScope,
) : RepositoriDetail, RepositoriLaporan {
    private val _state = MutableStateFlow<DaftarLaporanUiState>(DaftarLaporanUiState.Memuat)
    val state: StateFlow<DaftarLaporanUiState> = _state.asStateFlow()
    val daftar: Flow<List<Laporan>> = lokal.pantauSemua()

    init {
        scope.launch {
            lokal.pantauSemua().collect { data ->
                _state.value = if (data.isEmpty()) DaftarLaporanUiState.Kosong
                else DaftarLaporanUiState.Berhasil(data)
            }
        }
    }

    suspend fun segarkan() {
        _state.value = DaftarLaporanUiState.Memuat
        try {
            lokal.segarkan()
        } catch (galat: Throwable) {
            val lokalSekarang = lokal.pantauSemua().first()
            _state.value = if (lokalSekarang.isEmpty()) {
                DaftarLaporanUiState.Error(pesanUntuk(galat))
            } else {
                DaftarLaporanUiState.Berhasil(lokalSekarang)
            }
        }
    }

    fun simpan(laporan: Laporan) = lokal.simpan(laporan)

    override suspend fun kirim(judul: String, lokasi: String, deskripsi: String): Laporan {
        val sekarang = Clock.System.now().toEpochMilliseconds()
        val lokalBaru = Laporan(
            id = (sekarang % 2_000_000_000L).toInt(),
            judul = judul,
            lokasi = lokasi,
            deskripsi = deskripsi,
            waktu = sekarang,
        )
        lokal.simpan(lokalBaru)
        return lokalBaru
    }

    override fun pantauSatu(id: Int): Flow<Laporan?> = lokal.pantauSatu(id)

    override fun ubahStatus(id: Int, status: StatusLaporan) {
        scope.launch {
            val lama = lokal.pantauSatu(id).first() ?: return@launch
            lokal.simpan(lama.copy(status = status))
        }
    }
}
