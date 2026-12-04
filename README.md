# KPH-PAM-2026 - LaporKampus

Repository latihan pribadi mata kuliah Pengembangan Aplikasi Mobile (IF25-22017) kelas RA.

- Nama: Firman Luthfiansyah
- NIM: 124140044

LaporKampus adalah aplikasi untuk melaporkan kerusakan fasilitas kampus, misalnya lampu kelas mati atau AC bocor. Aplikasi dibuat dengan Kotlin Multiplatform dan Compose Multiplatform, jalan di Android dan desktop.

## Isi repository

| Folder | Isi |
| --- | --- |
| `shared` | Kode utama LaporKampus yang dipakai bersama Android dan desktop |
| `androidApp` | Pembuka aplikasi untuk Android |
| `desktopApp` | Pembuka aplikasi untuk desktop, plus tugas `ambilGambar` untuk screenshot |
| `handson` | Hands-on P1 sampai P11 dari dosen, sudah dipindah ke versi library yang sama |
| `gambar` | Screenshot aplikasi |

## Cara menjalankan

- Desktop: `./gradlew :desktopApp:run`
- Android: `./gradlew :androidApp:installDebug`
- Test LaporKampus: `./gradlew :shared:jvmTest`
- Menu hands-on: `./gradlew :handson:run`
- Test hands-on P11 dan coverage: `./gradlew :handson:jvmTest :handson:koverLogJvm`

## Fitur per minggu

| Minggu | Yang ditambahkan |
| --- | --- |
| 1 | Sapaan nama, NIM, dan nama platform pakai `expect`/`actual` |
| 2 | Model `Laporan`, status pakai `sealed class`, coroutine dan Flow |
| 3 | Kartu laporan dan daftar pakai `LazyColumn` |
| 4 | Form laporan dengan state hoisting, `ViewModel`, dan `StateFlow` |
| 5 | Navigasi `NavHost` dengan rute bertipe, menu bawah, layar detail |
| 6 | Ambil dan kirim laporan lewat internet pakai Ktor, ada tampilan memuat, error, dan kosong |
| 7 | Simpan laporan di SQLDelight (offline-first) dan draf form tersimpan otomatis |
| 8 | Getar dan tombol foto kamera pakai `expect`/`actual`, izin kamera |
| 9 | Asisten AI Gemini yang membalas JSON terstruktur |
| 10 | Unit test, test ViewModel, UI test, dan Koin untuk dependency injection |

