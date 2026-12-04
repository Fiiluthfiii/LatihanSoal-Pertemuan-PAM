package com.example.mobileappminggu1.testing

import com.example.mobileappminggu1.data.RepositoriLaporan
import com.example.mobileappminggu1.model.Laporan
import kotlinx.coroutines.flow.MutableStateFlow

class RepositoriLaporanPalsu(private val gagal: Boolean = false) : RepositoriLaporan {
    val tersimpan = MutableStateFlow<List<Laporan>>(emptyList())

    override suspend fun kirim(judul: String, lokasi: String, deskripsi: String): Laporan {
        if (gagal) error("Tidak ada koneksi internet")
        val laporan = Laporan(
            id = tersimpan.value.size + 1,
            judul = judul,
            lokasi = lokasi,
            deskripsi = deskripsi,
            waktu = 0L,
        )
        tersimpan.value = listOf(laporan) + tersimpan.value
        return laporan
    }
}
