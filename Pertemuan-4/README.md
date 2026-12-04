# Pertemuan 4

# Pertemuan 4

Implementasi tugas navigasi Compose berada di folder ini.

- `navigasi/Rute.kt`: lima route serializable (`Beranda`, `Riwayat`, `Profil`, `Form`, dan `Detail(id)`).
- `navigasi/Navigasi.kt`: `pindahTab` dengan `popUpTo`, `saveState`, `launchSingleTop`, dan `restoreState`.
- `ui/detail/DetailViewModel.kt`: `DetailUiState` untuk `Memuat`, `Ditemukan`, dan `TidakDitemukan`.
- `ui/detail/LayarDetail.kt`: layar detail dan perubahan status reaktif.
- `ui/FormLaporanScreen.kt`: parameter `selesai` dan `LaunchedEffect` setelah pengiriman.
- `App.kt`: `NavHost`, lima route, tiga tab menu bawah, dan navigasi ke detail.

Pengujian route string yang salah, misalnya `nav.navigate("detail/abc")`, sengaja tidak dimasukkan ke source yang dikompilasi karena memang menghasilkan error runtime. Route yang benar adalah `nav.navigate(RuteDetail(id))`.

Catatan back stack: `navigate` polos menambah entri setiap kali tab ditekan. `pindahTab` memperbaikinya dengan `popUpTo`, `launchSingleTop`, dan `restoreState`, sehingga tab tidak menumpuk dan isi tab dapat dipulihkan.
