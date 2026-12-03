# Changelog

Format mengikuti [Keep a Changelog](https://keepachangelog.com/id-ID/1.1.0/); versi mengikuti penomoran `major.minor`.

## [1.1] — 2026-12-03

### Ditambahkan
- Pemisah ribuan otomatis dengan titik (`1.000`, `1.000.000`); koma tetap sebagai pemisah desimal. Berlaku pada kolom masukan dan hasil.
- `LICENSE` (Apache-2.0), `NOTICE`, dan `CHANGELOG.md`.
- Pemberitahuan hak cipta dan perubahan pada header berkas sumber, resource, dan konfigurasi.

### Diubah
- Kolom masukan kini kosong saat aplikasi pertama kali dibuka (sebelumnya terisi `1`).
- Angka pada kolom masukan dan hasil rata kiri.
- Nama panjang satuan (Meter, Kilometer, dst.) tampil tepat di bawah angka.
- Tombol pemilihan satuan kembali berada di tengah vertikal kolom.
- Border kolom aktif/fokus dilembutkan (`#8E93A3` → `#575B68`).
- Keypad: efek ripple dihapus, diganti animasi ukuran dan perubahan warna yang lembut saat disentuh.
- Ikon aplikasi: foreground `#F2F3F5`, background `#1C1D21`.
- Identitas: nama **ASN Unit**, pengembang Alpi Sukrian Nasution, perusahaan ASN Studio, suite ASN Suite.
- Application ID dan package: `com.alpisukriannasution.alpisunit` → `com.asnstudio.asnunit`.
- Nama berkas preferensi `alpis_unit` → `asn_unit`; nama artifact CI `alpis-unit-debug` → `asn-unit-debug`.
- Versi: `versionName` 1.1, `versionCode` 2.
- Lisensi: dari "seluruh hak dilindungi" menjadi Apache-2.0, karena proyek ini fork dari Unit Converter Ultimate (Apache-2.0).

### Catatan
- Karena application ID berubah, Android memperlakukan ASN Unit sebagai aplikasi baru; data tersimpan dari versi 1.0 tidak terbawa dan versi lama dapat dicopot terpisah.
- README sebelumnya menyebut `build-debug.yml`; berkas yang sebenarnya `build.yml`. Dokumentasi diperbaiki.

## [1.0]

Rilis awal (sebagai "Alpis Unit"): 9 kategori, 85 satuan, konversi dua arah, keypad internal, tema gelap, tata letak potret/lanskap.
