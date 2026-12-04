# Pertemuan 5

Implementasi tugas navigasi Compose berada di folder `src`.

- `navigasi/Rute.kt`: route serializable untuk Beranda, Riwayat, Profil, Form, dan Detail.
- `navigasi/Navigasi.kt`: navigasi tab dengan `popUpTo`, `saveState`, `launchSingleTop`, dan `restoreState`.
- `ui/detail/DetailViewModel.kt`: state Memuat, Ditemukan, dan TidakDitemukan.
- `ui/detail/LayarDetail.kt`: layar detail serta perubahan status laporan.
- `ui/FormLaporanScreen.kt`: form laporan dengan parameter `selesai` dan `LaunchedEffect`.
- `App.kt`: `NavHost`, lima route, tiga tab menu bawah, dan navigasi ke detail.

Route detail harus dipanggil menggunakan `RuteDetail(id)`. String yang tidak sesuai, misalnya `detail/abc`, memang menghasilkan error runtime dan tidak digunakan dalam aplikasi.
