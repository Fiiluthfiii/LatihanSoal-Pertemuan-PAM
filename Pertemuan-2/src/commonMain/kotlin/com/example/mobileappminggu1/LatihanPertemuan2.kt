package com.example.mobileappminggu1

import com.example.mobileappminggu1.model.Laporan
import com.example.mobileappminggu1.model.StatusLaporan
import com.example.mobileappminggu1.model.ringkas
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

suspend fun ambilRiwayat(): List<Laporan> {
    delay(1_500)
    return listOf(
        Laporan(1, "Lampu kelas mati", "Gedung A", "Lampu tidak menyala", 1_000),
        Laporan(2, "AC bocor", "Gedung B", "Air menetes dari AC", 2_000)
    )
}

suspend fun ambilRingkasanDanStatus(): Pair<String, String> = coroutineScope {
    val ringkasan = async { delay(900); "Ringkasan laporan" }
    val status = async { delay(900); "Status laporan" }
    ringkasan.await() to status.await()
}

suspend fun muatDetail(id: Int): Laporan = withContext(Dispatchers.IO) {
    ambilRiwayat().first { it.id == id }
}

class SumberLaporanPalsu {
    fun pantau(laporan: Laporan): Flow<Laporan> = flow {
        emit(laporan.copy(status = StatusLaporan.Baru))
        delay(250)
        emit(laporan.copy(status = StatusLaporan.Diproses))
        delay(250)
        emit(laporan.copy(status = StatusLaporan.Selesai))
    }
}

fun Flow<Laporan>.statusSelesai(): Flow<String> = map { it.ringkas() }
