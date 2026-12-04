package com.example.mobileappminggu1.data

import com.example.mobileappminggu1.model.Laporan
import com.example.mobileappminggu1.model.StatusLaporan

private val lokasi = listOf("Gedung A", "Gedung B", "Laboratorium", "Perpustakaan")
private val masalah = listOf("Lampu mati", "Keran bocor", "AC tidak dingin", "Kursi rusak")

fun buatContohLaporan(jumlah: Int): List<Laporan> = buildList {
    ulangi(jumlah) { i ->
        add(Laporan(i + 1, masalah[i % masalah.size], lokasi[i % lokasi.size],
            "Laporan fasilitas kampus nomor ${i + 1}",
            28_800_000L + i * 300_000L,
            when (i % 4) {
                0 -> StatusLaporan.Baru
                1 -> StatusLaporan.Diproses
                2 -> StatusLaporan.Selesai
                else -> StatusLaporan.Ditolak("Bukan wewenang kampus")
            }))
    }
}

fun ulangi(kali: Int, aksi: (Int) -> Unit) {
    repeat(kali, aksi)
}
