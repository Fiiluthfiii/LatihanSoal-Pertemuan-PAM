# Pertemuan 6 — HTTP, JSON, Ktor, dan Repository

Implementasi menggunakan package `com.example.mobileappminggu1` dan API latihan JSONPlaceholder.

- `data/jaringan/LaporanDto.kt`: DTO JSON dan pemetaan ke model `Laporan`.
- `data/jaringan/Api.kt`: `buatHttpClient()`, GET semua, GET satu, POST, serta `artiStatus()` untuk 2xx, 3xx, 4xx, dan 5xx.
- `data/SumberLaporanJaringan.kt`: kontrak sumber data dan implementasi jaringan.
- `data/RepositoriLaporanJaringan.kt`: state `Memuat`, `Berhasil`, `Kosong`, dan `Error`.
- `ui/LayarDaftarJaringan.kt`: tampilan tiga keadaan daftar dan tombol `Coba lagi`.
- `ui/form/FormLaporanJaringan.kt`: form terhubung ke `sumber.kirim()` melalui ViewModel.

API yang digunakan:

```text
GET  https://jsonplaceholder.typicode.com/posts
GET  https://jsonplaceholder.typicode.com/posts/1
POST https://jsonplaceholder.typicode.com/posts
```

Izin `INTERNET` sudah ditambahkan pada AndroidManifest. Engine Ktor Android dan CIO Desktop digunakan agar target Android dan Desktop tetap dapat dikompilasi.
