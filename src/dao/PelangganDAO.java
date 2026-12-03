package dao;


import java.sql.*;
import java.util.*;

import config.Koneksi;
import model.CuciHydraulic;
import model.CuciReguler;
import model.NanoCoating;
import model.PaketCuci;

public class PelangganDAO {

    // =========================
    // INSERT DATA PELANGGAN
    // =========================

    public void insert(PaketCuci p) throws SQLException {

        String sql =
            "INSERT INTO pelanggan " +
            "(nama, nomor_polisi, layanan, material, washer_id, " +
            "estimasi_menit, status) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (
            Connection c = Koneksi.getConnection();
            PreparedStatement ps = c.prepareStatement(sql)
        ) {

            ps.setString(1, p.getNamaPelanggan());
            ps.setString(2, p.getNomorPolisi());
            ps.setString(3, p.getNamaLayanan());
            ps.setString(4, p.getTipeMaterial());
            ps.setInt(5, p.getWasherId());
            ps.setInt(6, p.hitungEstimasiMenit());
            ps.setString(7, p.getStatus());

            ps.executeUpdate();
        }
    }


    // =========================
    // UPDATE DATA PELANGGAN
    // =========================

    public void update(int id, PaketCuci p) throws SQLException {

        String sql =
            "UPDATE pelanggan SET " +
            "nama=?, nomor_polisi=?, layanan=?, material=?, " +
            "washer_id=?, estimasi_menit=?, status=? " +
            "WHERE id=?";

        try (
            Connection c = Koneksi.getConnection();
            PreparedStatement ps = c.prepareStatement(sql)
        ) {

            ps.setString(1, p.getNamaPelanggan());
            ps.setString(2, p.getNomorPolisi());
            ps.setString(3, p.getNamaLayanan());
            ps.setString(4, p.getTipeMaterial());
            ps.setInt(5, p.getWasherId());
            ps.setInt(6, p.hitungEstimasiMenit());
            ps.setString(7, p.getStatus());
            ps.setInt(8, id);

            ps.executeUpdate();
        }
    }


    // =========================
    // DELETE DATA PELANGGAN
    // =========================

    public void delete(int id) throws SQLException {

        String sql = "DELETE FROM pelanggan WHERE id=?";

        try (
            Connection c = Koneksi.getConnection();
            PreparedStatement ps = c.prepareStatement(sql)
        ) {

            ps.setInt(1, id);

            ps.executeUpdate();
        }
    }


    // =========================
    // UPDATE STATUS PELANGGAN
    // =========================

    public void updateStatus(int id, String status)
        throws SQLException {

        String sql =
            "UPDATE pelanggan SET status=? WHERE id=?";

        try (
            Connection c = Koneksi.getConnection();
            PreparedStatement ps = c.prepareStatement(sql)
        ) {

            ps.setString(1, status);
            ps.setInt(2, id);

            ps.executeUpdate();
        }
    }


    // =========================
    // FIND ACTIVE QUEUE
    // =========================

    public List<PaketCuci> findActive() throws SQLException {

        return find(
            "WHERE p.status IN ('MENUNGGU','DIPROSES')",
            null,
            "ORDER BY p.id ASC"
        );
    }


    // =========================
    // FIND SERVICE HISTORY
    // =========================

    public List<PaketCuci> findHistory(String keyword)
        throws SQLException {

        return find(
            "WHERE p.nama LIKE ? OR p.nomor_polisi LIKE ?",
            keyword,
            "ORDER BY p.id DESC"
        );
    }


    // =========================
    // GENERAL FIND METHOD
    // =========================

    private List<PaketCuci> find(
        String where,
        String keyword,
        String order
    ) throws SQLException {

        List<PaketCuci> out = new ArrayList<>();

        String sql =
            "SELECT p.id, p.nama, p.nomor_polisi, p.layanan, " +
            "p.material, p.washer_id, w.nama AS washer, p.status, " +
            "p.tanggal_daftar, p.metode_pembayaran, p.jumlah_bayar " +
            "FROM pelanggan p " +
            "JOIN washer w ON p.washer_id=w.id " +
            where + " " + order;


        try (
            Connection c = Koneksi.getConnection();
            PreparedStatement ps = c.prepareStatement(sql)
        ) {

            if (keyword != null) {

                ps.setString(1, "%" + keyword + "%");
                ps.setString(2, "%" + keyword + "%");
            }


            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    PaketCuci p = create(
                        rs.getString("layanan"),
                        rs.getString("nama"),
                        rs.getString("nomor_polisi"),
                        rs.getString("material"),
                        rs.getInt("washer_id"),
                        rs.getString("status")
                    );

                    p.setId(rs.getInt("id"));
                    p.setNamaWasher(rs.getString("washer"));

                    p.setTanggalDaftar(
                        rs.getTimestamp("tanggal_daftar")
                    );

                    p.setMetodePembayaran(
                        rs.getString("metode_pembayaran")
                    );

                    p.setJumlahBayar(
                        rs.getDouble("jumlah_bayar")
                    );

                    out.add(p);
                }
            }
        }

        return out;
    }


    // =========================
    // DASHBOARD STATISTICS
    // =========================

    public Map<String, Integer> getStats()
        throws SQLException {

        Map<String, Integer> m = new HashMap<>();

        String sql =
            "SELECT " +
            "COALESCE(SUM(status='MENUNGGU'),0) menunggu, " +
            "COALESCE(SUM(status='DIPROSES'),0) diproses, " +
            "COALESCE(SUM(status='SELESAI'),0) selesai " +
            "FROM pelanggan";


        try (
            Connection c = Koneksi.getConnection();
            PreparedStatement ps = c.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {

            if (rs.next()) {

                m.put(
                    "menunggu",
                    rs.getInt("menunggu")
                );

                m.put(
                    "diproses",
                    rs.getInt("diproses")
                );

                m.put(
                    "selesai",
                    rs.getInt("selesai")
                );
            }
        }

        return m;
    }


    // =========================
    // FIND CUSTOMER BY ID
    // =========================

    public PaketCuci findById(int id) throws SQLException {

        String sql =
            "SELECT p.id, p.nama, p.nomor_polisi, p.layanan, " +
            "p.material, p.washer_id, w.nama AS washer, p.status, " +
            "p.tanggal_daftar, p.metode_pembayaran, p.jumlah_bayar " +
            "FROM pelanggan p " +
            "JOIN washer w ON p.washer_id=w.id " +
            "WHERE p.id=?";


        try (
            Connection c = Koneksi.getConnection();
            PreparedStatement ps = c.prepareStatement(sql)
        ) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    PaketCuci p = create(
                        rs.getString("layanan"),
                        rs.getString("nama"),
                        rs.getString("nomor_polisi"),
                        rs.getString("material"),
                        rs.getInt("washer_id"),
                        rs.getString("status")
                    );

                    p.setId(id);
                    p.setNamaWasher(rs.getString("washer"));

                    p.setTanggalDaftar(
                        rs.getTimestamp("tanggal_daftar")
                    );

                    p.setMetodePembayaran(
                        rs.getString("metode_pembayaran")
                    );

                    p.setJumlahBayar(
                        rs.getDouble("jumlah_bayar")
                    );

                    return p;
                }
            }
        }

        return null;
    }


    // =========================
    // FACTORY METHOD
    // =========================

    public static PaketCuci create(
        String service,
        String nama,
        String plat,
        String material,
        int washerId,
        String status
    ) {

        if ("Cuci Hydraulic".equals(service)) {

            return new CuciHydraulic(
                nama,
                plat,
                material,
                washerId,
                status
            );
        }

        if ("Nano Coating".equals(service)) {

            return new NanoCoating(
                nama,
                plat,
                material,
                washerId,
                status
            );
        }

        return new CuciReguler(
            nama,
            plat,
            material,
            washerId,
            status
        );
    }
}
