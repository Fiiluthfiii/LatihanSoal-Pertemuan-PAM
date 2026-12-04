package com.example.mobileappminggu1.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.mobileappminggu1.model.StatusLaporan
import com.example.mobileappminggu1.model.label

private fun warnaStatus(status: StatusLaporan): Color = when (status) {
    StatusLaporan.Baru -> Color(0xFF1565C0)
    StatusLaporan.Diproses -> Color(0xFFEF6C00)
    StatusLaporan.Selesai -> Color(0xFF2E7D32)
    is StatusLaporan.Ditolak -> Color(0xFFC62828)
}

@Composable
fun LabelStatus(status: StatusLaporan, modifier: Modifier = Modifier) {
    Text(status.label(), color = Color.White,
        modifier = modifier.background(warnaStatus(status), RoundedCornerShape(50))
            .padding(horizontal = 10.dp, vertical = 4.dp))
}

@Composable
fun FotoLaporan(status: StatusLaporan, modifier: Modifier = Modifier) {
    Box(modifier.fillMaxWidth().height(172.dp).padding(16.dp)
        .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(12.dp))
        .padding(8.dp)) {
        Text("Foto bukti laporan", Modifier.align(Alignment.Center))
        LabelStatus(status, Modifier.align(Alignment.TopEnd).padding(8.dp))
    }
}
