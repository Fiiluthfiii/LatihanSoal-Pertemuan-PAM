package com.example.mobileappminggu1.data

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import com.example.mobileappminggu1.data.jaringan.SumberLaporanJaringan
import com.example.mobileappminggu1.data.local.LaporanDatabase
import com.example.mobileappminggu1.model.Laporan
import com.example.mobileappminggu1.model.StatusLaporan
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class SumberLaporanOffline(
    private val database: LaporanDatabase,
    private val jaringan: SumberLaporanJaringan,
) {
    fun pantauSemua(): Flow<List<Laporan>> =
        database.laporanQueries.selectAll()
            .asFlow()
            .mapToList(Dispatchers.Default)
            .map { daftar -> daftar.map { it.keLaporan() } }

    fun pantauSatu(id: Int): Flow<Laporan?> =
        database.laporanQueries.selectById(id)
            .asFlow()
            .map { query -> query.executeAsOneOrNull()?.keLaporan() }

    suspend fun segarkan(): List<Laporan> {
        val dariServer = jaringan.ambilSemua()
        database.transaction {
            database.laporanQueries.deleteAll()
            dariServer.forEach { simpan(it) }
        }
        return dariServer
    }

    fun simpan(laporan: Laporan) {
        database.laporanQueries.upsert(
            id = laporan.id.toLong(),
            judul = laporan.judul,
            lokasi = laporan.lokasi,
            deskripsi = laporan.deskripsi,
            waktu = laporan.waktu,
            status = laporan.status.keKode(),
            fotoUrl = laporan.fotoUrl,
        )
    }

    fun hapus(id: Int) = database.laporanQueries.deleteById(id.toLong())

    private fun com.example.mobileappminggu1.data.local.Laporan.keLaporan() =
        Laporan(id.toInt(), judul, lokasi, deskripsi, waktu, status.keStatus(), fotoUrl)

    private fun StatusLaporan.keKode(): String = when (this) {
        StatusLaporan.Baru -> "BARU"
        StatusLaporan.Diproses -> "DIPROSES"
        StatusLaporan.Selesai -> "SELESAI"
        is StatusLaporan.Ditolak -> "DITOLAK:$alasan"
    }

    private fun String.keStatus(): StatusLaporan = when {
        this == "BARU" -> StatusLaporan.Baru
        this == "DIPROSES" -> StatusLaporan.Diproses
        this == "SELESAI" -> StatusLaporan.Selesai
        startsWith("DITOLAK:") -> StatusLaporan.Ditolak(removePrefix("DITOLAK:"))
        else -> StatusLaporan.Baru
    }
}
