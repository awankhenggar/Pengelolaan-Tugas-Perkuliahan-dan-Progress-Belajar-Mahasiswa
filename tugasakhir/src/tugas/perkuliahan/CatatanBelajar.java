/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tugas.perkuliahan;
import java.sql.Date;
/**
 *
 * @author Administrator
 */
public class CatatanBelajar extends BaseEntity{
    private int id;
    private int idMk;
    private Date tanggal;
    private String isiCatatan;
    private String topik;
    private String namaMk;
    
    public CatatanBelajar() {}
    
    @Override
    public String getInfo() {
        return "Topik: " + topik;
    }

    
    public CatatanBelajar(int id, int idMk, Date tanggal, String isiCatatan, String topik) {
        this.id = id;
        this.idMk = idMk;
        this.tanggal = tanggal;
        this.isiCatatan = isiCatatan;
        this.topik = topik;
    }
    
    // Getter dan Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public int getIdMk() { return idMk; }
    public void setIdMk(int idMk) { this.idMk = idMk; }
    
    public Date getTanggal() { return tanggal; }
    public void setTanggal(Date tanggal) { this.tanggal = tanggal; }
    
    public String getIsiCatatan() { return isiCatatan; }
    public void setIsiCatatan(String isiCatatan) { this.isiCatatan = isiCatatan; }
    
    public String getTopik() { return topik; }
    public void setTopik(String topik) { this.topik = topik; }
    
    public String getNamaMk() { return namaMk; }
    public void setNamaMk(String namaMk) { this.namaMk = namaMk; }
}
