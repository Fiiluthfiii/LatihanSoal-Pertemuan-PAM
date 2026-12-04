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

## Peta navigasi

```
Menu bawah: Beranda | Riwayat | Asisten | Profil

Beranda (RuteBeranda)
 ├── tombol + ──> Form laporan (RuteForm)
 └── klik kartu ──> Detail laporan (RuteDetail(id))
Riwayat (RuteRiwayat)
Asisten (RuteAsisten)
Profil (RuteProfil)
```

Kode tugas diatur per folder `Pertemuan-1` sampai `Pertemuan-10`. Source yang sudah dikerjakan untuk Pertemuan 2 dan 3 terhubung ke module `shared` agar dapat dikompilasi Android dan desktop.

## Jawaban Soal Deklaratif dan Compose

Pembagian folder tugas per pertemuan tersedia di `Pertemuan-1` sampai `Pertemuan-10`. Implementasi Pertemuan 3 tetap menggunakan source set `shared` agar satu kode dapat dikompilasi untuk Android dan desktop; daftar file dan cakupannya dijelaskan di `Pertemuan-3/README.md`. Soal untuk pertemuan lain perlu diberikan sebelum kodenya dibuat supaya implementasinya tidak mengarang materi.

Implementasi soal ada di package `com.example.mobileappminggu1` milik proyek ini:

- `ui/SapaanPelapor.kt` dan `ui/TombolAksi.kt` mengerjakan Bagian 1.
- `ui/LayarDaftar.kt`, `ui/BarisLokasi.kt`, dan `ui/LabelStatus.kt` mengerjakan Bagian 2, termasuk urutan modifier pada `FotoLaporan`.
- `ui/KartuLaporan.kt` dan `ui/LayarUtama.kt` mengerjakan Bagian 3. `LayarUtama` memakai `filter` lalu `sortedByDescending` untuk laporan aktif terbaru.
- `data/ContohLaporan.kt` berisi pembuat data dan fungsi `ulangi(kali, aksi: (Int) -> Unit)` versi proyek ini.

Pada soal Bagian 1 nomor 2, pemanggilan `SapaanPelapor` dari fungsi biasa memang menghasilkan error `@Composable invocations can only happen from the context of a @Composable function`. Perbaikannya adalah memberi anotasi `@Composable` pada fungsi pemanggil, seperti `App` dan `LayarUtama`.

Untuk perbandingan performa, `LayarDaftar` menggunakan `Column` + `forEach`, sedangkan `LayarDaftarLazy` menggunakan `LazyColumn`. Keduanya dapat diuji dengan `buatContohLaporan(200)`.

## Alamat API


## Screenshot

Screenshot dibuat dari versi desktop dengan `./gradlew :desktopApp:ambilGambar`.



## Test

## Struktur Latihan Pertemuan 2

Struktur latihan dibuat mengikuti referensi folder teman:

| Folder/file | Kegunaan |
| --- | --- |
| `Pertemuan-2/src/commonMain/.../model/Laporan.kt` | Model `Laporan`, `StatusLaporan`, `label()`, `ringkas()`, dan `adaFoto()` |
| `Pertemuan-2/src/commonMain/.../data/SumberLaporanPalsu.kt` | `ambilRiwayat`, `muatDetail` dengan `Dispatchers.IO`, dan Flow `pantau` |
| `Pertemuan-2/src/main/kotlin/P2Coroutine.kt` | Jawaban coroutine, delay 1500 ms, async/await berurutan dan bersamaan |
| `Pertemuan-2/src/main/kotlin/P2Flow.kt` | Jawaban dua kali `collect`, filter-map, dan tiga status Flow |
| `Pertemuan-2/src/main/kotlin/Main.kt` | Menu latihan Pertemuan 2 |

Kode console Pertemuan 2 berada di folder `Pertemuan-2/src/main/kotlin` dan menjadi bagian dari source tugas pertemuan tersebut.



