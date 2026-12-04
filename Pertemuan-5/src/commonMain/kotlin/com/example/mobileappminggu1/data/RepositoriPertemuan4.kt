package com.example.mobileappminggu1.data

import com.example.mobileappminggu1.data.buatContohLaporan
import com.example.mobileappminggu1.model.Laporan
import com.example.mobileappminggu1.model.StatusLaporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map

class RepositoriPertemuan4 : RepositoriDetail {
    private val _daftar = MutableStateFlow(buatContohLaporan(12))
    val daftar: StateFlow<List<Laporan>> = _daftar.asStateFlow()

    override fun pantauSatu(id: Int) = daftar.map { semua -> semua.find { it.id == id } }

    override fun ubahStatus(id: Int, status: StatusLaporan) {
        _daftar.value = _daftar.value.map { if (it.id == id) it.copy(status = status) else it }
    }

    fun simpan(judul: String, lokasi: String, deskripsi: String) {
        val idBaru = (_daftar.value.maxOfOrNull { it.id } ?: 0) + 1
        _daftar.value = _daftar.value + Laporan(
            id = idBaru,
            judul = judul,
            lokasi = lokasi,
            deskripsi = deskripsi,
            waktu = idBaru.toLong(),
        )
    }
}
