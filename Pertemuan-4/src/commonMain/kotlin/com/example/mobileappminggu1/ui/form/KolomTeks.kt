package com.example.mobileappminggu1.ui.form

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/** Komponen stateless: nilai dan event perubahan dikirim dari parent. */
@Composable
fun KolomTeks(
    nilai: String,
    label: String,
    onNilaiBerubah: (String) -> Unit,
    modifier: Modifier = Modifier,
    error: String? = null,
) {
    OutlinedTextField(
        value = nilai,
        onValueChange = onNilaiBerubah,
        label = { androidx.compose.material3.Text(label) },
        isError = error != null,
        supportingText = error?.let { pesan ->
            { androidx.compose.material3.Text(pesan) }
        },
        modifier = modifier.fillMaxWidth(),
        singleLine = label != "Deskripsi",
        minLines = if (label == "Deskripsi") 3 else 1,
    )
}
