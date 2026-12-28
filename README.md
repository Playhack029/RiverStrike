# River Strike 1.0.0 (Sungai Lulut Project team)

# RiverStrike

**RiverStrike** adalah game 3D berbasis web (HTML5) bertema jalur terbang menyusuri sungai yang dikemas menjadi aplikasi Android (APK) secara offline menggunakan Android WebView.

## Pengembang
* **Dikembangkan oleh:** Sungai Lulut Project team (`com.sungailulut.riverstrike`)

## Teknologi & Engine yang Digunakan
* **3D Game Engine:** [Three.js](https://threejs.org/)
* **Grafis & Rendering:** WebGL & HTML5 Canvas
* **Audio:** Web Audio / HTML5 Audio
* **Bahasa Pemrograman:** JavaScript (ES6+), HTML5, CSS3, dan Java (Android)
* **Platform Wrapper:** Android WebView (`com.sungailulut.riverstrike`)
* **Build System:** Gradle & GitHub Actions (`.github/workflows/build.yml`)

## Struktur Proyek
* `app/src/main/assets/index.html` — Kode utama game RiverStrike (Three.js, logika jalur terbang/lintasan sungai, grafis, dan audio dalam satu file).
* `app/src/main/java/com/sungailulut/riverstrike/MainActivity.java` — Activity utama Android untuk menjalankan WebView secara layar penuh.
* `app/src/main/res/` — Ikon aplikasi (`ic_launcher`, `ic_depan`) dan tema tampilan.
* `signing/riverstrike.p12` — Keystore untuk tanda tangan (signing) APK rilis.
* `.github/workflows/build.yml` — Workflow otomatis untuk mem-build proyek menjadi APK di GitHub Actions.

## Cara Build APK (GitHub Actions)
1. Unggah (push) seluruh proyek ini ke repository GitHub.
2. Buka tab **Actions** pada halaman repository.
3. Tunggu workflow build selesai hingga berstatus centang hijau.
4. Klik proses yang selesai tersebut, lalu unduh file APK pada bagian **Artifacts**.
