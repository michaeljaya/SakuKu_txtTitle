# SakuKu - Pencatat Keuangan Mandiri

SakuKu adalah aplikasi Android pencatat keuangan pribadi untuk memantau saldo, mencatat pemasukan dan pengeluaran harian, melihat ringkasan per kategori serta metode bayar, dan mengatur batas pengeluaran.

## 1. Identitas Kelompok & Mata Kuliah

| Keterangan | Detail |
| :--- | :--- |
| Nama Aplikasi | SakuKu |
| Kelompok | `txtTitle` |
| Mata Kuliah | Native Mobile Programming (`1604C052`) |

### Anggota Kelompok

| Nama Mahasiswa | NRP |
| :--- | :--- |
| Michael Jaya | `160424096` |
| Richard Gerard Soentanto | `160424099` |
| Dylan Xisco Hidayat | `160424106` |

## 2. Tampilan Aplikasi

<table>
  <tr>
    <td align="center" width="20%">
      <img src="screenshots/splash.png" alt="Splash Screen" width="170" /><br />
      <b>Splash Screen</b><br />
      <sub><code>SplashActivity</code></sub>
    </td>
    <td align="center" width="20%">
      <img src="screenshots/beranda.png" alt="Beranda" width="170" /><br />
      <b>Beranda</b><br />
      <sub><code>BerandaFragment</code></sub>
    </td>
    <td align="center" width="20%">
      <img src="screenshots/riwayat.png" alt="Riwayat Transaksi" width="170" /><br />
      <b>Riwayat Transaksi</b><br />
      <sub><code>RiwayatFragment</code></sub>
    </td>
    <td align="center" width="20%">
      <img src="screenshots/detail_transaksi.png" alt="Detail Transaksi" width="170" /><br />
      <b>Detail Transaksi</b><br />
      <sub><code>DetailTransaksiActivity</code></sub>
    </td>
    <td align="center" width="20%">
      <img src="screenshots/catat_pengeluaran.png" alt="Catat Pengeluaran" width="170" /><br />
      <b>Catat (Pengeluaran)</b><br />
      <sub><code>CatatFragment</code></sub>
    </td>
  </tr>
  <tr>
    <td align="center" width="20%">
      <img src="screenshots/catat_pemasukan.png" alt="Catat Pemasukan" width="170" /><br />
      <b>Catat (Pemasukan)</b><br />
      <sub><code>CatatFragment</code></sub>
    </td>
    <td align="center" width="20%">
      <img src="screenshots/analisis.png" alt="Analisis Keuangan" width="170" /><br />
      <b>Analisis (Ringkasan)</b><br />
      <sub><code>AnalisisFragment</code></sub>
    </td>
    <td align="center" width="20%">
      <img src="screenshots/analisis_lanjutan.png" alt="Analisis Lanjutan" width="170" /><br />
      <b>Analisis (Kantong &amp; Terbesar)</b><br />
      <sub><code>AnalisisFragment</code></sub>
    </td>
    <td align="center" width="20%">
      <img src="screenshots/akun.png" alt="Profil dan Preferensi Akun" width="170" /><br />
      <b>Akun &amp; Preferensi</b><br />
      <sub><code>AkunFragment</code></sub>
    </td>
    <td align="center" width="20%">
      <img src="screenshots/akun_tentang.png" alt="Tentang Aplikasi dan Kelompok" width="170" /><br />
      <b>Tentang &amp; Kelompok</b><br />
      <sub><code>AkunFragment</code></sub>
    </td>
  </tr>
</table>

## 3. Cara Instalasi & Menjalankan di Laptop

### Prasyarat
- Git
- Android Studio dengan Android SDK (`compileSdk 37`, minimal Android 8.0 / API 26, JDK 11)
- XAMPP (Apache, PHP, dan MySQL)

### Langkah Instalasi

1. **Clone repositori**
   Jalankan perintah berikut di terminal (`PowerShell`, `Command Prompt`, atau `Git Bash`):
   ```bash
   git clone https://github.com/michaeljaya/SakuKu_txtTitle.git
   cd SakuKu_txtTitle
   ```

2. **Setup backend PHP dan database di XAMPP**
   - Jalankan XAMPP Control Panel, lalu nyalakan **Apache** dan **MySQL**.
   - Salin seluruh isi folder `backend/` ke dalam `htdocs` dengan nama folder `sakuku`:
     - Windows: `C:\xampp\htdocs\sakuku\`
     - macOS: `/Applications/XAMPP/xamppfiles/htdocs/sakuku/`
     - Linux: `/opt/lampp/htdocs/sakuku/`
   - Pastikan kelima file PHP (`koneksi.php`, `get_ringkasan.php`, `get_transaksi.php`, `tambah_transaksi.php`, `hapus_transaksi.php`) ada di dalam folder `sakuku/`. Jika port atau password MySQL di laptop berbeda, ubah konfigurasi di `koneksi.php`. Zona waktu default di file tersebut memakai `Asia/Jakarta`.
   - Buka `http://localhost/phpmyadmin`, masuk ke tab **Import**, lalu pilih `backend/sakuku_db.sql` dan jalankan. File ini otomatis membuat database `sakuku_db`, tabel `transaksi`, dan 5 data contoh awal.
   - Cek di browser dengan membuka `http://localhost/sakuku/get_ringkasan.php`. Jika muncul JSON `"result":"SUCCESS"`, backend siap dipakai.

3. **Buka proyek dan cek alamat server di Android Studio**
   - Buka Android Studio -> **Open** -> pilih folder `SakuKu_txtTitle`, lalu tunggu proses Gradle Sync selesai.
   - Cek URL endpoint pada 5 file berikut (`BerandaFragment.kt`, `RiwayatFragment.kt`, `CatatFragment.kt`, `AnalisisFragment.kt`, `DetailTransaksiActivity.kt`):
     - Untuk Android Emulator, biarkan `http://10.0.2.2/sakuku/...` (sudah menjadi bawaan repositori dan langsung mengarah ke `localhost` laptop).
     - Untuk HP fisik, sambungkan laptop dan HP ke WiFi atau hotspot yang sama, cek IPv4 laptop (`ipconfig` di Windows, `ip a` atau `ifconfig` di Linux/macOS), lalu ganti `10.0.2.2` ke IP tersebut (misalnya `http://192.168.1.10/sakuku/...`) dan pastikan firewall tidak memblokir Apache.

4. **Build dan jalankan aplikasi**
   - Pilih Emulator atau HP fisik (Android 8.0 ke atas), lalu klik **Run 'app'** (`Shift + F10`) atau jalankan lewat terminal:
     ```bash
     # Windows
     .\gradlew.bat installDebug

     # macOS / Linux
     ./gradlew installDebug
     ```

## 4. Arsitektur & Struktur Proyek

Aplikasi dibuat memakai Kotlin dan layout XML dengan ViewBinding:

- Terdapat 3 Activity (`SplashActivity`, `MainActivity`, `DetailTransaksiActivity`) dan 5 Fragment (`BerandaFragment`, `RiwayatFragment`, `CatatFragment`, `AnalisisFragment`, `AkunFragment`) yang diatur memakai `ViewPager2` (`VIewPagerAdapter`) dan `BottomNavigationView`.
- Daftar transaksi memakai `RecyclerView` dan `CardView` melalui `TransaksiAdapter`.
- Formulir dan filter memakai komponen Android seperti `Spinner`, `RadioGroup`/`RadioButton`, `CheckBox`, `EditText`, `TextInputLayout`, `LinearProgressIndicator`, dan `AlertDialog`.
- Pengambilan data ke API PHP memakai `Volley` (`StringRequest`) dan parsing JSON memakai `Gson` serta `JSONObject`.
- Data profil dan preferensi disimpan secara lokal di `SharedPreferences` (`"SakuKuPreferences"`).
- Fitur bagikan detail transaksi menggunakan Implicit Intent (`Intent.ACTION_SEND`).

### Struktur Direktori

```text
SakuKu/
├── app/src/main/
│   ├── java/com/txttitle/sakuku/
│   │   ├── SplashActivity.kt
│   │   ├── MainActivity.kt
│   │   ├── DetailTransaksiActivity.kt
│   │   ├── adapter/                     # TransaksiAdapter, VIewPagerAdapter
│   │   ├── data/                        # TransaksiData, RingkasanData
│   │   └── fragment/                    # Beranda, Riwayat, Catat, Analisis, Akun
│   └── res/
│       ├── color/                       # nav_item_color, spinner_item_text, btn_preferensi_*
│       ├── drawable/                    # Ikon kategori, aksi, dan shape XML
│       ├── layout/                      # Layout Activity, Fragment, dan Card item
│       ├── menu/                        # bottom_navigation_menu.xml
│       └── values/                      # colors.xml, strings.xml, themes.xml
├── backend/                             # API PHP dan sakuku_db.sql
├── screenshots/                         # Tangkapan layar aplikasi dan design system
└── README.md
```

## 5. Fitur Aplikasi

### A. Splash Screen (`SplashActivity`)
Menampilkan logo dompet SakuKu, nama aplikasi, dan tagline **"Pencatat Keuangan Mandiri"** selama `650 ms` sebelum masuk ke `MainActivity`. Timer perpindahan dibatalkan jika pengguna menekan tombol Back atau keluar dari aplikasi di tengah splash screen.

### B. Beranda (`BerandaFragment`)
- Header menampilkan sapaan nama pengguna dari `SharedPreferences` (default `"Halo, Pengguna"`) dan ikon awan status koneksi ke server (hijau saat normal, merah disertai kartu error dan tombol **Coba Lagi** jika koneksi gagal).
- Kartu **Total Saldo** menampilkan saldo bersih, total pemasukan, dan total pengeluaran dari `get_ringkasan.php`.
- Kartu batas anggaran membaca key `"batas_pengeluaran"` dari `"SakuKuPreferences"`. Jika nilainya lebih dari `0`, persentase dihitung terhadap batas tersebut dengan judul **Batas Pengeluaran**; jika masih `0`, acuan otomatis memakai total pemasukan dengan judul **Pemasukan Terpakai**. Warna garis progres berubah sesuai pemakaian: hijau (`<= 80%`), kuning (`> 80%`), dan merah (`>= 100%`).
- Daftar **Transaksi Terbaru** menampilkan maksimal 5 transaksi terakhir dari `get_transaksi.php`, beserta tombol **Lihat Semua** untuk langsung berpindah ke tab Riwayat.

### C. Riwayat Transaksi (`RiwayatFragment`)
- `RadioGroup` di bagian atas menyaring daftar berdasarkan **Semua**, **Pengeluaran**, atau **Pemasukan** lewat parameter `tipe` ke `get_transaksi.php`.
- Daftar transaksi ditampilkan penuh dengan tambahan jarak bawah agar item terakhir tidak tertutup navigasi bawah, dan menampilkan pesan kosong bila data belum ada. Data ikut dimuat ulang setiap tab kembali aktif.

### D. Catat Transaksi (`CatatFragment`)
- Pilihan **Pengeluaran** menyediakan 6 kategori (`Makan & Minum`, `Transportasi`, `Tagihan`, `Belanja`, `Kesehatan`, `Lainnya`) dan kotak centang pengeluaran prioritas. Pilihan **Pemasukan** menyediakan 3 kategori (`Gaji`, `Bonus`, `Lainnya`) tanpa kotak centang prioritas.
- Kolom nominal memformat pemisah ribuan titik secara otomatis saat mengetik.
- Dropdown kantong (`Tunai`, `Bank BCA`, `GoPay`, `OVO`, `ShopeePay`) otomatis memilih kantong default dari tab Akun selama kolom judul dan nominal masih kosong.
- Setelah data dikirim ke `tambah_transaksi.php`, form di-reset lalu diarahkan ke tab Riwayat.

### E. Detail Transaksi (`DetailTransaksiActivity`)
- Menampilkan rincian satu transaksi yang diklik dari Beranda, Riwayat, atau daftar pengeluaran terbesar di Analisis (judul, nominal, kategori, kantong, waktu, catatan tambahan, dan status prioritas).
- Tombol **Bagikan Rincian** membuka menu share Android (`Intent.ACTION_SEND`) berisi ringkasan transaksi.
- Tombol **Hapus Catatan Ini** memunculkan dialog konfirmasi sebelum mengirim permintaan hapus ke `hapus_transaksi.php`.

### F. Analisis Keuangan (`AnalisisFragment`)
Mengambil data dari `get_ringkasan.php` dan `get_transaksi.php` untuk menampilkan 6 ringkasan dalam satu halaman gulir:
1. Ringkasan arus kas (`cardArusKas`): jumlah transaksi, total masuk, total keluar, arus kas bersih, dan rata-rata keluar per transaksi.
2. Pengeluaran per kategori (`cardKomposisi`): persentase dan nominal pada 6 kategori pengeluaran beserta progress bar.
3. Kebutuhan prioritas vs biasa (`cardPrioritas`): perbandingan total pengeluaran pokok dan biasa.
4. Pengeluaran per kantong (`cardKantong`): persentase dan nominal dari 5 metode pembayaran.
5. 3 pengeluaran terbesar (`cardTopPengeluaran`): tiga transaksi pengeluaran tertinggi yang bisa diklik langsung ke `DetailTransaksiActivity`.
6. Sumber pemasukan (`cardSumberMasuk`): persentase dan nominal kategori `Gaji`, `Bonus`, dan `Lainnya`.

### G. Akun & Pengaturan (`AkunFragment`)
- Kartu profil (`cardProfilUtama`) menampilkan logo SakuKu, nama pengguna, dan versi aplikasi `v1.0`. Ikon pensil mengubah teks nama menjadi kolom edit langsung di dalam kartu (bisa disimpan lewat tombol centang maupun tombol Enter).
- Kartu preferensi (`cardPreferensi`) dipakai untuk memilih **Kantong Utama Default** dan mengisi **Target Batas Pengeluaran** ke `SharedPreferences`. Tombol **Simpan Preferensi** hanya aktif jika nilainya berubah dari pengaturan terakhir yang tersimpan.
- Kartu tentang aplikasi (`cardTentang`) menampilkan ringkasan aplikasi, nama kelompok `txtTitle`, dan daftar anggota beserta NRP.

## 6. Desain Sistem (Warna, Komposisi, & Tipografi) Figma

Tampilan SakuKu memakai hijau tua (**Pine Green**) sebagai warna utama di atas latar abu-abu terang (**Canvas Stone**).

### A. Konsep Awal Design System (Foundations, Atoms, & Molecules)

Tiga desain di bawah adalah acuan awal sistem desain SakuKu sebelum diimplementasikan ke layout XML Android Studio. Pada versi aplikasi akhirnya, navigasi disesuaikan menjadi 5 tab (`Beranda`, `Riwayat`, tombol `+`, `Analisis`, dan `Akun`) memakai komponen Material XML.

<table>
  <tr>
    <td align="center" valign="top" width="33%">
      <img src="screenshots/Foundations.png" alt="01 Foundations SakuKu Design System" width="260" /><br />
      <b>01 / Foundations</b><br />
      <sub>Palet warna, skala tipografi, spacing, radius, dan elevasi</sub>
    </td>
    <td align="center" valign="top" width="33%">
      <img src="screenshots/Atoms.png" alt="02 Atoms Master Reusable Components" width="260" /><br />
      <b>02 / Atoms</b><br />
      <sub>Button, Input Field, Badge status, dan Wrapper ikon vektor</sub>
    </td>
    <td align="center" valign="top" width="33%">
      <img src="screenshots/Molecules%20%26%20Navigations.png" alt="03 Molecules and Navigations" width="260" /><br />
      <b>03 / Molecules &amp; Navigations</b><br />
      <sub>Bottom Nav, baris transaksi, budget card, form, modal, dan state data</sub>
    </td>
  </tr>
</table>

### B. Palet Warna (`res/values/colors.xml`)

| Kelompok | Token Warna | Kode Hex | Kegunaan |
| :--- | :--- | :---: | :--- |
| Brand | `pine_primary` | `#0E4D3B` | Latar kartu utama (Saldo, Arus Kas, Profil), `BottomNavigationView`, tombol aksi utama, border input aktif, dan warna ikon kategori. |
| Brand | `pine_deep` | `#0A382B` | Latar kotak logo profil, badge jumlah transaksi Analisis, tombol edit/batal nama, dan ikon `+` saat tab Catat aktif. |
| Brand | `pine_subtle` | `#E6F2EE` | Kotak ikon kategori, border dropdown popup, `colorPrimaryContainer`, dan teks sekunder di atas latar `#0E4D3B`. |
| Brand | `lime_accent` | `#B8F255` | Tombol `+` di tengah navigasi bawah, angka pemasukan di kartu hijau, kursor kolom edit nama, dan tombol simpan nama. |
| Navigasi | `nav_inactive_on_pine` | `#B8D6CA` | Warna ikon dan teks tab `BottomNavigationView` yang sedang tidak aktif. |
| Navigasi | `nav_plus_inactive` | `#4B7562` | Warna ikon `+` di tombol tengah saat tab Catat tidak aktif. |
| Surface | `canvas_stone` | `#F6F7F4` | Latar belakang utama setiap layar agar kartu putih (`#FFFFFF`) tetap terlihat batasnya. |
| Surface | `surface_white` | `#FFFFFF` | Latar kartu konten (`CardView`), kolom input, dropdown spinner, dan teks utama di atas warna `pine_primary`. |
| Surface | `surface_muted` | `#EEEFEA` | Garis pemisah tipis, track kosong progress bar, dan latar tombol `Simpan Preferensi` saat nonaktif. |
| Surface | `border_control` | `#849088` | Garis tepi kotak `Spinner` dan warna ikon empty state. |
| Tipografi | `text_primary` | `#111814` | Judul halaman, judul transaksi, angka utama di kartu putih, dan teks input aktif. |
| Tipografi | `text_secondary` | `#46524B` | Subjudul kartu, label form, dan deskripsi teks. |
| Tipografi | `text_muted` | `#5C6961` | Keterangan kecil, sub-detail transaksi, helper input, NRP, dan teks tombol `Simpan Preferensi` saat nonaktif. |
| Status | `income_green` | `#15803D` | Angka pemasukan (`+Rp ...`) di atas kartu terang. |
| Status | `expense_rose` | `#BE123C` | Angka pengeluaran (`-Rp ...`), banner error koneksi, tombol hapus, dan progress bar saat `>= 100%`. |
| Status | `expense_on_pine` | `#FFA69E` | Angka pengeluaran dan arus kas minus di atas kartu `#0E4D3B`. |
| Status | `budget_amber` | `#B45309` | Warna progress bar peringatan saat pemakaian `> 80%`. |
| Status | `amber_on_pine` | `#FCD34D` | Angka `Rata-rata Keluar` di kartu ringkasan arus kas (`#0E4D3B`). |

### C. Tata Letak, Ukuran Teks, & Ikon

Halaman memakai latar `canvas_stone` (`#F6F7F4`) dengan padding luar `16dp` sampai `20dp`. Kartu isi memakai `CardView` putih (`#FFFFFF`, radius `12dp`-`16dp`), sedangkan kartu utama tiap ringkasan (`cardSaldo`, `cardArusKas`, `cardProfilUtama`) memakai latar `pine_primary` (`#0E4D3B`, radius `16dp`) dengan teks terang.

Tema aplikasi memakai `Theme.Material3.Light.NoActionBar` dengan status bar `#0E4D3B`, dan kolom edit nama di kartu profil memakai overlay `ThemeOverlay.SakuKu.EditOnPine` supaya kursor berwarna `#B8F255`. Pada navigasi bawah, `BottomNavigationView` memakai sudut atas melengkung `20dp` dengan tombol `+` (`48dp x 48dp`) di tengah.

Ukuran teks dibagi bertahap: `32sp` Bold pada Splash Screen, `26sp`-`28sp` Bold untuk total saldo dan nominal detail, `20sp`-`22sp` Bold untuk judul halaman, `15sp`-`18sp` Bold untuk judul kartu dan nama profil, `13sp`-`14sp` untuk teks isi serta label form, lalu `11sp`-`12sp` untuk tanggal, keterangan input, dan badge.

Tombol aksi utama memakai tinggi `48dp`-`54dp`, kolom input dan `Spinner` memakai radius `8dp`, tombol Simpan Preferensi memakai `ColorStateList` (`btn_preferensi_bg.xml`, `btn_preferensi_text.xml`), dan progress bar memakai `LinearProgressIndicator` (`8dp`). Ikon kategori berukuran `24dp` berada di dalam kotak `44dp` berwarna `#E6F2EE`:
- `Makan & Minum`: `baseline_restaurant_24`
- `Transportasi`: `baseline_directions_car_24`
- `Tagihan`: `baseline_receipt_long_24`
- `Belanja`: `baseline_shopping_bag_24`
- `Kesehatan`: `baseline_medical_services_24`
- `Gaji`: `baseline_payments_24`
- `Bonus`: `baseline_card_giftcard_24`
- `Lainnya`: `baseline_category_24`

## 7. Backend Web Service & Database (`backend/`)

| Berkas | Method | Fungsi |
| :--- | :---: | :--- |
| `koneksi.php` | - | Koneksi MySQL (`localhost`, user `root`, database `sakuku_db`) dan pengaturan zona waktu `Asia/Jakarta`. |
| `get_ringkasan.php` | `GET` | Mengambil `total_transaksi`, `total_masuk`, `total_keluar`, dan `total_saldo`. |
| `get_transaksi.php` | `POST` | Mengambil daftar transaksi terbaru (`ORDER BY id DESC`) dengan filter `tipe` (`SEMUA`, `PENGELUARAN`, `PEMASUKAN`). |
| `tambah_transaksi.php` | `POST` | Menyimpan transaksi baru (`judul`, `nominal`, `tipe`, `kategori`, `kantong`, `tanggal`, `catatan`, `is_prioritas`) memakai *prepared statement*. |
| `hapus_transaksi.php` | `POST` | Menghapus transaksi berdasarkan `id` memakai *prepared statement*. |
| `sakuku_db.sql` | - | Membuat database `sakuku_db`, tabel `transaksi`, dan mengisi 5 data awal. |

### Skema Tabel `transaksi`
`id` (`INT AUTO_INCREMENT PRIMARY KEY`), `judul` (`VARCHAR(100)`), `nominal` (`DOUBLE`), `tipe` (`ENUM('PENGELUARAN','PEMASUKAN')`), `kategori` (`VARCHAR(50)`), `kantong` (`VARCHAR(50)`), `tanggal` (`VARCHAR(30)`), `catatan` (`TEXT NULL`), `is_prioritas` (`TINYINT(1)`), `created_at` (`TIMESTAMP`).