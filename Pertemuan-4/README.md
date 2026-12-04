# Pertemuan 4 — State, Event, dan ViewModel

Implementasi tugas menggunakan package `com.example.mobileappminggu1`.

1. `latihan/StateDasar.kt` berisi contoh state biasa dan `println("AC")`.
2. `latihan/StateDanEvent.kt` membandingkan `remember`, `rememberSaveable`, state hoisting, serta contoh `StateFlow`.
3. `ui/form/KolomTeks.kt` adalah composable stateless untuk judul, lokasi, dan deskripsi.
4. `ui/form/FormLaporanViewModel.kt` menyimpan `FormLaporanUiState` menggunakan `StateFlow`, validasi judul minimal 3 huruf, dan event `kosongkan`.
5. `ui/form/FormLaporanPertemuan4.kt` menghubungkan ViewModel ke UI dan menyimpan laporan ke daftar aplikasi.

Form ini dibuka melalui tombol `+` pada layar Beranda. Setelah judul, lokasi, dan deskripsi valid dikirim, laporan baru masuk ke daftar dan dapat dilihat pada layar Beranda/Riwayat.
