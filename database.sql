CREATE DATABASE IF NOT EXISTS carwash_db;
USE carwash_db;

CREATE TABLE IF NOT EXISTS washer (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nama VARCHAR(100) NOT NULL,
    keahlian VARCHAR(60) NOT NULL,
    aktif BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS pelanggan (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nama VARCHAR(100) NOT NULL,
    nomor_polisi VARCHAR(20) NOT NULL,
    layanan ENUM('Cuci Reguler','Cuci Hydraulic','Nano Coating') NOT NULL,
    material ENUM('Standar','Premium') NOT NULL DEFAULT 'Standar',
    washer_id INT NOT NULL,
    estimasi_menit INT NOT NULL,
    status ENUM('MENUNGGU','DIPROSES','SELESAI') NOT NULL DEFAULT 'MENUNGGU',
    tanggal_daftar TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    metode_pembayaran VARCHAR(40) NULL DEFAULT NULL,
    jumlah_bayar DECIMAL(12,2) NOT NULL DEFAULT 0,
    CONSTRAINT fk_pelanggan_washer FOREIGN KEY (washer_id) REFERENCES washer(id)
);

INSERT INTO washer (nama, keahlian)
SELECT 'Andi Saputra','Cuci Reguler & Hydraulic' WHERE NOT EXISTS (SELECT 1 FROM washer WHERE nama='Andi Saputra');
INSERT INTO washer (nama, keahlian)
SELECT 'Bima Pratama','Cuci Reguler & Nano Coating' WHERE NOT EXISTS (SELECT 1 FROM washer WHERE nama='Bima Pratama');
INSERT INTO washer (nama, keahlian)
SELECT 'Dedi Firmansyah','Hydraulic & Nano Coating' WHERE NOT EXISTS (SELECT 1 FROM washer WHERE nama='Dedi Firmansyah');
