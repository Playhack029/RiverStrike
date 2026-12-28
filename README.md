# River Strike 1.0.0 (Sungai Lulut Project team)

## Cara build APK
1. Buat repository **Private** di GitHub.
2. Dari HP: unggah file zip ini apa adanya (Add file > Upload files), lalu buat file baru bernama
   `.github/workflows/build.yml` (Add file > Create new file) dan tempel isi build.yml.
   Dari komputer: cukup unggah seluruh isi folder, termasuk folder tersembunyi `.github`.
3. Buka tab **Actions** > **Build APK**. Build jalan otomatis (atau tekan Run workflow).
4. Setelah centang hijau, unduh artifact **RiverStrike-APK**, ekstrak, lalu pasang APK-nya.

## Penting
- `signing/riverstrike.p12` adalah kunci aplikasimu. Simpan cadangannya dan jangan dibagikan.
  Update hanya bisa menimpa versi lama kalau ditandatangani dengan kunci yang sama.
- Versi baru: naikkan `versionCode` dan `versionName` di `app/build.gradle`.
- Game ada di `app/src/main/assets/index.html`.
