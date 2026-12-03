package model;

//INHERITANCE
public class CuciHydraulic extends PaketCuci {

    // =========================
    // CONSTRUCTOR
    // =========================

    public CuciHydraulic(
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
        return "Cuci Hydraulic";
    }


    // =========================
    // ESTIMASI PENGERJAAN
    // =========================

    @Override
    public int hitungEstimasiMenit() {

        return "Premium".equals(getTipeMaterial())
            ? 55
            : 45;
    }


    // =========================
    // ESTIMASI BIAYA
    // =========================

    @Override
    public double hitungEstimasiBiaya() {

        return "Premium".equals(getTipeMaterial())
            ? 105000
            : 85000;
    }


    // =========================
    // DETAIL MATERIAL
    // =========================

    @Override
    public String getDetailMaterial() {

        return "Premium".equals(getTipeMaterial())
            ? "Degreaser Kolong Heavy-Duty, Snow Foam, Carnauba Liquid Wax"
            : "Degreaser Kolong Standar, Sampo Snow Wash, Semir Ban";
    }
}
