package com.example.mobileappminggu1

import com.example.mobileappminggu1.testing.bisaKirim
import com.example.mobileappminggu1.ui.form.FormJaringanUiState

fun latihanTanpaKotlinTest() {
    periksa("judul kosong", FormJaringanUiState(lokasi = "Kos", deskripsi = "Rusak").bisaKirim(), false)
    periksa("judul pendek", FormJaringanUiState("AC", "Kos", "Rusak").bisaKirim(), false)
    periksa("lokasi spasi", FormJaringanUiState("AC rusak", "   ", "Rusak").bisaKirim(), false)
    periksa("form lengkap", FormJaringanUiState("AC rusak", "Kos", "Rusak").bisaKirim(), true)
}

private fun periksa(nama: String, hasil: Boolean, harapan: Boolean) {
    println("${if (hasil == harapan) "LULUS" else "GAGAL"}: $nama")
}

fun hitungLuasPapan(lebar: String, tinggi: String): Int = lebar.toInt() * tinggi.toInt()

fun latihanStackTrace() {
    println("Luas: ${hitungLuasPapan("120", "80")} cm2")
    try {
        hitungLuasPapan("120", "")
    } catch (galat: NumberFormatException) {
        println(galat.stackTraceToString().lines().take(6).joinToString("\n"))
    }
}
