# ASN Unit

Aplikasi konversi satuan Android yang ringan, luring, dan berbahasa Indonesia. Bagian dari **ASN Suite**.

Saya mengembangkan ASN Unit sebagai *custom build* dari [Unit Converter Ultimate](https://github.com/physphil/unitconverterultimate) oleh Phil Shadlyn, yang berlisensi Apache-2.0. Lihat [Lisensi](#lisensi).

| | |
|---|---|
| Versi | 1.1 (versionCode 2) |
| Pengembang | Alpi Sukrian Nasution, ASN Studio |
| Application ID | `com.asnstudio.asnunit` |
| Android | minimum 8.0 (API 26); target dan compile SDK 34 |

## Fitur

- 9 kategori, 85 satuan: Panjang (13), Massa (10), Suhu (9), Luas (9), Volume (11), Kecepatan (5), Waktu (10), Tekanan (10), Daya (8).
- Konversi dua arah: ketik pada kolom masukan atau hasil. Keypad internal, sehingga keyboard sistem tidak muncul.
- Satuan terakhir yang dipakai diingat per kategori; keadaan terakhir dipulihkan saat aplikasi dibuka kembali.
- Pemisah ribuan titik otomatis, koma desimal, maksimum 15 karakter masukan, hasil dibulatkan hingga 4 desimal, dan notasi ilmiah untuk nilai ekstrem.
- Nilai negatif pada kategori Suhu. Tekan lama kolom untuk menyalin; tekan lama tombol hapus untuk mengosongkan semua.
- Tema gelap, tata letak potret/lanskap, dan dukungan tablet.
- Tanpa izin aplikasi dan tanpa koneksi internet.

## Arsitektur

Satu *activity* berbasis View klasik (Java); satu-satunya dependency runtime adalah AndroidX AppCompat.

```
ConverterActivity ──► Catalog ──► Category ──► Unit    data dan rumus konversi
        ├──► NumberFormatter                           pembulatan dan format hasil
        ├──► Prefs                                     SharedPreferences
        └──► AsnSnack                                  pemberitahuan singkat
```

Setiap `Unit` mendefinisikan `toBase` dan `fromBase`. Konversi selalu `asal → dasar → tujuan`, sehingga satuan baru cukup ditambahkan satu baris di `Catalog`.

## Teknologi

| Komponen | Versi |
|---|---|
| Java (source/target) | 8 |
| Android Gradle Plugin | 8.2.2 |
| Gradle (wrapper) | 8.5 |
| `androidx.appcompat:appcompat` | 1.6.1 |
| `junit:junit` (uji unit) | 4.13.2 |
| Font Manrope (variabel) | 4.505 |

## Struktur proyek

```
.github/workflows/build.yml     Build APK debug
app/src/main/java/com/asnstudio/asnunit/{data,ui,util}
app/src/main/res/               layout, layout-land, drawable, font, values*
app/src/test/                   CatalogTest
CHANGELOG.md  LICENSE  LICENSES.md  NOTICE  README.md
```

## Build

Prasyarat: JDK 17 dan Android SDK (platform 34, build-tools 34.0.0). Tentukan lokasi SDK lewat `ANDROID_HOME` atau `local.properties` (`sdk.dir=...`).

```bash
./gradlew clean assembleDebug     # app/build/outputs/apk/debug/app-debug.apk
./gradlew testDebugUnitTest       # uji unit
```

Saya hanya membangun varian *debug*, yang ditandatangani dengan debug keystore bawaan Android. Tidak ada keystore atau rahasia yang saya simpan di repositori. Karena tanda tangan dapat berbeda antarmesin, copot versi lama bila Android menolak pembaruan.

Workflow CI (`Build Debug APK`) berjalan pada *push*, *pull request*, dan pemicu manual. Ia hanya membangun dan mengunggah artifact `asn-unit-debug`; saya tidak mengotomatiskan rilis atau publikasi.

## Catatan konversi

- Faktor satuan memakai definisi eksak (inci = 0,0254 m; pon = 0,45359237 kg; mil = 1609,344 m).
- Tahun = 365 hari; bulan = 1/12 tahun.
- Kalori = kalori termokimia (4,184 J); BTU = International Table (1055,05585262 J).
- Barel AS = 31,5 galon AS; barel Inggris = 36 galon Inggris.
- Gas mark: 1/4 = 225 °F, 1/2 = 250 °F, 1 = 275 °F, lalu naik 25 °F per tingkat; di bawah 1/4 diekstrapolasi (0 = 200 °F).

## Lisensi

Apache License 2.0 ([LICENSE](LICENSE), [NOTICE](NOTICE)).

- © Phil Shadlyn dan kontributor: bagian yang berasal dari Unit Converter Ultimate.
- © 2026 Alpi Sukrian Nasution, ASN Studio: modifikasi dan komponen yang saya tambahkan.

Asal-usul komponen dan lisensi pihak ketiga: [LICENSES.md](LICENSES.md). Riwayat perubahan: [CHANGELOG.md](CHANGELOG.md).
