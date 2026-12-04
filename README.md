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
| `latihan` | Latihan console tiap minggu (coroutine, flow, koleksi, json, dan lain-lain) |
| `handson` | Hands-on P1 sampai P11 dari dosen, sudah dipindah ke versi library yang sama |
| `gambar` | Screenshot aplikasi |

## Cara menjalankan

- Desktop: `./gradlew :desktopApp:run`
- Android: `./gradlew :androidApp:installDebug`
- Test LaporKampus: `./gradlew :shared:jvmTest`
- Latihan console: `./gradlew :latihan:run --args="p2-coroutine"` (nama latihan lain muncul kalau `--args` dikosongkan)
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

Semua rute ada di `shared/src/commonMain/kotlin/com/hanung/laporkampus/navigasi/Rute.kt`. Rute detail membawa `id` laporan, jadi layar detail tahu laporan mana yang harus dibuka.

## Alamat API


## Screenshot

Screenshot dibuat dari versi desktop dengan `./gradlew :desktopApp:ambilGambar`.



## Test

## Struktur Latihan Pertemuan 2

Struktur latihan dibuat mengikuti referensi folder teman:

| Folder/file | Kegunaan |
| --- | --- |
| `shared/.../model/Laporan.kt` | Model `Laporan`, `StatusLaporan`, `label()`, `ringkas()`, dan `adaFoto()` |
| `shared/.../data/SumberLaporanPalsu.kt` | `ambilRiwayat`, `muatDetail` dengan `Dispatchers.IO`, dan Flow `pantau` |
| `latihan/src/main/kotlin/P2Coroutine.kt` | Jawaban coroutine, delay 1500 ms, async/await berurutan dan bersamaan |
| `latihan/src/main/kotlin/P2Flow.kt` | Jawaban dua kali `collect`, filter-map, dan tiga status Flow |
| `latihan/src/main/kotlin/Main.kt` | Menu untuk menjalankan latihan |

Jalankan dengan:

```text
./gradlew :latihan:run --args="p2-coroutine"
./gradlew :latihan:run --args="p2-flow"
```

### Jawaban Latihan Pertemuan 2

Kode jawaban diletakkan di `shared/src/commonMain/kotlin/com/example/mobileappminggu1/model/Laporan.kt` dan `LatihanPertemuan2.kt`.

- Bagian 1: model `Laporan`, `StatusLaporan` sealed, `label()`, `ringkas()`, dan `adaFoto()` tanpa `!!`.
- Bagian 2: `delay(1500)`, `async/await`, dan `muatDetail` dengan `withContext(Dispatchers.IO)`.
- Bagian 3: `SumberLaporanPalsu.pantau()` mengirim status Menunggu, Diproses, lalu Selesai; `filter` harus dilakukan sebelum `map` karena setelah `map` data sudah menjadi `String`.

Test jawaban tersedia di `shared/src/commonTest/kotlin/com/example/mobileappminggu1/LatihanPertemuan2Test.kt`.


