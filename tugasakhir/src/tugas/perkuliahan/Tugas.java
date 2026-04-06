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
public class Tugas extends BaseEntity{
    private int id;
    private int idMk;
    private String judul;
    private String deskripsi;
    private Date deadline;
    private String status;
    private int progress;
    private String namaMk;
    
    public Tugas() {}
    
    @Override
    public String getInfo() {
        return "Judul: " + judul + " - " + status;
    }

    
    public Tugas(int id, int idMk, String judul, String deskripsi, 
                 Date deadline, String status, int progress) {
        this.id = id;
        this.idMk = idMk;
        this.judul = judul;
        this.deskripsi = deskripsi;
        this.deadline = deadline;
        this.status = status;
        this.progress = progress;
    }
    
    // Getter dan Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public int getIdMk() { return idMk; }
    public void setIdMk(int idMk) { this.idMk = idMk; }
    
    public String getJudul() { return judul; }
    public void setJudul(String judul) { this.judul = judul; }
    
    public String getDeskripsi() { return deskripsi; }
    public void setDeskripsi(String deskripsi) { this.deskripsi = deskripsi; }
    
    public Date getDeadline() { return deadline; }
    public void setDeadline(Date deadline) { this.deadline = deadline; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public int getProgress() { return progress; }
    public void setProgress(int progress) { this.progress = progress; }
    
    public String getNamaMk() { return namaMk; }
    public void setNamaMk(String namaMk) { this.namaMk = namaMk; }
}
