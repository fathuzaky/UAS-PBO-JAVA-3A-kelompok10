package model;

//INHERITANCE
public class NanoCoating extends PaketCuci {

    // =========================
    // CONSTRUCTOR
    // =========================

    public NanoCoating(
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
        return "Nano Coating";
    }


    // =========================
    // ESTIMASI PENGERJAAN
    // =========================

    @Override
    public int hitungEstimasiMenit() {

        return "Premium".equals(getTipeMaterial())
            ? 210
            : 180;
    }


    // =========================
    // ESTIMASI BIAYA
    // =========================

    @Override
    public double hitungEstimasiBiaya() {

        return "Premium".equals(getTipeMaterial())
            ? 950000
            : 750000;
    }


    // =========================
    // DETAIL MATERIAL
    // =========================

    @Override
    public String getDetailMaterial() {

        return "Premium".equals(getTipeMaterial())
            ? "Graphene Ceramic 10H, Clay Bar, 3-Step Compound & Polish, Suede Microfiber"
            : "Ceramic Coating 9H, Clay Bar, 1-Step Polish, Microfiber";
    }
}
