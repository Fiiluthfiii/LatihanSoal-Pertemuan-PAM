package com.example.mobileappminggu1.ui

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow

@Composable
fun BarisLokasi(lokasi: String, waktu: String, modifier: Modifier = Modifier) {
    Row(modifier) {
        Text(lokasi, Modifier.weight(2f), maxLines = 1, overflow = TextOverflow.Ellipsis)
        Text(waktu, Modifier.weight(1f), textAlign = TextAlign.End,
            style = MaterialTheme.typography.bodySmall)
    }
}
