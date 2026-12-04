package com.example.mobileappminggu1.data.jaringan

import com.example.mobileappminggu1.model.Laporan
import kotlinx.serialization.Serializable

@Serializable
data class LaporanDto(
    val id: Int = 0,
    val userId: Int = 1,
    val title: String = "",
    val body: String = "",
)

fun LaporanDto.keLaporan(lokasi: String = "API JSONPlaceholder"): Laporan = Laporan(
    id = id,
    judul = title,
    lokasi = lokasi,
    deskripsi = body,
    waktu = id.toLong(),
)
