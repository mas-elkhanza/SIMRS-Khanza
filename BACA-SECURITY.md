# Panduan Keamanan Instalasi (issue #194)

Repo ini sumber publik: **tidak ada kredensial/kunci asli yang boleh
tertinggal di file repo mana pun**, termasuk `setting/database.ini`,
`setting/database.xml`, dan `webapps/conf/conf.php`.

## Yang wajib per instalasi (environment server/workstation)

| Variabel | Dipakai oleh | Keterangan |
|---|---|---|
| `KHANZA_HYBRID_USER` / `KHANZA_HYBRID_PASS` | PHP `conf.php` (F-01) | Kredensial hybrid-web modul webapps |
| `KHANZA_AES_KEY` / `KHANZA_AES_IV` (16 char) | `EnkripsiAES` (F-04) | Kunci `database.xml`; rotasi = enkripsi ulang file |
| `KHANZA_DB_HOST/PORT/NAME/USER/PASS` | Desktop Java `koneksiDB` (F-11) | Menggantikan `database.xml` bila diset |
| `KHANZA_DB_SSL=true` | Desktop Java (F-11) | TLS MySQL + verifikasi sertifikat server |
| `KHANZA_WEB_DB_HOST/NAME/USER/PASS` | PHP `conf.php` (F-11) | Kredensial DB webapps (ganti `root` tanpa password) |
| `KHANZA_INACBG_KEY`, `KHANZA_INACBG_URL` | PHP INA-CBG/e-Klaim (F-14) | Kunci & URL WSO2 e-Klaim RS |
| `KHANZA_TERAS_TOKEN` | PHP `apiteras.php` (F-15) | Bila integrasi Teras diaktifkan |

## Catatan migrasi

- Password di `database.xml` lama masih terbaca lewat fallback legacy
  F-04 selama transisi; setelah env diset, **enkripsi ulang**
  `database.xml` dengan kunci baru dan rotasi password DB.
- Jangan commit file `.ini`/`.xml` berisi kredensial asli ke fork publik.
