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
public class MatakuliahDAO {
    private Connection conn;
    
    public MatakuliahDAO() {
        this.conn = KoneksiDB.getConnection();
    }
    
    // Create
    public boolean insert(Matakuliah mk) {
        String sql = "INSERT INTO matakuliah (nama_mk, dosen, semester) VALUES (?, ?, ?)";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, mk.getNama());
            pst.setString(2, mk.getDosen());
            pst.setInt(3, mk.getSemester());
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error insert matakuliah: " + e.getMessage());
            return false;
        }
    }
    
    // Read All
    public List<Matakuliah> getAll() {
        List<Matakuliah> list = new ArrayList<>();
        String sql = "SELECT * FROM matakuliah ORDER BY nama_mk";
        
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Matakuliah mk = new Matakuliah();
                mk.setId(rs.getInt("id_mk"));
                mk.setNama(rs.getString("nama_mk"));
                mk.setDosen(rs.getString("dosen"));
                mk.setSemester(rs.getInt("semester"));
                list.add(mk);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error get matakuliah: " + e.getMessage());
        }
        return list;
    }
    
    // Update
    public boolean update(Matakuliah mk) {
        String sql = "UPDATE matakuliah SET nama_mk=?, dosen=?, semester=? WHERE id_mk=?";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, mk.getNama());
            pst.setString(2, mk.getDosen());
            pst.setInt(3, mk.getSemester());
            pst.setInt(4, mk.getId());
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error update matakuliah: " + e.getMessage());
            return false;
        }
    }
    
    // Delete
    public boolean delete(int id) {
        String sql = "DELETE FROM matakuliah WHERE id_mk=?";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, id);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error delete matakuliah: " + e.getMessage());
            return false;
        }
    }
}
