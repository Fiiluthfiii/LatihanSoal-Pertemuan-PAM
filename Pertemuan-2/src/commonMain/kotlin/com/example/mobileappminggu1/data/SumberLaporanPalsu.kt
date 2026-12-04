package com.example.mobileappminggu1.data

import com.example.mobileappminggu1.model.Laporan
import com.example.mobileappminggu1.model.StatusLaporan
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withContext

class SumberLaporanPalsu {
    private val contoh = listOf(
        Laporan(1, "Lampu kelas mati", "Gedung A ruang 204", "Dua lampu depan tidak menyala", 1_000),
        Laporan(2, "Keran bocor", "Toilet Gedung B", "Air menetes terus", 2_000, StatusLaporan.Diproses),
        Laporan(3, "AC tidak dingin", "Gedung C ruang 301", "AC hanya mengeluarkan angin", 3_000,
            StatusLaporan.Selesai, "https://contoh.id/ac.jpg")
    )

    suspend fun ambilProfil(): String {
        delay(1_000)
        return "Firman Luthfiansyah - 124140044"
    }

    suspend fun ambilRiwayat(): List<Laporan> {
        delay(1_500)
        return contoh
    }

    suspend fun muatDetail(id: Int): Laporan? = withContext(Dispatchers.IO) {
        delay(300)
        contoh.find { it.id == id }
    }

    fun pantau(id: Int): Flow<Laporan> = flow {
        val awal = contoh.first { it.id == id }
        emit(awal.copy(status = StatusLaporan.Baru))
        delay(500)
        emit(awal.copy(status = StatusLaporan.Diproses))
        delay(500)
        emit(awal.copy(status = StatusLaporan.Selesai))
    }
}
