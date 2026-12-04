package com.example.mobileappminggu1

import com.example.mobileappminggu1.testing.RepositoriLaporanPalsu
import com.example.mobileappminggu1.ui.form.FormLaporanJaringanViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class FormLaporanP10Test {
    @BeforeTest fun siapkan() { Dispatchers.setMain(UnconfinedTestDispatcher()) }
    @AfterTest fun bersihkan() { Dispatchers.resetMain() }

    @Test fun kirimBerhasil() = runTest {
        val repo = RepositoriLaporanPalsu()
        val vm = FormLaporanJaringanViewModel(repo)
        vm.judul("Kompor rusak"); vm.lokasi("Kos"); vm.deskripsi("Tidak menyala"); vm.kirim()
        assertTrue(vm.state.value.terkirim)
        assertEquals(1, repo.tersimpan.value.size)
    }

    @Test fun kirimGagal() = runTest {
        val vm = FormLaporanJaringanViewModel(RepositoriLaporanPalsu(gagal = true))
        vm.judul("Kompor rusak"); vm.lokasi("Kos"); vm.deskripsi("Tidak menyala"); vm.kirim()
        assertFalse(vm.state.value.terkirim)
        assertEquals("Tidak ada koneksi internet", vm.state.value.pesan)
    }
}
