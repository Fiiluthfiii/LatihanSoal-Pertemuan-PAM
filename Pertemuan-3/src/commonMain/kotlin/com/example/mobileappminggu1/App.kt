package com.example.mobileappminggu1

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.mobileappminggu1.data.buatContohLaporan
import com.example.mobileappminggu1.ui.LayarUtama

@Composable
fun App() {
    MaterialTheme {
        LayarUtama(
            daftar = buatContohLaporan(200),
            modifier = Modifier.fillMaxSize().safeContentPadding(),
        )
    }
}
