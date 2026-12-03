package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

import config.Koneksi;
import model.WasherItem;

public class WasherDAO {

    // =========================
    // MENGAMBIL DATA WASHER AKTIF
    // =========================
    public List<WasherItem> findActive() throws SQLException {
        List<WasherItem> list = new ArrayList<>();

        String sql = "SELECT id, nama, keahlian FROM washer WHERE aktif=1 ORDER BY nama";

        try (
            Connection c = Koneksi.getConnection();
            PreparedStatement ps = c.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {
            while (rs.next()) {
                list.add(
                    new WasherItem(
                        rs.getInt("id"),
                        rs.getString("nama"),
                        rs.getString("keahlian")
                    )
                );
            }
        }

        return list;
    }
}
