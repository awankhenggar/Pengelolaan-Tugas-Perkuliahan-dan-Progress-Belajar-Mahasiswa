/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tugas.perkuliahan;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
/**
 *
 * @author Administrator
 */
public class CatatanBelajarDAO {
    private Connection conn;
    
    public CatatanBelajarDAO() {
        this.conn = KoneksiDB.getConnection();
    }
    
    // Create
    public boolean insert(CatatanBelajar catatan) {
        String sql = "INSERT INTO catatan (id_mk, tanggal, isi_catatan, topik) VALUES (?, ?, ?, ?)";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, catatan.getIdMk());
            pst.setDate(2, catatan.getTanggal());
            pst.setString(3, catatan.getIsiCatatan());
            pst.setString(4, catatan.getTopik());
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error insert catatan: " + e.getMessage());
            return false;
        }
    }
    
    // Read All
    public List<CatatanBelajar> getAll() {
        List<CatatanBelajar> list = new ArrayList<>();
        String sql = "SELECT c.*, m.nama_mk FROM catatan c " +
                     "JOIN matakuliah m ON c.id_mk = m.id_mk " +
                     "ORDER BY c.tanggal DESC";
        
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                CatatanBelajar catatan = new CatatanBelajar();
                catatan.setId(rs.getInt("id_catatan"));
                catatan.setIdMk(rs.getInt("id_mk"));
                catatan.setTanggal(rs.getDate("tanggal"));
                catatan.setIsiCatatan(rs.getString("isi_catatan"));
                catatan.setTopik(rs.getString("topik"));
                catatan.setNamaMk(rs.getString("nama_mk"));
                list.add(catatan);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error get catatan: " + e.getMessage());
        }
        return list;
    }
    
    // Get by mata kuliah
    public List<CatatanBelajar> getByMatakuliah(int idMk) {
        List<CatatanBelajar> list = new ArrayList<>();
        String sql = "SELECT c.*, m.nama_mk FROM catatan c " +
                     "JOIN matakuliah m ON c.id_mk = m.id_mk " +
                     "WHERE c.id_mk = ? ORDER BY c.tanggal DESC";
        
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, idMk);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                CatatanBelajar catatan = new CatatanBelajar();
                catatan.setId(rs.getInt("id_catatan"));
                catatan.setIdMk(rs.getInt("id_mk"));
                catatan.setTanggal(rs.getDate("tanggal"));
                catatan.setIsiCatatan(rs.getString("isi_catatan"));
                catatan.setTopik(rs.getString("topik"));
                catatan.setNamaMk(rs.getString("nama_mk"));
                list.add(catatan);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error get catatan by mk: " + e.getMessage());
        }
        return list;
    }
    
    // Update
    public boolean update(CatatanBelajar catatan) {
        String sql = "UPDATE catatan SET id_mk=?, tanggal=?, isi_catatan=?, topik=? WHERE id_catatan=?";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, catatan.getIdMk());
            pst.setDate(2, catatan.getTanggal());
            pst.setString(3, catatan.getIsiCatatan());
            pst.setString(4, catatan.getTopik());
            pst.setInt(5, catatan.getId());
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error update catatan: " + e.getMessage());
            return false;
        }
    }
    
    // Delete
    public boolean delete(int id) {
        String sql = "DELETE FROM catatan WHERE id_catatan=?";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, id);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error delete catatan: " + e.getMessage());
            return false;
        }
    }
}
