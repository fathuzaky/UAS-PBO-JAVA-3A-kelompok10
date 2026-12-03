## AquaShine — Sistem Manajemen Car Wash & Auto Detailing


## Identitas Kelompok 10

1. Fathu Zaky Nugraha (2510631250061)
2. Lutfi Radithia Firmansyah (2510631250067)


---

## Deskripsi Singkat Aplikasi

AquaShine adalah aplikasi manajemen operasional 
Car Wash & Auto Detailing yang dirancang untuk 
mempermudah pencatatan antrean kendaraan, 
penugasan teknisi (*washer*), perhitungan estimasi
waktu dan biaya layanan secara otomatis, 
hingga proses pembayaran dan pencetakan struk transaksi.

## Fitur Utama:

* Dashboard Operasional
* Registrasi & Manajemen Antrean (CRUD)
* Alur Antrean FIFO (First-In, First-Out)
* Sistem Pembayaran Multi-Metode
* Riwayat Layanan & Cetak Struk

---

## Kebutuhan Sistem (System Requirements)

* Java Development Kit (JDK 17 atau versi lebih baru)
* Database Management System (dapat menggunakan XAMPP / Laragon, dll).
* Driver Basis Data:MySQL Connector/J** 
* IDE (Opsional untuk Pengembangan)
  * Visual Studio Code 
  * IntelliJ IDEA
  * NetBeans

---

## Cara Menjalankan Program

1. Nyalakan layanan MySQL melalui XAMPP, Laragon.
2. Buka phpMyAdmin atau klien MySQL,kemudian impor atau jalankan skrip
   database.database.sql untuk membuat database carwash_db, tabel washer,
   tabel pelanggan, beserta data awal (dummy data) terkini.
3. Sesuaikan konfigurasi URL, USER, dan PASSWORD pada file src/config/Koneksi.java
   apabila kredensial MySQL lokal anda berbeda dari pengaturan bawaan
   (USER = "root" , PASSWORD = "").
