# Lisensi, Atribusi, dan Asal-usul Komponen

**ASN Unit** — ASN Suite · ASN Studio · Alpi Sukrian Nasution

ASN Unit adalah *fork* dari [Unit Converter Ultimate](https://github.com/physphil/unitconverterultimate)
oleh Phil Shadlyn (physphil), yang dilisensikan di bawah **Apache License 2.0**
(dikonfirmasi pada halaman F-Droid proyek sumber). Dokumen ini menjelaskan lisensi
proyek, asal-usul setiap komponen, dan komponen pihak ketiga.

## Lisensi proyek

Seluruh repositori ini dilisensikan di bawah **Apache License 2.0** (lihat [LICENSE](LICENSE)
dan [NOTICE](NOTICE)). Sesuai Apache-2.0 §4, proyek ini:

- menyertakan salinan lisensi (`LICENSE`);
- mempertahankan pemberitahuan hak cipta proyek sumber pada bagian yang berasal darinya (`NOTICE`, header berkas);
- menandai berkas yang dimodifikasi dengan pemberitahuan perubahan pada header-nya;
- menambahkan hak cipta sendiri untuk modifikasi dan komponen baru.

Hak cipta:

- © Phil Shadlyn dan kontributor Unit Converter Ultimate — bagian yang berasal dari proyek sumber.
- © 2026 Alpi Sukrian Nasution, ASN Studio — modifikasi dan komponen yang dikembangkan baru.

Nama, logo, dan merek **ASN Unit**, **ASN Studio**, dan **ASN Suite** milik Alpi Sukrian Nasution /
ASN Studio. Nama dan merek Unit Converter Ultimate milik pemiliknya masing-masing dan tidak dipakai
untuk mempromosikan produk ini (Apache-2.0 §6).

## Asal-usul komponen proyek

Arsip proyek tidak memuat riwayat Git maupun header per berkas, sehingga asal-usul tiap berkas
tidak dapat dibuktikan dari arsip itu sendiri. Aturan yang dipakai:

1. Komponen yang jelas dibuat khusus untuk ASN Unit (penamaan `asn_*`, tampilan, keypad, ikon, dokumentasi,
   CI, dan seluruh fungsi baru v1.1) dinyatakan **dibuat oleh Alpi Sukrian Nasution**.
2. Komponen inti konversi satuan yang asal-usulnya tidak dapat diverifikasi dinyatakan sebagai
   **bagian dari proyek sumber**, dengan catatan modifikasi oleh Alpi Sukrian Nasution.
3. Komponen pihak ketiga tetap memakai lisensinya sendiri (bagian di bawah).

| Komponen | Pernyataan |
|---|---|
| `data/Catalog.java`, `data/Category.java`, `data/Unit.java` (model dan data konversi satuan) | Bagian dari proyek sumber; dimodifikasi oleh Alpi Sukrian Nasution |
| `data/NumberFormatter.java` | Bagian dari proyek sumber; dimodifikasi (v1.1: pemisah ribuan) oleh Alpi Sukrian Nasution |
| `test/.../CatalogTest.java` | Bagian dari proyek sumber; dimodifikasi (v1.1: uji pemisah ribuan) oleh Alpi Sukrian Nasution |
| `ui/ConverterActivity.java`, `ui/KeypadEditText.java`, `ui/FadingHorizontalScrollView.java` | Dibuat oleh Alpi Sukrian Nasution |
| `util/AsnSnack.java`, `util/Prefs.java` | Dibuat oleh Alpi Sukrian Nasution |
| `res/layout*`, `res/drawable*`, `res/animator`, `res/anim`, `res/interpolator`, `res/color`, `res/values*` (kecuali tiga ikon Material) | Dibuat oleh Alpi Sukrian Nasution |
| Ikon peluncur (`ic_launcher_foreground.xml`, `mipmap-anydpi/ic_launcher.xml`) | Dibuat oleh Alpi Sukrian Nasution |
| `asn_ic_check.xml`, `asn_ic_expand_more.xml`, `asn_ic_backspace.xml` | Google LLC, Material Design Icons (Apache-2.0) |
| `res/font/manrope_vf.ttf` dan `font/manrope*.xml` | The Manrope Project Authors (OFL 1.1); XML pembungkus dibuat oleh Alpi Sukrian Nasution |
| `build.gradle`, `app/build.gradle`, `settings.gradle`, `gradle.properties`, `.github/workflows/build.yml`, `.gitignore` | Dibuat oleh Alpi Sukrian Nasution |
| `gradlew`, `gradlew.bat`, `gradle/wrapper/*` | Gradle, Inc. (Apache-2.0) |
| `README.md`, `CHANGELOG.md`, `LICENSES.md`, `NOTICE` | Dibuat oleh Alpi Sukrian Nasution |

Bila riwayat Git menunjukkan asal berbeda untuk suatu berkas, perbarui tabel ini dan header berkas yang bersangkutan.

## Komponen yang terdistribusi di dalam APK

| Komponen | Versi | Pemilik hak cipta | Lisensi |
|---|---|---|---|
| AndroidX AppCompat dan seluruh pustaka AndroidX turunannya | 1.6.1 | The Android Open Source Project | Apache-2.0 |
| Kotlin Standard Library (transitif) | ditentukan Gradle | JetBrains s.r.o. dan kontributor Kotlin | Apache-2.0 |
| JetBrains Annotations (transitif) | ditentukan Gradle | JetBrains s.r.o. | Apache-2.0 |
| Guava ListenableFuture (transitif) | ditentukan Gradle | Google LLC dan kontributor Guava | Apache-2.0 |
| Font Manrope (variabel) | 4.505 | The Manrope Project Authors | SIL OFL 1.1 |
| Ikon *check*, *expand_more*, *backspace* | — | Google LLC (Material Design Icons) | Apache-2.0 |

Pustaka transitif di atas adalah daftar yang diketahui dari metadata AppCompat 1.6.1. Versi persis yang terpasang ditentukan Gradle saat build; periksa dengan `./gradlew :app:dependencies --configuration releaseRuntimeClasspath`.

### Kewajiban

**Apache-2.0** (AndroidX, Kotlin, JetBrains Annotations, Guava, ikon Material): salinan lisensi harus disertakan saat distribusi, pemberitahuan hak cipta dipertahankan, dan perubahan pada berkas yang dimodifikasi diberi tanda. Teks lengkap ada di bagian bawah. Bila sebuah artefak membawa berkas `NOTICE`, isinya harus ikut disertakan; pada saat dokumen ini disusun keberadaan `NOTICE` di artefak tersebut belum dapat diperiksa.

**SIL Open Font License 1.1** (Manrope): hak cipta dan teks lisensi harus menyertai setiap salinan font, font tidak boleh dijual tersendiri, dan font tetap berada di bawah lisensi yang sama. Berkas `manrope_vf.ttf` di proyek ini tampak telah dimodifikasi dari distribusi aslinya (sumbu bobot hanya 400–700 dan 385 glyph); modifikasi semacam ini diizinkan OFL. Metadata font tidak mencantumkan *Reserved Font Name*.

Pemberitahuan hak cipta font, sebagaimana tertanam pada berkas:

> Copyright 2019 The Manrope Project Authors (https://github.com/googlefonts/manrope)

**Ikon Material Design**: tiga berkas `asn_ic_check.xml`, `asn_ic_expand_more.xml`, dan `asn_ic_backspace.xml` memiliki geometri yang identik dengan ikon Material Icons milik Google (Apache-2.0). Atribusi dicantumkan secara konservatif. Ikon peluncur (`ic_launcher_foreground.xml`) dibuat oleh Alpi Sukrian Nasution.

## Komponen pengembangan (tidak terdistribusi di APK)

| Komponen | Versi | Pemilik hak cipta | Lisensi |
|---|---|---|---|
| Android Gradle Plugin | 8.2.2 | Google LLC | Apache-2.0 |
| Gradle dan Gradle Wrapper | 8.5 | Gradle, Inc. | Apache-2.0 |
| JUnit (hanya uji unit) | 4.13.2 | JUnit contributors | EPL-1.0 |
| Hamcrest Core (dependency JUnit) | 1.3 | Hamcrest contributors | BSD-3-Clause |
| `actions/checkout`, `actions/setup-java`, `actions/upload-artifact` | v4 | GitHub, Inc. | MIT |

Komponen ini hanya dipakai saat build dan pengujian sehingga tidak menimbulkan kewajiban atribusi pada APK. `gradle-wrapper.jar` disertakan di repositori dan tetap berlisensi Apache-2.0 milik Gradle, Inc.

## Teks lisensi

### Apache License 2.0

```text
                                 Apache License
                           Version 2.0, January 2004
                        http://www.apache.org/licenses/

   TERMS AND CONDITIONS FOR USE, REPRODUCTION, AND DISTRIBUTION

   1. Definitions.

      "License" shall mean the terms and conditions for use, reproduction,
      and distribution as defined by Sections 1 through 9 of this document.

      "Licensor" shall mean the copyright owner or entity authorized by
      the copyright owner that is granting the License.

      "Legal Entity" shall mean the union of the acting entity and all
      other entities that control, are controlled by, or are under common
      control with that entity. For the purposes of this definition,
      "control" means (i) the power, direct or indirect, to cause the
      direction or management of such entity, whether by contract or
      otherwise, or (ii) ownership of fifty percent (50%) or more of the
      outstanding shares, or (iii) beneficial ownership of such entity.

      "You" (or "Your") shall mean an individual or Legal Entity
      exercising permissions granted by this License.

      "Source" form shall mean the preferred form for making modifications,
      including but not limited to software source code, documentation
      source, and configuration files.

      "Object" form shall mean any form resulting from mechanical
      transformation or translation of a Source form, including but
      not limited to compiled object code, generated documentation,
      and conversions to other media types.

      "Work" shall mean the work of authorship, whether in Source or
      Object form, made available under the License, as indicated by a
      copyright notice that is included in or attached to the work
      (an example is provided in the Appendix below).

      "Derivative Works" shall mean any work, whether in Source or Object
      form, that is based on (or derived from) the Work and for which the
      editorial revisions, annotations, elaborations, or other modifications
      represent, as a whole, an original work of authorship. For the purposes
      of this License, Derivative Works shall not include works that remain
      separable from, or merely link (or bind by name) to the interfaces of,
      the Work and Derivative Works thereof.

      "Contribution" shall mean any work of authorship, including
      the original version of the Work and any modifications or additions
      to that Work or Derivative Works thereof, that is intentionally
      submitted to Licensor for inclusion in the Work by the copyright owner
      or by an individual or Legal Entity authorized to submit on behalf of
      the copyright owner. For the purposes of this definition, "submitted"
      means any form of electronic, verbal, or written communication sent
      to the Licensor or its representatives, including but not limited to
      communication on electronic mailing lists, source code control systems,
      and issue tracking systems that are managed by, or on behalf of, the
      Licensor for the purpose of discussing and improving the Work, but
      excluding communication that is conspicuously marked or otherwise
      designated in writing by the copyright owner as "Not a Contribution."

      "Contributor" shall mean Licensor and any individual or Legal Entity
      on behalf of whom a Contribution has been received by Licensor and
      subsequently incorporated within the Work.

   2. Grant of Copyright License. Subject to the terms and conditions of
      this License, each Contributor hereby grants to You a perpetual,
      worldwide, non-exclusive, no-charge, royalty-free, irrevocable
      copyright license to reproduce, prepare Derivative Works of,
      publicly display, publicly perform, sublicense, and distribute the
      Work and such Derivative Works in Source or Object form.

   3. Grant of Patent License. Subject to the terms and conditions of
      this License, each Contributor hereby grants to You a perpetual,
      worldwide, non-exclusive, no-charge, royalty-free, irrevocable
      (except as stated in this section) patent license to make, have made,
      use, offer to sell, sell, import, and otherwise transfer the Work,
      where such license applies only to those patent claims licensable
      by such Contributor that are necessarily infringed by their
      Contribution(s) alone or by combination of their Contribution(s)
      with the Work to which such Contribution(s) was submitted. If You
      institute patent litigation against any entity (including a
      cross-claim or counterclaim in a lawsuit) alleging that the Work
      or a Contribution incorporated within the Work constitutes direct
      or contributory patent infringement, then any patent licenses
      granted to You under this License for that Work shall terminate
      as of the date such litigation is filed.

   4. Redistribution. You may reproduce and distribute copies of the
      Work or Derivative Works thereof in any medium, with or without
      modifications, and in Source or Object form, provided that You
      meet the following conditions:

      (a) You must give any other recipients of the Work or
          Derivative Works a copy of this License; and

      (b) You must cause any modified files to carry prominent notices
          stating that You changed the files; and

      (c) You must retain, in the Source form of any Derivative Works
          that You distribute, all copyright, patent, trademark, and
          attribution notices from the Source form of the Work,
          excluding those notices that do not pertain to any part of
          the Derivative Works; and

      (d) If the Work includes a "NOTICE" text file as part of its
          distribution, then any Derivative Works that You distribute must
          include a readable copy of the attribution notices contained
          within such NOTICE file, excluding those notices that do not
          pertain to any part of the Derivative Works, in at least one
          of the following places: within a NOTICE text file distributed
          as part of the Derivative Works; within the Source form or
          documentation, if provided along with the Derivative Works; or,
          within a display generated by the Derivative Works, if and
          wherever such third-party notices normally appear. The contents
          of the NOTICE file are for informational purposes only and
          do not modify the License. You may add Your own attribution
          notices within Derivative Works that You distribute, alongside
          or as an addendum to the NOTICE text from the Work, provided
          that such additional attribution notices cannot be construed
          as modifying the License.

      You may add Your own copyright statement to Your modifications and
      may provide additional or different license terms and conditions
      for use, reproduction, or distribution of Your modifications, or
      for any such Derivative Works as a whole, provided Your use,
      reproduction, and distribution of the Work otherwise complies with
      the conditions stated in this License.

   5. Submission of Contributions. Unless You explicitly state otherwise,
      any Contribution intentionally submitted for inclusion in the Work
      by You to the Licensor shall be under the terms and conditions of
      this License, without any additional terms or conditions.
      Notwithstanding the above, nothing herein shall supersede or modify
      the terms of any separate license agreement you may have executed
      with Licensor regarding such Contributions.

   6. Trademarks. This License does not grant permission to use the trade
      names, trademarks, service marks, or product names of the Licensor,
      except as required for reasonable and customary use in describing the
      origin of the Work and reproducing the content of the NOTICE file.

   7. Disclaimer of Warranty. Unless required by applicable law or
      agreed to in writing, Licensor provides the Work (and each
      Contributor provides its Contributions) on an "AS IS" BASIS,
      WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or
      implied, including, without limitation, any warranties or conditions
      of TITLE, NON-INFRINGEMENT, MERCHANTABILITY, or FITNESS FOR A
      PARTICULAR PURPOSE. You are solely responsible for determining the
      appropriateness of using or redistributing the Work and assume any
      risks associated with Your exercise of permissions under this License.

   8. Limitation of Liability. In no event and under no legal theory,
      whether in tort (including negligence), contract, or otherwise,
      unless required by applicable law (such as deliberate and grossly
      negligent acts) or agreed to in writing, shall any Contributor be
      liable to You for damages, including any direct, indirect, special,
      incidental, or consequential damages of any character arising as a
      result of this License or out of the use or inability to use the
      Work (including but not limited to damages for loss of goodwill,
      work stoppage, computer failure or malfunction, or any and all
      other commercial damages or losses), even if such Contributor
      has been advised of the possibility of such damages.

   9. Accepting Warranty or Additional Liability. While redistributing
      the Work or Derivative Works thereof, You may choose to offer,
      and charge a fee for, acceptance of support, warranty, indemnity,
      or other liability obligations and/or rights consistent with this
      License. However, in accepting such obligations, You may act only
      on Your own behalf and on Your sole responsibility, not on behalf
      of any other Contributor, and only if You agree to indemnify,
      defend, and hold each Contributor harmless for any liability
      incurred by, or claims asserted against, such Contributor by reason
      of your accepting any such warranty or additional liability.

   END OF TERMS AND CONDITIONS

   APPENDIX: How to apply the Apache License to your work.

      To apply the Apache License to your work, attach the following
      boilerplate notice, with the fields enclosed by brackets "[]"
      replaced with your own identifying information. (Don't include
      the brackets!)  The text should be enclosed in the appropriate
      comment syntax for the file format. We also recommend that a
      file or class name and description of purpose be included on the
      same "printed page" as the copyright notice for easier
      identification within third-party archives.

   Copyright [yyyy] [name of copyright owner]

   Licensed under the Apache License, Version 2.0 (the "License");
   you may not use this file except in compliance with the License.
   You may obtain a copy of the License at

       http://www.apache.org/licenses/LICENSE-2.0

   Unless required by applicable law or agreed to in writing, software
   distributed under the License is distributed on an "AS IS" BASIS,
   WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   See the License for the specific language governing permissions and
   limitations under the License.
```

### SIL Open Font License 1.1

Copyright 2019 The Manrope Project Authors (https://github.com/googlefonts/manrope)

```text
SIL OPEN FONT LICENSE Version 1.1 - 26 February 2007

PREAMBLE The goals of the Open Font License (OFL) are to stimulate
worldwide development of collaborative font projects, to support the font
creation efforts of academic and linguistic communities, and to provide
a free and open framework in which fonts may be shared and improved in
partnership with others.

The OFL allows the licensed fonts to be used, studied, modified and
redistributed freely as long as they are not sold by themselves.
The fonts, including any derivative works, can be bundled, embedded,
redistributed and/or sold with any software provided that any reserved
names are not used by derivative works.  The fonts and derivatives,
however, cannot be released under any other type of license.  The
requirement for fonts to remain under this license does not apply to
any document created using the fonts or their derivatives.

DEFINITIONS
"Font Software" refers to the set of files released by the Copyright
Holder(s) under this license and clearly marked as such.
This may include source files, build scripts and documentation.

"Reserved Font Name" refers to any names specified as such after the
copyright statement(s).

"Original Version" refers to the collection of Font Software components
as distributed by the Copyright Holder(s).

"Modified Version" refers to any derivative made by adding to, deleting,
or substituting — in part or in whole — any of the components of the Original Version, by changing formats or
by porting the Font Software to a new environment.

"Author" refers to any designer, engineer, programmer, technical writer
or other person who contributed to the Font Software.

PERMISSION & CONDITIONS

Permission is hereby granted, free of charge, to any person obtaining a
copy of the Font Software, to use, study, copy, merge, embed, modify,
redistribute, and sell modified and unmodified copies of the Font
Software, subject to the following conditions:

1) Neither the Font Software nor any of its individual components,in
   Original or Modified Versions, may be sold by itself.

2) Original or Modified Versions of the Font Software may be bundled,
   redistributed and/or sold with any software, provided that each copy
   contains the above copyright notice and this license. These can be
   included either as stand-alone text files, human-readable headers or
   in the appropriate machine-readable metadata fields within text or
   binary files as long as those fields can be easily viewed by the user.

3) No Modified Version of the Font Software may use the Reserved Font
   Name(s) unless explicit written permission is granted by the
   corresponding Copyright Holder. This restriction only applies to the
   primary font name as presented to the users.

4) The name(s) of the Copyright Holder(s) or the Author(s) of the Font
   Software shall not be used to promote, endorse or advertise any
   Modified Version, except to acknowledge the contribution(s) of the
   Copyright Holder(s) and the Author(s) or with their explicit written
   permission.

5) The Font Software, modified or unmodified, in part or in whole, must
   be distributed entirely under this license, and must not be distributed
   under any other license. The requirement for fonts to remain under
   this license does not apply to any document created using the Font
   Software.

TERMINATION
This license becomes null and void if any of the above conditions are not met.

DISCLAIMER
THE FONT SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND,
EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO ANY WARRANTIES OF
MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT
OF COPYRIGHT, PATENT, TRADEMARK, OR OTHER RIGHT.  IN NO EVENT SHALL THE
COPYRIGHT HOLDER BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY,
INCLUDING ANY GENERAL, SPECIAL, INDIRECT, INCIDENTAL, OR CONSEQUENTIAL
DAMAGES, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING
FROM, OUT OF THE USE OR INABILITY TO USE THE FONT SOFTWARE OR FROM OTHER
DEALINGS IN THE FONT SOFTWARE.

```
