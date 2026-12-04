package com.example.mobileappminggu1.data

import com.example.mobileappminggu1.data.local.LaporanDatabase

fun contohCrud(database: LaporanDatabase): List<String> {
    database.laporanQueries.simpan(1, "Jalan rusak", "Gerbang kampus", "Perlu diperbaiki", 1L, "BARU", null)
    database.laporanQueries.simpan(2, "Lampu mati", "Gedung A", "Lampu tidak menyala", 2L, "BARU", null)
    return database.laporanQueries.semua().executeAsList().map { "#${it.id}: ${it.judul}" }
}
