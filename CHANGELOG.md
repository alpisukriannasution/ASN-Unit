# Changelog

Format mengikuti [Keep a Changelog](https://keepachangelog.com/id-ID/1.1.0/).

## [1.1] — 2026-12-03

### Ditambahkan
- Pemisah ribuan titik otomatis pada kolom masukan dan hasil; koma tetap sebagai pemisah desimal.
- `LICENSE` (Apache-2.0), `NOTICE`, `CHANGELOG.md`, serta pemberitahuan hak cipta dan perubahan pada header berkas.

### Diubah
- Kolom masukan kosong saat pertama kali dibuka; angka rata kiri, dengan nama panjang satuan tepat di bawahnya.
- Border kolom aktif dilembutkan (`#8E93A3` → `#575B68`); tombol pemilih satuan kembali di tengah vertikal.
- Keypad: efek ripple diganti animasi ukuran dan warna yang lembut.
- Ikon: foreground `#F2F3F5`, background `#1C1D21`.
- Identitas diubah menjadi ASN Unit, di bawah ASN Studio dan ASN Suite.
- Application ID `com.alpisukriannasution.alpisunit` → `com.asnstudio.asnunit`; berkas preferensi `alpis_unit` → `asn_unit`; artifact CI `alpis-unit-debug` → `asn-unit-debug`.
- Versi 1.1 (versionCode 2).
- Lisensi saya ubah dari "seluruh hak dilindungi" menjadi Apache-2.0, mengikuti lisensi Unit Converter Ultimate sebagai proyek asal.

### Catatan
- Karena application ID berubah, Android memperlakukan ASN Unit sebagai aplikasi baru. Data dari 1.0 tidak terbawa; versi lama perlu dicopot terpisah.

## [1.0]

Rilis awal sebagai "Alpis Unit": 9 kategori, 85 satuan, konversi dua arah, keypad internal, tema gelap, tata letak potret/lanskap.
