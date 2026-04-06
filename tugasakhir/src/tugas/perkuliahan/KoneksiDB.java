package tugas.perkuliahan;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class KoneksiDB {
    private static Connection koneksi;
    
    public static Connection getConnection() {
        if (koneksi == null) {
            try {
                String url = "jdbc:mysql://localhost:3306/tugas_perkuliahan";
                String user = "root";
                String password = "";
                
                Class.forName("com.mysql.cj.jdbc.Driver");
                koneksi = DriverManager.getConnection(url, user, password);
                System.out.println("Koneksi database berhasil!");
                
            } catch (ClassNotFoundException e) {
                JOptionPane.showMessageDialog(null, "Driver JDBC tidak ditemukan!\n" + e.getMessage(), 
                    "Error Koneksi", JOptionPane.ERROR_MESSAGE);
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "Koneksi database gagal!\n" + e.getMessage(), 
                    "Error Koneksi", JOptionPane.ERROR_MESSAGE);
            }
        }
        return koneksi;
    }
    
    public static void closeConnection() {
        if (koneksi != null) {
            try {
                koneksi.close();
                koneksi = null;
            } catch (SQLException e) {
                System.out.println("Error menutup koneksi: " + e.getMessage());
            }
        }
    }
}