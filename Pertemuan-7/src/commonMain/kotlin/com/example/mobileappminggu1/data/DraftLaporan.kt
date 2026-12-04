package com.example.mobileappminggu1.data

import com.example.mobileappminggu1.data.local.LaporanDatabase

data class DraftLaporan(
    val judul: String = "",
    val lokasi: String = "",
    val deskripsi: String = "",
)

class PenyimpananDraft(private val database: LaporanDatabase) {
    fun simpan(draft: DraftLaporan) {
        database.preferensiQueries.upsert("draft_judul", draft.judul)
        database.preferensiQueries.upsert("draft_lokasi", draft.lokasi)
        database.preferensiQueries.upsert("draft_deskripsi", draft.deskripsi)
    }

    fun ambil(): DraftLaporan = DraftLaporan(
        judul = nilai("draft_judul"),
        lokasi = nilai("draft_lokasi"),
        deskripsi = nilai("draft_deskripsi"),
    )

    fun hapus() {
        database.preferensiQueries.deleteByKey("draft_judul")
        database.preferensiQueries.deleteByKey("draft_lokasi")
        database.preferensiQueries.deleteByKey("draft_deskripsi")
    }

    private fun nilai(kunci: String): String =
        database.preferensiQueries.selectByKey(kunci).executeAsOneOrNull() ?: ""
}
