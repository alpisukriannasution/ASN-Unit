# ASN Unit

Aplikasi konversi satuan Android yang ringan, offline, dan berbahasa Indonesia.

Bagian dari **ASN Suite** — dikembangkan oleh **Alpi Sukrian Nasution** di bawah **ASN Studio**.

ASN Unit adalah *fork* dari [Unit Converter Ultimate](https://github.com/physphil/unitconverterultimate) oleh Phil Shadlyn (Apache License 2.0). Lihat bagian [Lisensi dan atribusi](#lisensi-dan-atribusi).

| | |
|---|---|
| Nama aplikasi | ASN Unit |
| Versi | 1.1 (versionCode 2) |
| Pengembang | Alpi Sukrian Nasution |
| Perusahaan | ASN Studio |
| Suite | ASN Suite |
| Application ID | `com.asnstudio.asnunit` |
| Android minimum | 8.0 (API 26) |
| Target / compile SDK | 34 |
| Bahasa antarmuka | Indonesia |

## Deskripsi

ASN Unit mengonversi nilai antarsatuan dalam dua arah secara langsung saat mengetik. Aplikasi memakai keypad numerik internal sehingga keyboard sistem tidak pernah muncul, tidak meminta izin apa pun, dan tidak memerlukan koneksi internet.

## Fitur

- 9 kategori dengan 85 satuan: Panjang (13), Massa (10), Suhu (9), Luas (9), Volume (11), Kecepatan (5), Waktu (10), Tekanan (10), dan Daya (8).
- Konversi dua arah: ketuk kolom **masukan** atau **hasil**, lalu ketik pada kolom mana pun.
- Pemilih satuan per kolom, dengan satuan terakhir yang dipakai diingat untuk setiap kategori.
- Suhu mendukung nilai negatif; tombol ± dinonaktifkan pada kategori lain.
- Tekan lama kolom untuk menyalin nilai. Tekan lama tombol hapus untuk mengosongkan semua.
- Kolom masukan kosong saat pertama kali dibuka (tanpa nilai awal).
- Angka rata kiri dengan pemisah ribuan titik otomatis (`1.000`, `1.000.000`) dan koma sebagai pemisah desimal; berlaku di kolom masukan maupun hasil. Nama panjang satuan (mis. Meter, Kilometer) tampil tepat di bawah angka.
- Umpan balik sentuh keypad berupa animasi ukuran dan warna yang lembut (tanpa efek ripple).
- Format Indonesia (koma desimal), maksimum 15 karakter masukan (pemisah ribuan tidak dihitung), hasil dibulatkan hingga 4 desimal, dan memakai notasi ilmiah untuk angka yang sangat besar atau sangat kecil.
- Keadaan terakhir (kategori, nilai, kolom aktif, dan satuan) dipulihkan saat aplikasi dibuka kembali.
- Tema gelap, tata letak potret dan lanskap, serta dukungan layar tablet.

## Arsitektur

Aplikasi satu *activity* berbasis View klasik (Java), tanpa framework tambahan selain AndroidX AppCompat.

```
ConverterActivity ──► Catalog ──► Category ──► Unit      (data & rumus konversi)
        │                                       
        ├──► NumberFormatter                              (pembulatan & format hasil)
        ├──► Prefs                                        (SharedPreferences)
        └──► AsnSnack                                     (pemberitahuan singkat)
```

Setiap `Unit` mengetahui cara berubah ke dan dari satuan dasar kategorinya (`toBase` / `fromBase`). Konversi selalu `asal → dasar → tujuan`, sehingga menambah satuan cukup dengan satu baris di `Catalog`.

## Teknologi dan dependency

| Komponen | Versi | Keterangan |
|---|---|---|
| Java | 8 (source/target) | Bahasa utama |
| Android Gradle Plugin | 8.2.2 | Build |
| Gradle | 8.5 (wrapper) | Build |
| `androidx.appcompat:appcompat` | 1.6.1 | Satu-satunya dependency runtime |
| `junit:junit` | 4.13.2 | Hanya untuk uji unit |
| Font Manrope (variabel) | 4.505 | Disematkan di `res/font` |

Rincian lisensi dan atribusi ada di [LICENSES.md](LICENSES.md); riwayat perubahan di [CHANGELOG.md](CHANGELOG.md).

## Struktur proyek

```
.
├── .github/workflows/build.yml         Workflow build APK debug
├── app/
│   ├── build.gradle
│   └── src/
│       ├── main/
│       │   ├── AndroidManifest.xml
│       │   ├── java/com/asnstudio/asnunit/       
│       │   │   ├── data/   Catalog, Category, Unit, NumberFormatter
│       │   │   ├── ui/     ConverterActivity, KeypadEditText, FadingHorizontalScrollView
│       │   │   └── util/   AsnSnack, Prefs
│       │   └── res/        layout, layout-land, drawable, font, values*
│       └── test/           CatalogTest
├── gradle/wrapper/
├── build.gradle
├── settings.gradle
├── gradle.properties
├── CHANGELOG.md
├── LICENSE
├── LICENSES.md
├── NOTICE
└── README.md
```

## Persyaratan sistem

Untuk menjalankan: perangkat Android 8.0 (API 26) atau lebih baru.

Untuk membangun:

- JDK 17
- Android SDK dengan platform 34 dan build-tools 34.0.0 (Android Studio akan memasangnya otomatis)
- Koneksi internet pada build pertama (mengunduh Gradle dan dependency)

## Build dan konfigurasi

```bash
./gradlew clean assembleDebug
```

APK dihasilkan di `app/build/outputs/apk/debug/app-debug.apk`. Pasang ke perangkat:

```bash
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

Jalankan uji unit:

```bash
./gradlew testDebugUnitTest
```

Jika `local.properties` belum ada, tentukan lokasi SDK lewat `sdk.dir=/path/ke/Android/Sdk` atau variabel lingkungan `ANDROID_HOME`.

### Penandatanganan

Proyek ini hanya membangun varian *debug* dan memakai debug keystore bawaan Android (`~/.android/debug.keystore`, dibuat otomatis oleh Android Gradle Plugin). Tidak ada keystore, kata sandi, atau rahasia yang disimpan di repositori. Akibatnya, APK dari mesin atau proses CI yang berbeda bisa memiliki tanda tangan berbeda; copot pemasangan versi lama sebelum memasang yang baru bila Android menolak pembaruan.

### GitHub Actions

Workflow `Build Debug APK` berjalan pada setiap *push*, *pull request*, atau pemicu manual. Ia hanya menjalankan `assembleDebug` dan mengunggah APK sebagai *artifact* bernama `asn-unit-debug`. Tidak ada rilis, tag Git, deployment, atau publikasi otomatis.

## Catatan konversi

- Faktor satuan memakai definisi eksak (inci 0,0254 m, pound 0,45359237 kg, mil 1609,344 m, dan seterusnya).
- Tahun = 365 hari; bulan = 1/12 tahun (30,4167 hari).
- Kalori = kalori termokimia (4,184 J); BTU = BTU International Table (1055,05585262 J).
- Barel AS = 31,5 galon AS; barel Inggris = 36 galon Inggris.
- Gas mark: 1/4 = 225 °F, 1/2 = 250 °F, 1 = 275 °F, lalu naik 25 °F per tingkat. Di bawah 1/4 diekstrapolasi (0 = 200 °F).

## Lisensi dan atribusi

ASN Unit dilisensikan di bawah **Apache License 2.0** ([LICENSE](LICENSE)).

- © 2026 Alpi Sukrian Nasution, ASN Studio — modifikasi dan komponen yang dikembangkan baru.
- © Phil Shadlyn dan kontributor — bagian yang berasal dari proyek sumber [Unit Converter Ultimate](https://github.com/physphil/unitconverterultimate) (Apache-2.0).

Pemberitahuan atribusi ada di [NOTICE](NOTICE). Asal-usul tiap komponen dan lisensi pihak ketiga (AndroidX, Manrope, Material Icons, dan lainnya) ada di [LICENSES.md](LICENSES.md).
