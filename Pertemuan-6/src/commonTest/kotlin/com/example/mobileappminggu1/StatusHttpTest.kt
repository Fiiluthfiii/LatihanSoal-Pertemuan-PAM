package com.example.mobileappminggu1

import com.example.mobileappminggu1.data.jaringan.artiStatus
import kotlin.test.Test
import kotlin.test.assertTrue

class StatusHttpTest {
    @Test
    fun status301DikenaliSebagaiRedirect() {
        assertTrue(artiStatus(301).contains("redirect"))
    }
}
