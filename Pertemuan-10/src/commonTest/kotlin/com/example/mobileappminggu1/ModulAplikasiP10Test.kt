package com.example.mobileappminggu1

import com.example.mobileappminggu1.ai.AsistenLaporan
import com.example.mobileappminggu1.di.semuaModule
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.mp.KoinPlatformTools
import kotlin.test.AfterTest
import kotlin.test.Test
import kotlin.test.assertNotNull

class ModulAplikasiP10Test {
    @AfterTest
    fun hentikanKoin() {
        stopKoin()
    }

    @Test
    fun modulMenyediakanAsisten() {
        startKoin { modules(semuaModule) }
        assertNotNull(KoinPlatformTools.defaultContext().get().get<AsistenLaporan>())
    }
}
