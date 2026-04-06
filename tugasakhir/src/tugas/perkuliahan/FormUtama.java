package tugas.perkuliahan;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;

public class FormUtama extends JFrame {
    // Komponen GUI
    private JTabbedPane tabbedPane;
    
    // Tab Tugas
    private JPanel panelTugas;
    private JTable tabelTugas;
    private DefaultTableModel modelTugas;
    private JButton btnTambahTugas, btnEditTugas, btnHapusTugas, btnRefreshTugas;
    private JComboBox<String> cbFilterStatus;
    private JLabel lblReminder;
    
    // Tab Mata Kuliah
    private JPanel panelMK;
    private JTable tabelMK;
    private DefaultTableModel modelMK;
    private JButton btnTambahMK, btnEditMK, btnHapusMK;
    private JTextField txtNamaMK, txtDosen;
    private JSpinner spinnerSemester;
    
    // Tab Catatan
    private JPanel panelCatatan;
    private JTable tabelCatatan;
    private DefaultTableModel modelCatatan;
    private JButton btnTambahCatatan, btnEditCatatan, btnHapusCatatan;
    private JComboBox<String> cbFilterMK;
    private JTextArea txtIsiCatatan;
    private JTextField txtTopik;
    private JSpinner spinnerTanggal;
    
    // DAO Objects
    private MatakuliahDAO mkDAO;
    private TugasDAO tugasDAO;
    private CatatanBelajarDAO catatanDAO;
    
    public FormUtama() {
        initComponents();
        initDAO();
        loadData();
        checkReminder();
        
        // Timer untuk reminder setiap 5 menit
        Timer timer = new Timer(300000, e -> checkReminder());
        timer.start();
    }
    
    private void initDAO() {
        mkDAO = new MatakuliahDAO();
        tugasDAO = new TugasDAO();
        catatanDAO = new CatatanBelajarDAO();
    }
    
    private void initComponents() {
        setTitle("Sistem Pengelolaan Tugas Perkuliahan & Progress Belajar");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 700);
        setLocationRelativeTo(null);
        
        tabbedPane = new JTabbedPane();
        
        // Inisialisasi tab
        initPanelTugas();
        initPanelMatakuliah();
        initPanelCatatan();
        
        add(tabbedPane);
    }
    
    private void initPanelTugas() {
        panelTugas = new JPanel(new BorderLayout());
        
        // Panel Atas (Filter & Reminder)
        JPanel panelAtas = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelAtas.add(new JLabel("Filter Status:"));
        cbFilterStatus = new JComboBox<>(new String[]{"Semua", "Belum", "Proses", "Selesai"});
        cbFilterStatus.addActionListener(e -> filterTugas());
        panelAtas.add(cbFilterStatus);
        
        btnRefreshTugas = new JButton("Refresh");
        btnRefreshTugas.addActionListener(e -> loadTugas());
        panelAtas.add(btnRefreshTugas);
        
        lblReminder = new JLabel();
        lblReminder.setForeground(Color.RED);
        panelAtas.add(lblReminder);
        
        panelTugas.add(panelAtas, BorderLayout.NORTH);
        
        // Tabel Tugas
        String[] columns = {"ID", "Mata Kuliah", "Judul", "Deskripsi", "Deadline", "Status", "Progress"};
        modelTugas = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelTugas = new JTable(modelTugas);
        tabelTugas.getColumnModel().getColumn(0).setMaxWidth(50);
        tabelTugas.getColumnModel().getColumn(5).setMaxWidth(100);
        tabelTugas.getColumnModel().getColumn(6).setMaxWidth(80);
        tabelTugas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane scrollPane = new JScrollPane(tabelTugas);
        panelTugas.add(scrollPane, BorderLayout.CENTER);
        
        // Panel Bawah (Tombol)
        JPanel panelBawah = new JPanel();
        btnTambahTugas = new JButton("Tambah Tugas");
        btnTambahTugas.addActionListener(e -> showTugasDialog(null));
        panelBawah.add(btnTambahTugas);
        
        btnEditTugas = new JButton("Edit Tugas");
        btnEditTugas.addActionListener(e -> editTugas());
        panelBawah.add(btnEditTugas);
        
        btnHapusTugas = new JButton("Hapus Tugas");
        btnHapusTugas.addActionListener(e -> hapusTugas());
        panelBawah.add(btnHapusTugas);
        
        panelTugas.add(panelBawah, BorderLayout.SOUTH);
        
        tabbedPane.addTab("📋 Daftar Tugas", panelTugas);
    }
    
    private void initPanelMatakuliah() {
        panelMK = new JPanel(new BorderLayout());
        
        // Panel Input
        JPanel panelInput = new JPanel(new GridLayout(3, 2, 5, 5));
        panelInput.setBorder(BorderFactory.createTitledBorder("Input Mata Kuliah"));
        
        panelInput.add(new JLabel("Nama Mata Kuliah:"));
        txtNamaMK = new JTextField();
        panelInput.add(txtNamaMK);
        
        panelInput.add(new JLabel("Dosen Pengampu:"));
        txtDosen = new JTextField();
        panelInput.add(txtDosen);
        
        panelInput.add(new JLabel("Semester:"));
        spinnerSemester = new JSpinner(new SpinnerNumberModel(1, 1, 8, 1));
        panelInput.add(spinnerSemester);
        
        panelMK.add(panelInput, BorderLayout.NORTH);
        
        // Tabel Mata Kuliah
        String[] columns = {"ID", "Nama Mata Kuliah", "Dosen", "Semester"};
        modelMK = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelMK = new JTable(modelMK);
        tabelMK.getColumnModel().getColumn(0).setMaxWidth(50);
        tabelMK.getColumnModel().getColumn(2).setMaxWidth(200);
        tabelMK.getColumnModel().getColumn(3).setMaxWidth(80);
        tabelMK.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane scrollPane = new JScrollPane(tabelMK);
        panelMK.add(scrollPane, BorderLayout.CENTER);
        
        // Panel Bawah
        JPanel panelBawah = new JPanel();
        btnTambahMK = new JButton("Tambah");
        btnTambahMK.addActionListener(e -> tambahMatakuliah());
        panelBawah.add(btnTambahMK);
        
        btnEditMK = new JButton("Edit");
        btnEditMK.addActionListener(e -> editMatakuliah());
        panelBawah.add(btnEditMK);
        
        btnHapusMK = new JButton("Hapus");
        btnHapusMK.addActionListener(e -> hapusMatakuliah());
        panelBawah.add(btnHapusMK);
        
        panelMK.add(panelBawah, BorderLayout.SOUTH);
        
        tabbedPane.addTab("📚 Mata Kuliah", panelMK);
    }
    
    private void initPanelCatatan() {
        panelCatatan = new JPanel(new BorderLayout());
        
        // Panel Input
        JPanel panelInput = new JPanel(new GridLayout(4, 2, 5, 5));
        panelInput.setBorder(BorderFactory.createTitledBorder("Tambah Catatan"));
        
        panelInput.add(new JLabel("Mata Kuliah:"));
        cbFilterMK = new JComboBox<>();
        panelInput.add(cbFilterMK);
        
        panelInput.add(new JLabel("Tanggal:"));
        spinnerTanggal = new JSpinner(new SpinnerDateModel());
        JSpinner.DateEditor dateEditor = new JSpinner.DateEditor(spinnerTanggal, "yyyy-MM-dd");
        spinnerTanggal.setEditor(dateEditor);
        panelInput.add(spinnerTanggal);
        
        panelInput.add(new JLabel("Topik:"));
        txtTopik = new JTextField();
        panelInput.add(txtTopik);
        
        panelInput.add(new JLabel("Isi Catatan:"));
        txtIsiCatatan = new JTextArea(3, 20);
        panelInput.add(new JScrollPane(txtIsiCatatan));
        
        panelCatatan.add(panelInput, BorderLayout.NORTH);
        
        // Tabel Catatan
        String[] columns = {"ID", "Mata Kuliah", "Tanggal", "Topik", "Catatan"};
        modelCatatan = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelCatatan = new JTable(modelCatatan);
        tabelCatatan.getColumnModel().getColumn(0).setMaxWidth(50);
        tabelCatatan.getColumnModel().getColumn(2).setMaxWidth(100);
        tabelCatatan.setRowHeight(40);
        
        JScrollPane scrollPane = new JScrollPane(tabelCatatan);
        panelCatatan.add(scrollPane, BorderLayout.CENTER);
        
        // Panel Bawah
        JPanel panelBawah = new JPanel();
        btnTambahCatatan = new JButton("Simpan Catatan");
        btnTambahCatatan.addActionListener(e -> tambahCatatan());
        panelBawah.add(btnTambahCatatan);
        
        btnEditCatatan = new JButton("Edit");
        btnEditCatatan.addActionListener(e -> editCatatan());
        panelBawah.add(btnEditCatatan);
        
        btnHapusCatatan = new JButton("Hapus");
        btnHapusCatatan.addActionListener(e -> hapusCatatan());
        panelBawah.add(btnHapusCatatan);
        
        panelCatatan.add(panelBawah, BorderLayout.SOUTH);
        
        tabbedPane.addTab("📝 Catatan Belajar", panelCatatan);
    }
    
    private void loadData() {
        loadMatakuliah();
        loadTugas();
        loadCatatan();
        loadMKComboBox();
    }
    
    private void loadMatakuliah() {
        modelMK.setRowCount(0);
        List<Matakuliah> list = mkDAO.getAll();
        for (Matakuliah mk : list) {
            modelMK.addRow(new Object[]{
                mk.getId(),
                mk.getNama(),
                mk.getDosen(),
                mk.getSemester()
            });
        }
    }
    
    private void loadTugas() {
        modelTugas.setRowCount(0);
        List<Tugas> list;
        
        if (cbFilterStatus.getSelectedItem().equals("Semua")) {
            list = tugasDAO.getAll();
        } else {
            list = tugasDAO.getByStatus(cbFilterStatus.getSelectedItem().toString());
        }
        
        for (Tugas tugas : list) {
            modelTugas.addRow(new Object[]{
                tugas.getId(),
                tugas.getNamaMk(),
                tugas.getJudul(),
                tugas.getDeskripsi(),
                tugas.getDeadline(),
                tugas.getStatus(),
                tugas.getProgress() + "%"
            });
        }
    }
    
    private void loadCatatan() {
        modelCatatan.setRowCount(0);
        List<CatatanBelajar> list = catatanDAO.getAll();
        for (CatatanBelajar catatan : list) {
            modelCatatan.addRow(new Object[]{
                catatan.getId(),
                catatan.getNamaMk(),
                catatan.getTanggal(),
                catatan.getTopik(),
                catatan.getIsiCatatan()
            });
        }
    }
    
    private void loadMKComboBox() {
        cbFilterMK.removeAllItems();
        List<Matakuliah> list = mkDAO.getAll();
        for (Matakuliah mk : list) {
            cbFilterMK.addItem(mk.getId() + " - " + mk.getNama());
        }
    }
    
    private void filterTugas() {
        loadTugas();
    }
    
    private void checkReminder() {
        List<Tugas> tugasMendekati = tugasDAO.getTugasNearingDeadline(3);
        if (!tugasMendekati.isEmpty()) {
            StringBuilder reminder = new StringBuilder("⚠️ Reminder: ");
            for (Tugas tugas : tugasMendekati) {
                reminder.append("\n• ").append(tugas.getJudul())
                       .append(" (").append(tugas.getNamaMk()).append(")")
                       .append(" - Deadline: ").append(tugas.getDeadline());
            }
            lblReminder.setText(reminder.toString());
            lblReminder.setToolTipText(reminder.toString());
            
            // Tampilkan notifikasi jika ada tugas yang deadline besok
            for (Tugas tugas : tugasMendekati) {
                java.util.Date today = new java.util.Date();
                java.util.Date deadline = tugas.getDeadline();
                long diff = deadline.getTime() - today.getTime();
                long daysDiff = diff / (1000 * 60 * 60 * 24);
                if (daysDiff <= 1) {
                    JOptionPane.showMessageDialog(this, 
                        "Tugas akan segera deadline!\n" +
                        "Mata Kuliah: " + tugas.getNamaMk() + "\n" +
                        "Judul: " + tugas.getJudul() + "\n" +
                        "Deadline: " + tugas.getDeadline(),
                        "Reminder Deadline", JOptionPane.WARNING_MESSAGE);
                }
            }
        } else {
            lblReminder.setText("✅ Tidak ada tugas yang mendekati deadline");
        }
    }
    
    private void showTugasDialog(Tugas tugas) {
        JDialog dialog = new JDialog(this, tugas == null ? "Tambah Tugas" : "Edit Tugas", true);
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new GridLayout(7, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Komponen input
        JComboBox<String> cbMK = new JComboBox<>();
        List<Matakuliah> listMK = mkDAO.getAll();
        for (Matakuliah mk : listMK) {
            cbMK.addItem(mk.getId() + " - " + mk.getNama());
        }
        
        JTextField txtJudul = new JTextField();
        JTextArea txtDeskripsi = new JTextArea(3, 20);
        JSpinner spinnerDeadline = new JSpinner(new SpinnerDateModel());
        JSpinner.DateEditor dateEditor = new JSpinner.DateEditor(spinnerDeadline, "yyyy-MM-dd");
        spinnerDeadline.setEditor(dateEditor);
        
        JComboBox<String> cbStatus = new JComboBox<>(new String[]{"Belum", "Proses", "Selesai"});
        JSlider sliderProgress = new JSlider(0, 100, 0);
        sliderProgress.setMajorTickSpacing(20);
        sliderProgress.setPaintTicks(true);
        sliderProgress.setPaintLabels(true);
        
        panel.add(new JLabel("Mata Kuliah:"));
        panel.add(cbMK);
        panel.add(new JLabel("Judul Tugas:"));
        panel.add(txtJudul);
        panel.add(new JLabel("Deskripsi:"));
        panel.add(new JScrollPane(txtDeskripsi));
        panel.add(new JLabel("Deadline:"));
        panel.add(spinnerDeadline);
        panel.add(new JLabel("Status:"));
        panel.add(cbStatus);
        panel.add(new JLabel("Progress:"));
        panel.add(sliderProgress);
        
        if (tugas != null) {
            // Set nilai untuk edit
            int selectedIndex = -1;
            for (int i = 0; i < cbMK.getItemCount(); i++) {
                if (cbMK.getItemAt(i).startsWith(String.valueOf(tugas.getIdMk()))) {
                    selectedIndex = i;
                    break;
                }
            }
            if (selectedIndex != -1) cbMK.setSelectedIndex(selectedIndex);
            txtJudul.setText(tugas.getJudul());
            txtDeskripsi.setText(tugas.getDeskripsi());
            spinnerDeadline.setValue(tugas.getDeadline());
            cbStatus.setSelectedItem(tugas.getStatus());
            sliderProgress.setValue(tugas.getProgress());
        }
        
        JButton btnSimpan = new JButton("Simpan");
        JButton btnBatal = new JButton("Batal");
        
        btnSimpan.addActionListener(e -> {
            try {
                int idMK = Integer.parseInt(cbMK.getSelectedItem().toString().split(" - ")[0]);
                String judul = txtJudul.getText().trim();
                if (judul.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Judul tugas harus diisi!");
                    return;
                }
                
                java.util.Date deadlineDate = (java.util.Date) spinnerDeadline.getValue();
                Date deadline = new Date(deadlineDate.getTime());
                String status = cbStatus.getSelectedItem().toString();
                int progress = sliderProgress.getValue();
                
                Tugas newTugas = new Tugas();
                if (tugas != null) newTugas.setId(tugas.getId());
                newTugas.setIdMk(idMK);
                newTugas.setJudul(judul);
                newTugas.setDeskripsi(txtDeskripsi.getText());
                newTugas.setDeadline(deadline);
                newTugas.setStatus(status);
                newTugas.setProgress(progress);
                
                boolean success;
                if (tugas == null) {
                    success = tugasDAO.insert(newTugas);
                } else {
                    success = tugasDAO.update(newTugas);
                }
                
                if (success) {
                    JOptionPane.showMessageDialog(dialog, "Data berhasil disimpan!");
                    loadTugas();
                    dialog.dispose();
                } else {
                    JOptionPane.showMessageDialog(dialog, "Gagal menyimpan data!");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Error: " + ex.getMessage());
            }
        });
        
        btnBatal.addActionListener(e -> dialog.dispose());
        
        JPanel panelTombol = new JPanel();
        panelTombol.add(btnSimpan);
        panelTombol.add(btnBatal);
        
        dialog.setLayout(new BorderLayout());
        dialog.add(panel, BorderLayout.CENTER);
        dialog.add(panelTombol, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }
    
    private void editTugas() {
        int selectedRow = tabelTugas.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Pilih tugas yang akan diedit!");
            return;
        }
        
        int id = (int) modelTugas.getValueAt(selectedRow, 0);
        List<Tugas> list = tugasDAO.getAll();
        Tugas tugas = list.stream().filter(t -> t.getId() == id).findFirst().orElse(null);
        
        if (tugas != null) {
            showTugasDialog(tugas);
        }
    }
    
    private void hapusTugas() {
        int selectedRow = tabelTugas.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Pilih tugas yang akan dihapus!");
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Yakin ingin menghapus tugas ini?", "Konfirmasi", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            int id = (int) modelTugas.getValueAt(selectedRow, 0);
            if (tugasDAO.delete(id)) {
                JOptionPane.showMessageDialog(this, "Tugas berhasil dihapus!");
                loadTugas();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menghapus tugas!");
            }
        }
    }
    
    private void tambahMatakuliah() {
        String nama = txtNamaMK.getText().trim();
        String dosen = txtDosen.getText().trim();
        int semester = (int) spinnerSemester.getValue();
        
        if (nama.isEmpty() || dosen.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama MK dan Dosen harus diisi!");
            return;
        }
        
        Matakuliah mk = new Matakuliah();
        mk.setNama(nama);
        mk.setDosen(dosen);
        mk.setSemester(semester);
        
        if (mkDAO.insert(mk)) {
            JOptionPane.showMessageDialog(this, "Mata kuliah berhasil ditambahkan!");
            txtNamaMK.setText("");
            txtDosen.setText("");
            spinnerSemester.setValue(1);
            loadMatakuliah();
            loadMKComboBox();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menambahkan mata kuliah!");
        }
    }
    
    private void editMatakuliah() {
        int selectedRow = tabelMK.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Pilih mata kuliah yang akan diedit!");
            return;
        }
        
        int id = (int) modelMK.getValueAt(selectedRow, 0);
        String nama = JOptionPane.showInputDialog(this, "Nama Mata Kuliah:", 
            modelMK.getValueAt(selectedRow, 1));
        String dosen = JOptionPane.showInputDialog(this, "Dosen:", 
            modelMK.getValueAt(selectedRow, 2));
        int semester = Integer.parseInt(JOptionPane.showInputDialog(this, "Semester:", 
            modelMK.getValueAt(selectedRow, 3)));
        
        if (nama != null && dosen != null) {
            Matakuliah mk = new Matakuliah();
            mk.setId(id);
            mk.setNama(nama);
            mk.setDosen(dosen);
            mk.setSemester(semester);
            
            if (mkDAO.update(mk)) {
                JOptionPane.showMessageDialog(this, "Data berhasil diupdate!");
                loadMatakuliah();
                loadMKComboBox();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal update data!");
            }
        }
    }
    
    private void hapusMatakuliah() {
        int selectedRow = tabelMK.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Pilih mata kuliah yang akan dihapus!");
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Menghapus mata kuliah akan menghapus semua tugas dan catatan terkait!\nYakin?", 
            "Konfirmasi", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            int id = (int) modelMK.getValueAt(selectedRow, 0);
            if (mkDAO.delete(id)) {
                JOptionPane.showMessageDialog(this, "Mata kuliah berhasil dihapus!");
                loadMatakuliah();
                loadTugas();
                loadCatatan();
                loadMKComboBox();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menghapus mata kuliah!");
            }
        }
    }
    
    private void tambahCatatan() {
        if (cbFilterMK.getItemCount() == 0) {
            JOptionPane.showMessageDialog(this, "Tambah mata kuliah terlebih dahulu!");
            return;
        }
        
        int idMK = Integer.parseInt(cbFilterMK.getSelectedItem().toString().split(" - ")[0]);
        java.util.Date tanggalDate = (java.util.Date) spinnerTanggal.getValue();
        Date tanggal = new Date(tanggalDate.getTime());
        String topik = txtTopik.getText().trim();
        String isi = txtIsiCatatan.getText().trim();
        
        if (isi.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Isi catatan tidak boleh kosong!");
            return;
        }
        
        CatatanBelajar catatan = new CatatanBelajar();
        catatan.setIdMk(idMK);
        catatan.setTanggal(tanggal);
        catatan.setTopik(topik);
        catatan.setIsiCatatan(isi);
        
        if (catatanDAO.insert(catatan)) {
            JOptionPane.showMessageDialog(this, "Catatan berhasil disimpan!");
            txtTopik.setText("");
            txtIsiCatatan.setText("");
            loadCatatan();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan catatan!");
        }
    }
    
    private void editCatatan() {
        int selectedRow = tabelCatatan.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Pilih catatan yang akan diedit!");
            return;
        }
        
        int id = (int) modelCatatan.getValueAt(selectedRow, 0);
        String topik = JOptionPane.showInputDialog(this, "Topik:", 
            modelCatatan.getValueAt(selectedRow, 3));
        String isi = JOptionPane.showInputDialog(this, "Isi Catatan:", 
            modelCatatan.getValueAt(selectedRow, 4));
        
        if (topik != null && isi != null) {
            List<CatatanBelajar> list = catatanDAO.getAll();
            CatatanBelajar catatan = list.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElse(null);
            
            if (catatan != null) {
                catatan.setTopik(topik);
                catatan.setIsiCatatan(isi);
                
                if (catatanDAO.update(catatan)) {
                    JOptionPane.showMessageDialog(this, "Catatan berhasil diupdate!");
                    loadCatatan();
                } else {
                    JOptionPane.showMessageDialog(this, "Gagal update catatan!");
                }
            }
        }
    }
    
    private void hapusCatatan() {
        int selectedRow = tabelCatatan.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Pilih catatan yang akan dihapus!");
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Yakin ingin menghapus catatan ini?", "Konfirmasi", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            int id = (int) modelCatatan.getValueAt(selectedRow, 0);
            if (catatanDAO.delete(id)) {
                JOptionPane.showMessageDialog(this, "Catatan berhasil dihapus!");
                loadCatatan();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menghapus catatan!");
            }
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new FormUtama().setVisible(true);
        });
    }
}