package com.example.mobileappminggu1.data

import com.example.mobileappminggu1.data.jaringan.Api
import com.example.mobileappminggu1.data.jaringan.LaporanDto
import com.example.mobileappminggu1.data.jaringan.keLaporan
import com.example.mobileappminggu1.model.Laporan

interface SumberLaporanJaringan {
    suspend fun ambilSemua(): List<Laporan>
    suspend fun ambilSatu(id: Int): Laporan
    suspend fun kirim(judul: String, lokasi: String, deskripsi: String): Laporan
}

class SumberLaporanJaringanApi(private val api: Api) : SumberLaporanJaringan {
    override suspend fun ambilSemua(): List<Laporan> = api.ambilSemua().map { it.keLaporan() }

    override suspend fun ambilSatu(id: Int): Laporan = api.ambilSatu(id).keLaporan()

    override suspend fun kirim(judul: String, lokasi: String, deskripsi: String): Laporan =
        api.kirim(LaporanDto(userId = 1, title = judul, body = deskripsi))
            .keLaporan(lokasi)
            .copy(judul = judul, deskripsi = deskripsi)
}
