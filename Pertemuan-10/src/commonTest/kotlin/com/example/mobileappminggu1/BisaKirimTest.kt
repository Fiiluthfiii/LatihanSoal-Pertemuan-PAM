package com.example.mobileappminggu1

import com.example.mobileappminggu1.testing.bisaKirim
import com.example.mobileappminggu1.ui.form.FormJaringanUiState
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class BisaKirimTest {
    @Test fun judulKosongTidakBisaKirim() = assertFalse(FormJaringanUiState(lokasi = "Dapur", deskripsi = "Bocor").bisaKirim())
    @Test fun judulTerlaluPendekTidakBisaKirim() = assertFalse(FormJaringanUiState("AC", "Dapur", "Rusak").bisaKirim())
    @Test fun lokasiBerisiSpasiTidakBisaKirim() = assertFalse(FormJaringanUiState("AC rusak", "   ", "Rusak").bisaKirim())
    @Test fun dataLengkapBisaKirim() = assertTrue(FormJaringanUiState("AC rusak", "Dapur", "Tidak dingin").bisaKirim())
}
