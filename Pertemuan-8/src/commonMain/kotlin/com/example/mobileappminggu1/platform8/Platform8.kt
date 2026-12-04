package com.example.mobileappminggu1.platform8

expect fun gedungTerdekat(): String

interface Pemberitahu {
    fun kirim(pesan: String)
}

class PemberitahuPalsu : Pemberitahu {
    val semuaPesan = mutableListOf<String>()

    override fun kirim(pesan: String) {
        semuaPesan += pesan
    }
}

expect class Penggetar(context: Any) {
    fun getar()
}
