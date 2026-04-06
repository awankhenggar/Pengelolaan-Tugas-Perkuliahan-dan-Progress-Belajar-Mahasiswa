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
public class TugasDAO {
    private Connection conn;
    
    public TugasDAO() {
        this.conn = KoneksiDB.getConnection();
    }
    
    // Create
    public boolean insert(Tugas tugas) {
        String sql = "INSERT INTO tugas (id_mk, judul, deskripsi, deadline, status, progress) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, tugas.getIdMk());
            pst.setString(2, tugas.getJudul());
            pst.setString(3, tugas.getDeskripsi());
            pst.setDate(4, tugas.getDeadline());
            pst.setString(5, tugas.getStatus());
            pst.setInt(6, tugas.getProgress());
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error insert tugas: " + e.getMessage());
            return false;
        }
    }
    
    // Read All dengan join matakuliah
    public List<Tugas> getAll() {
        List<Tugas> list = new ArrayList<>();
        String sql = "SELECT t.*, m.nama_mk FROM tugas t " +
                     "JOIN matakuliah m ON t.id_mk = m.id_mk " +
                     "ORDER BY t.deadline ASC";
        
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Tugas tugas = new Tugas();
                tugas.setId(rs.getInt("id_tugas"));
                tugas.setIdMk(rs.getInt("id_mk"));
                tugas.setJudul(rs.getString("judul"));
                tugas.setDeskripsi(rs.getString("deskripsi"));
                tugas.setDeadline(rs.getDate("deadline"));
                tugas.setStatus(rs.getString("status"));
                tugas.setProgress(rs.getInt("progress"));
                tugas.setNamaMk(rs.getString("nama_mk"));
                list.add(tugas);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error get tugas: " + e.getMessage());
        }
        return list;
    }
    
    // Get tugas by status
    public List<Tugas> getByStatus(String status) {
        List<Tugas> list = new ArrayList<>();
        String sql = "SELECT t.*, m.nama_mk FROM tugas t " +
                     "JOIN matakuliah m ON t.id_mk = m.id_mk " +
                     "WHERE t.status = ? ORDER BY t.deadline ASC";
        
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, status);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                Tugas tugas = new Tugas();
                tugas.setId(rs.getInt("id_tugas"));
                tugas.setIdMk(rs.getInt("id_mk"));
                tugas.setJudul(rs.getString("judul"));
                tugas.setDeskripsi(rs.getString("deskripsi"));
                tugas.setDeadline(rs.getDate("deadline"));
                tugas.setStatus(rs.getString("status"));
                tugas.setProgress(rs.getInt("progress"));
                tugas.setNamaMk(rs.getString("nama_mk"));
                list.add(tugas);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error get tugas by status: " + e.getMessage());
        }
        return list;
    }
    
    // Update
    public boolean update(Tugas tugas) {
        String sql = "UPDATE tugas SET id_mk=?, judul=?, deskripsi=?, deadline=?, status=?, progress=? WHERE id_tugas=?";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, tugas.getIdMk());
            pst.setString(2, tugas.getJudul());
            pst.setString(3, tugas.getDeskripsi());
            pst.setDate(4, tugas.getDeadline());
            pst.setString(5, tugas.getStatus());
            pst.setInt(6, tugas.getProgress());
            pst.setInt(7, tugas.getId());
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error update tugas: " + e.getMessage());
            return false;
        }
    }
    
    // Delete
    public boolean delete(int id) {
        String sql = "DELETE FROM tugas WHERE id_tugas=?";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, id);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error delete tugas: " + e.getMessage());
            return false;
        }
    }
    
    // Get tugas nearing deadline (reminder)
    public List<Tugas> getTugasNearingDeadline(int days) {
        List<Tugas> list = new ArrayList<>();
        String sql = "SELECT t.*, m.nama_mk FROM tugas t " +
                     "JOIN matakuliah m ON t.id_mk = m.id_mk " +
                     "WHERE t.status != 'Selesai' AND DATEDIFF(t.deadline, CURDATE()) <= ? " +
                     "AND DATEDIFF(t.deadline, CURDATE()) >= 0 " +
                     "ORDER BY t.deadline ASC";
        
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, days);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                Tugas tugas = new Tugas();
                tugas.setId(rs.getInt("id_tugas"));
                tugas.setIdMk(rs.getInt("id_mk"));
                tugas.setJudul(rs.getString("judul"));
                tugas.setDeskripsi(rs.getString("deskripsi"));
                tugas.setDeadline(rs.getDate("deadline"));
                tugas.setStatus(rs.getString("status"));
                tugas.setProgress(rs.getInt("progress"));
                tugas.setNamaMk(rs.getString("nama_mk"));
                list.add(tugas);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error get tugas nearing deadline: " + e.getMessage());
        }
        return list;
    }
}
