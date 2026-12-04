# Pertemuan 2

Kode tugas Pertemuan 2 berada di folder ini:

- `src/commonMain/kotlin/com/example/mobileappminggu1/model/Laporan.kt`: model, status sealed, `label`, `ringkas`, dan `adaFoto`.
- `src/commonMain/kotlin/com/example/mobileappminggu1/data/SumberLaporanPalsu.kt`: coroutine, `withContext(Dispatchers.IO)`, dan Flow tiga status.
- `src/commonMain/kotlin/com/example/mobileappminggu1/LatihanPertemuan2.kt`: latihan coroutine dan Flow.
- `src/main/kotlin/P2Coroutine.kt`: demonstrasi coroutine berurutan dan bersamaan.
- `src/main/kotlin/P2Flow.kt`: dua kali `collect`, `filter`, dan `map`.
- `src/main/kotlin/Main.kt`: menu runner latihan Pertemuan 2.

Source `commonMain` folder ini dipakai oleh module `shared`. Source `main` adalah kode console Pertemuan 2 dan berada di folder ini sebagai arsip tugas; module console terpisah sudah dihapus sesuai struktur proyek yang diminta.
