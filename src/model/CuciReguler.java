package model;

//INHERITANCE
public class CuciReguler extends PaketCuci {

    // =========================
    // CONSTRUCTOR
    // =========================

    public CuciReguler(
        String nama,
        String plat,
        String material,
        int washerId,
        String status
    ) {

        super(
            nama,
            plat,
            material,
            washerId,
            status
        );
    }


    // =========================
    // NAMA LAYANAN POLYMORPHISM
    // =========================

    @Override
    public String getNamaLayanan() {
        return "Cuci Reguler";
    }


    // =========================
    // ESTIMASI PENGERJAAN
    // =========================

    @Override
    public int hitungEstimasiMenit() {

        return "Premium".equals(getTipeMaterial())
            ? 40
            : 30;
    }


    // =========================
    // ESTIMASI BIAYA
    // =========================

    @Override
    public double hitungEstimasiBiaya() {

        return "Premium".equals(getTipeMaterial())
            ? 65000
            : 50000;
    }


    // =========================
    // DETAIL MATERIAL
    // =========================

    @Override
    public String getDetailMaterial() {

        return "Premium".equals(getTipeMaterial())
            ? "Sampo Snow pH Netral, Silicone Semir Ban, Interior Cleaner"
            : "Sampo Cuci Standar, Semir Ban Reguler";
    }
}
