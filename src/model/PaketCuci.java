package model;

import java.sql.Timestamp;

// ABSTRACTION
public abstract class PaketCuci {

    // =========================
    // ATRIBUT ENCAPSULATION
    // =========================

    private int id;

    private final String namaPelanggan;
    private final String nomorPolisi;
    private final String tipeMaterial;
    private final int washerId;

    private String namaWasher;
    private String status;

    private Timestamp tanggalDaftar;

    private String metodePembayaran = "-";
    private double jumlahBayar;


    // =========================
    // CONSTRUCTOR
    // =========================

    protected PaketCuci(
        String nama,
        String plat,
        String material,
        int washerId,
        String status
    ) {

        this.namaPelanggan = nama;
        this.nomorPolisi = plat;
        this.tipeMaterial = material;
        this.washerId = washerId;
        this.status = status;
    }


    // =========================
    // GETTER & SETTER ENCAPSULATION
    // =========================

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


    // =========================
    // GETTER DATA PELANGGAN
    // =========================

    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    public String getNomorPolisi() {
        return nomorPolisi;
    }


    // =========================
    // GETTER DATA LAYANAN
    // =========================

    public String getTipeMaterial() {
        return tipeMaterial;
    }

    public int getWasherId() {
        return washerId;
    }


    // =========================
    // GETTER & SETTER WASHER
    // =========================

    public String getNamaWasher() {
        return namaWasher;
    }

    public void setNamaWasher(String v) {
        namaWasher = v;
    }


    // =========================
    // GETTER & SETTER STATUS
    // =========================

    public String getStatus() {
        return status;
    }

    public void setStatus(String v) {
        status = v;
    }


    // =========================
    // GETTER & SETTER TANGGAL
    // =========================

    public Timestamp getTanggalDaftar() {
        return tanggalDaftar;
    }

    public void setTanggalDaftar(Timestamp v) {
        tanggalDaftar = v;
    }


    // =========================
    // GETTER & SETTER PEMBAYARAN
    // =========================

    public String getMetodePembayaran() {
        return metodePembayaran;
    }

    public void setMetodePembayaran(String v) {
        metodePembayaran = v;
    }

    public double getJumlahBayar() {
        return jumlahBayar;
    }

    public void setJumlahBayar(double v) {
        jumlahBayar = v;
    }


    // =========================
    // ABSTRACT METHODS
    // =========================

    public abstract String getNamaLayanan();

    public abstract int hitungEstimasiMenit();

    public abstract double hitungEstimasiBiaya();

    public abstract String getDetailMaterial();
}
