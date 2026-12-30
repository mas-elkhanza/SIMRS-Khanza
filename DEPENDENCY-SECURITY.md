# Inventaris Dependensi Java (F-10, issue #194)

Tanggal: 2026-12-30. Metode: manifest `resumepasien/resume.jar` (Class-Path, 109 jar)
+ impor source `KhanzaHMSResume/src` + `find` atas 116 jar di repo.

## Jar berisiko yang SUDAH dicabut dari Class-Path resume.jar di PR ini

Source `KhanzaHMSResume` tidak mengimpor satu pun API berikut,
jadi jar ini murni beban warisan classpath:

| Jar | Risiko diketahui |
|---|---|
| log4j-1.2.15 | Log4Shell tidak berlaku (1.x), tetapi CVE lama & tidak terawat |
| jackson-databind-2.2.3, jackson-all-1.9.0, jackson-annotations-2.1.2, com.fasterxml.jackson.core | Rangkaian CVE deserialisasi 2017-2020 |
| commons-collections-2.1.1 | CVE-2015-7501 (deserialisasi) |
| commons-beanutils-1.8.0 | CVE-2014-0114, CVE-2019-10086 |
| commons-digester-1.7 | sangat lama, tidak terawat |
| batik-* (12 jar) | CVE XXE/SSRF lama (Batik 1.x awal) |
| bsh-2.0b4 (BeanShell) | tidak terawat sejak 2006 |
| ant-1.7.1, antlr-2.7.5 | versi 2000-an |
| hibernate3.jar | Hibernate 3.x EOL |

File jar-nya tetap ada di `resumepasien/lib/` (tidak dihapus) agar
rollback cukup mengembalikan entri Class-Path di manifest.

## Masih di classpath (perlu keputusan maintainer, satu per satu)

- jasperreports-3.7.0 + iReport + poi-3.2/3.9: dipakai `com-jaspersoft-ireport`
  dan laporan PDF/Excel; upgrade mayor butuh uji regresi template.
- mysql-connector-java-5.1.39: ganti ke Connector/J 8.x (perlu uji driver).
- spring-* 2.5.5/3.1/3.2 campuran + groovy-all-1.5.5 + rhino: tumpang tindih
  versi; konsolidasi butuh audit pemakai nyata.
- hsqldb-1.8.0-10, xalan-2.6.0, xercesImpl-2.7.0: parser lama.

## Cara verifikasi perubahan ini

1. `unzip -p resumepasien/resume.jar META-INF/MANIFEST.MF` tidak lagi
   memuat jar pada tabel di atas.
2. Jalankan `resume.jar` di lingkungan uji: menu utama + cetak resume
   pasien harus tetap bekerja (source tidak memakai API yang dicabut).

## Di luar resume.jar

Proyek satelit lain (`KhanzaHMSService*`, `KhanzaAntrianLoket*`, dst.)
mereferensikan jar yang sama di `nbproject/project.properties`.
Pencabutan di sana harus dilakukan per proyek dengan uji jalan
masing-masing; tidak dicampur ke PR ini.
