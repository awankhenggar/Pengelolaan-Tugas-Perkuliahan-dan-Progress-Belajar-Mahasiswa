/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tugas.perkuliahan;

/**
 *
 * @author Administrator
 */
public class Matakuliah extends BaseEntity{
    private int id;
    private String nama;
    private String dosen;
    private int semester;
    
    public Matakuliah() {}
    
    @Override
    public String getInfo() {
        return nama + " - " + dosen;
    }

    
    public Matakuliah(int id, String nama, String dosen, int semester) {
        this.id = id;
        this.nama = nama;
        this.dosen = dosen;
        this.semester = semester;
    }
    
    // Getter dan Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    
    public String getDosen() { return dosen; }
    public void setDosen(String dosen) { this.dosen = dosen; }
    
    public int getSemester() { return semester; }
    public void setSemester(int semester) { this.semester = semester; }
    
    @Override
    public String toString() {
        return nama + " (" + dosen + ")";
    }
}
