# Pertemuan 9 — Integrasi AI API

Implementasi Pertemuan 9 untuk aplikasi LaporKampus ada di:

- `src/commonMain/.../ai/P9Gemini.kt`: `susunPrompt`, `Skema`, `SKEMA_SARAN`, `SaranLaporan`, DTO Gemini, `AsistenPalsu`, `AsistenGemini`, dan `AsistenGagal`.
- `src/commonMain/.../ui/asisten`: empat keadaan layar `Kosong`, `Memuat`, `Saran`, dan `Gagal`.

Layar dapat dibuka dari menu Profil melalui tombol **Buka Asisten Laporan**. Mode aplikasi menggunakan `AsistenPalsu`, sehingga dapat diuji tanpa internet. Untuk memakai Gemini, buat `AsistenGemini(httpClient, apiKey)` dan ambil `apiKey` dari `local.properties`; jangan menulis nilai key di source code atau commit.

Data yang tidak boleh dikirim ke AI: NIM, nomor telepon, alamat lengkap, token/API key, password, foto yang memuat wajah atau dokumen pribadi, serta data pribadi pelapor yang tidak diperlukan untuk menganalisis laporan.
