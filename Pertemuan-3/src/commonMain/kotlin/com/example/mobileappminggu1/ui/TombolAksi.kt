package com.example.mobileappminggu1.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun TombolAksi(onKirim: () -> Unit, onSimpan: () -> Unit, onBatal: () -> Unit,
               modifier: Modifier = Modifier) {
    Row(modifier, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Button(onClick = onKirim) { Text("Kirim") }
        OutlinedButton(onClick = onSimpan) { Text("Simpan") }
        TextButton(onClick = onBatal) { Text("Batal") }
    }
}
