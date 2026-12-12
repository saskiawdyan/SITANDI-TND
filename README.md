# SITANDI-TND

## Sistem Tata Naskah Dinas

SITANDI-TND merupakan aplikasi berbasis web yang dikembangkan untuk mendukung penyajian informasi struktur organisasi instansi, pengelolaan pengguna, pemantauan penggunaan TNDE, serta pencatatan aktivitas pengguna. Aplikasi ini dibangun menggunakan Spring Boot dengan antarmuka berbasis AdminLTE 4.

## Fitur Utama

### 1. Login dan Hak Akses

- Menyediakan halaman login untuk pengguna masuk ke aplikasi SITANDI.
- Menerapkan pembagian hak akses berdasarkan role ADMIN dan USER.
- Mengarahkan pengguna ke dashboard setelah berhasil login.

### 2. Dashboard

- Menyesuaikan tampilan dashboard berdasarkan hak akses pengguna.
- Menampilkan kartu Total Instansi/OPD dan Total Pengguna khusus untuk ADMIN.
- Menyembunyikan kedua kartu tersebut dari pengguna dengan role USER.

### 3. Struktur Organisasi

- Menampilkan hierarki struktur organisasi dalam bentuk *tree view*.
- Menyajikan informasi wilayah, OPD, bidang, dan personel.
- Menyediakan pencarian dan penyaringan data struktur organisasi.

### 4. Kelola Pengguna

- Menampilkan daftar pengguna beserta nama, username, email, role, dan status akun.
- Menambahkan pengguna baru dengan status Aktif secara langsung.
- Menyediakan tindakan untuk menonaktifkan dan menghapus pengguna.
- Menyediakan fitur ekspor daftar pengguna ke format Excel dan PDF.

### 5. Penggunaan TNDE

Menyediakan fitur CRUD (*Create, Read, Update, Delete*) untuk mengelola data penggunaan TNDE setiap OPD.

- **Tambah Data:** memasukkan data penggunaan TNDE untuk OPD.
- **Lihat Data:** menampilkan jumlah surat masuk, surat keluar, disposisi, total penggunaan, periode, dan tanggal data.
- **Edit Data:** memperbarui data penggunaan TNDE untuk periode pelaporan terbaru.
- **Hapus Data:** menghapus data penggunaan TNDE.
- **Pencarian:** mencari data berdasarkan nama OPD.

Setiap OPD memiliki satu data penggunaan yang diperbarui sesuai periode pelaporan.

### 6. Activity Log

- Mencatat aktivitas pengguna di dalam aplikasi.
- Menampilkan riwayat login berhasil dan login gagal.
- Menampilkan waktu aktivitas, nama pengguna, jenis aksi, deskripsi aktivitas, dan alamat IP.
- Menyediakan filter berdasarkan rentang tanggal dan jenis aktivitas.
- Menyediakan fitur reset filter untuk menampilkan kembali seluruh riwayat aktivitas.

### 7. Ganti Password

- Menyediakan fitur untuk mengganti password akun pengguna.
- Meminta pengguna memasukkan password lama sebelum mengganti password.
- Menyediakan kolom password baru dan konfirmasi password baru.
- Menerapkan ketentuan minimal 8 karakter untuk password baru.

### 8. Antarmuka Aplikasi

- Menggunakan AdminLTE 4 sebagai dasar tampilan aplikasi.
- Menyediakan pilihan mode terang dan gelap.
- Menyesuaikan tampilan aplikasi untuk berbagai ukuran layar.
- Menyediakan navigasi sidebar untuk mengakses berbagai menu aplikasi.

## Teknologi yang Digunakan

- Java 21
- Spring Boot
- Apache Maven
- XAMPP
- AdminLTE 4
- HTML
- CSS
- JavaScript

## Prasyarat Lingkungan

Sebelum menjalankan aplikasi, pastikan perangkat telah memiliki:

- Java Development Kit (JDK) 21.
- Apache Maven.
- XAMPP.

## Konfigurasi dan Menjalankan Aplikasi (Development)

### 1. Clone Repository

```bash
git clone <URL_REPOSITORI>
```

Setelah proses clone selesai, buka folder repository hasil clone di Visual Studio Code.

### 2. Konfigurasi Database

Database dapat dibuat dan diimpor menggunakan phpMyAdmin melalui XAMPP.

**Langkah 1: Jalankan XAMPP**

- Buka aplikasi XAMPP Control Panel.
- Klik tombol **Start** pada bagian Apache.
- Klik tombol **Start** pada bagian MySQL.
- Pastikan keduanya berjalan.

**Langkah 2: Buka phpMyAdmin**

- Buka browser.
- Akses alamat berikut:

```text
http://localhost/phpmyadmin
```

**Langkah 3: Buat Database**

- Pada halaman phpMyAdmin, pilih menu **New** atau **Baru**.
- Masukkan nama database:

```text
sitandi
```

- Pilih collation `utf8mb4_unicode_ci` jika tersedia.
- Klik **Create** atau **Buat**.

**Langkah 4: Impor File SQL**

- Pilih database `sitandi` yang sudah dibuat pada panel sebelah kiri.
- Buka tab **Import** atau **Impor**.
- Klik **Choose File** atau **Pilih File**.
- Pilih file database berekstensi `.sql` yang disediakan dalam repository.
- Pastikan format file yang dipilih adalah SQL.
- Klik **Import** atau **Kirim** untuk memulai proses impor.
- Tunggu hingga muncul pemberitahuan bahwa proses impor berhasil.

**Langkah 5: Periksa Hasil Impor**

Pastikan tabel-tabel database telah muncul pada panel sebelah kiri setelah proses impor selesai.

Database `sitandi` sekarang siap digunakan oleh aplikasi.

### 3. Konfigurasi Environment Variable

Siapkan environment variable yang diperlukan, seperti:

- `JWT_SECRET`

Pastikan nilai konfigurasi telah disesuaikan dengan lingkungan pengembangan yang digunakan.

### 4. Menjalankan Aplikasi

Buka terminal pada direktori proyek, kemudian jalankan perintah berikut:
mvn spring-boot:run "-Dmaven.test.skip=true"


Perintah tersebut menjalankan aplikasi Spring Boot dengan melewati proses pengujian (*tests*).

### 5. Akses Aplikasi

Buka browser dan akses alamat berikut:
http://localhost:8080/

## Pengembangan Selanjutnya

### 1. Pengembangan Notifikasi
- Menambahkan sistem notifikasi untuk menyampaikan informasi terkait aktivitas penting dalam aplikasi.
- Memberikan pemberitahuan apabila terdapat perubahan atau pembaruan data penggunaan TNDE.

### 2. Optimalisasi Performa Aplikasi
- Meningkatkan responsivitas antarmuka aplikasi pada berbagai ukuran layar dan perangkat.
- Mengoptimalkan proses pencarian dan penyaringan data agar lebih cepat dan efisien.

### 3. Pengembangan Manajemen Periode Pelaporan
- Menyediakan pengelolaan periode pelaporan yang lebih fleksibel.
- Menampilkan riwayat data penggunaan TNDE berdasarkan periode pelaporan.
- Menyediakan fitur perbandingan data penggunaan TNDE antarperiode.

### 4. Optimalisasi Fitur Surat Masuk
- Mengevaluasi fungsionalitas fitur Surat Masuk yang telah tersedia.
- Memperbaiki dan menyempurnakan fungsi fitur agar dapat berjalan sesuai kebutuhan aplikasi.
- Mengoptimalkan proses pengelolaan dan pemantauan data surat masuk.
