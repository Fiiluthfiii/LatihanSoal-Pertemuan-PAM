package com.example.mobileappminggu1.testing

import com.example.mobileappminggu1.ui.form.FormJaringanUiState

/** Aturan validasi form yang dipakai pada latihan unit test Pertemuan 10. */
fun FormJaringanUiState.bisaKirim(): Boolean =
    judul.trim().length >= 3 && lokasi.isNotBlank() && deskripsi.isNotBlank()
