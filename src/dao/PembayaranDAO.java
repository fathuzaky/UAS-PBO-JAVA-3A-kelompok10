package dao;

import java.sql.*;

import config.Koneksi;
import model.PaketCuci;

public class PembayaranDAO {

    // =========================
    // SIMPAN TRANSAKSI PEMBAYARAN
    // =========================

    public void simpan(
        PaketCuci paket,
        String metode,
        double jumlahBayar
    ) throws SQLException {

        String sql =
            "UPDATE pelanggan SET " +
            "status='SELESAI', " +
            "metode_pembayaran=?, " +
            "jumlah_bayar=? " +
            "WHERE id=? AND status='DIPROSES'";


        // =========================
        // UPDATE DATABASE
        // =========================

        try (
            Connection c = Koneksi.getConnection();
            PreparedStatement ps = c.prepareStatement(sql)
        ) {

            ps.setString(1, metode);
            ps.setDouble(2, jumlahBayar);
            ps.setInt(3, paket.getId());

            if (ps.executeUpdate() == 0) {

                throw new SQLException(
                    "Data tidak ditemukan atau status kendaraan bukan DIPROSES."
                );
            }
        }


        // =========================
        // UPDATE OBJECT PAKET CUCI
        // =========================

        paket.setMetodePembayaran(metode);
        paket.setJumlahBayar(jumlahBayar);
        paket.setStatus("SELESAI");
    }
}
