package model;

public class WasherItem {

    // =========================
    // ATRIBUT
    // =========================
    private final int id;
    private final String nama;
    private final String keahlian;

    // =========================
    // CONSTRUCTOR
    // =========================
    public WasherItem(int id, String nama, String keahlian) {
        this.id = id;
        this.nama = nama;
        this.keahlian = keahlian;
    }

    // =========================
    // GETTER
    // =========================
    public int getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public String getKeahlian() {
        return keahlian;
    }

    // =========================
    // TO STRING
    // =========================
    @Override
    public String toString() {
        return nama + " - " + keahlian;
    }
}
