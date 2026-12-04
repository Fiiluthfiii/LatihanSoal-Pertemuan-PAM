package com.example.mobileappminggu1

import com.example.mobileappminggu1.ai.AsistenGagal
import com.example.mobileappminggu1.ai.AsistenPalsu
import com.example.mobileappminggu1.ui.asisten.AsistenUiState
import com.example.mobileappminggu1.ui.asisten.AsistenViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

@OptIn(ExperimentalCoroutinesApi::class)
class AsistenP10Test {
    @AfterTest fun bersihkan() { Dispatchers.resetMain() }

    @Test fun awalKosong() = assertEquals(AsistenUiState.Kosong, AsistenViewModel(AsistenPalsu()).state.value)

    @Test fun berhasilSaran() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        val vm = AsistenViewModel(AsistenPalsu())
        vm.minta("Kompor rusak", "Kos", "Kompor tidak menyala")
        advanceUntilIdle()
        assertIs<AsistenUiState.Saran>(vm.state.value)
    }

    @Test fun gagalMenjadiStateGagal() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        val vm = AsistenViewModel(AsistenGagal())
        vm.minta("Kompor rusak", "Kos", "Kompor tidak menyala")
        advanceUntilIdle()
        assertIs<AsistenUiState.Gagal>(vm.state.value)
    }
}
