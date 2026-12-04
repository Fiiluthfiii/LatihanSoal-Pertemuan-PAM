package com.example.mobileappminggu1.platform8

actual fun gedungTerdekat(): String = "Desktop"

actual class Penggetar(context: Any) {
    actual fun getar() {
        // Desktop tidak memiliki vibrator; implementasi sengaja kosong.
    }
}
