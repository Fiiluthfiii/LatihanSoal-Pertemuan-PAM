# Pertemuan 10

Folder khusus kode tugas Pertemuan 10.

Soal Pertemuan 10 belum tersedia di percakapan ini, jadi kode tidak dibuat dengan asumsi agar tidak salah materi.
# Pertemuan 10 — Testing dan Dependency Injection

Kode latihan ini menyesuaikan aplikasi LaporKampus milik sendiri:

- `testing/BisaKirim.kt` dan `BisaKirimTest.kt`: empat test dengan pola Arrange, Act, Assert.
- `testing/RepositoriLaporanPalsu.kt`: fake repository dengan parameter `gagal`.
- `FormLaporanP10Test.kt`: test kirim berhasil dan gagal.
- `AsistenP10Test.kt`: test state awal, Saran, dan Gagal.
- `di/ModulAplikasiP10.kt`: `dataModule`, `uiModule`, dan `semuaModule` untuk Koin.
- `ModulAplikasiP10Test.kt`: pengujian dependency dan `stopKoin()`.
- `jvmMain/.../P10Playground.kt`: latihan tanpa `kotlin.test` dan contoh stack trace.

Pada aplikasi, `KoinApplication` dipasang di `App.kt` dan layar asisten mengambil ViewModel melalui `koinViewModel()`.
