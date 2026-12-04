package com.example.mobileappminggu1

import com.example.mobileappminggu1.model.Laporan
import com.example.mobileappminggu1.model.StatusLaporan
import com.example.mobileappminggu1.model.adaFoto
import com.example.mobileappminggu1.model.label
import com.example.mobileappminggu1.model.ringkas
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.runBlocking
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class LatihanPertemuan2Test {
    private val laporan = Laporan(10, "Lampu rusak", "Ruang 1", "Mati", 10, fotoUrl = "foto://lampu")

    @Test
    fun modelStatusDanFoto() {
        assertTrue(laporan.adaFoto())
        assertFalse(laporan.copy(fotoUrl = null).adaFoto())
        assertEquals("Baru", StatusLaporan.Baru.label())
        assertEquals("Ditolak: foto buram", StatusLaporan.Ditolak("foto buram").label())
        assertTrue(laporan.ringkas().contains("Lampu rusak"))
    }

    @Test
    fun flowMemancarkanTigaStatus() = runBlocking {
        val hasil = SumberLaporanPalsu().pantau(laporan).toList()
        assertEquals(
            listOf(StatusLaporan.Baru, StatusLaporan.Diproses, StatusLaporan.Selesai),
            hasil.map { it.status }
        )
    }
}
