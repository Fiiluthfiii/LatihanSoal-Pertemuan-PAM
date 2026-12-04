package com.example.mobileappminggu1.data

import com.example.mobileappminggu1.data.buatContohLaporan
import com.example.mobileappminggu1.model.Laporan
import com.example.mobileappminggu1.model.StatusLaporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map

class RepositoriPertemuan4 {
    private val _daftar = MutableStateFlow(buatContohLaporan(12))
    val daftar: StateFlow<List<Laporan>> = _daftar.asStateFlow()

    fun pantauSatu(id: Int) = daftar.map { semua -> semua.find { it.id == id } }

    fun ubahStatus(id: Int, status: StatusLaporan) {
        _daftar.value = _daftar.value.map { if (it.id == id) it.copy(status = status) else it }
    }
}
