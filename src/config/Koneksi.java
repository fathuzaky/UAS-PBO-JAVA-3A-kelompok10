package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class Koneksi {
    private static final String URL="jdbc:mysql://localhost:3306/carwash_db?useSSL=false&serverTimezone=Asia/Jakarta&allowPublicKeyRetrieval=true";
    private static final String USER="root";
    private static final String PASSWORD=""; // Sesuaikan dengan konfigurasi MySQL lokal.
    private Koneksi(){}
    public static Connection getConnection() throws SQLException {
        try { Class.forName("com.mysql.cj.jdbc.Driver"); }
        catch(ClassNotFoundException ex){ throw new SQLException("MySQL Connector/J tidak ditemukan. Periksa folder lib dan classpath.",ex); }
        return DriverManager.getConnection(URL,USER,PASSWORD);
    }
}
