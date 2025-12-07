package pertemuan11_guilanjutan;

import java.awt.Font;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import Models.Book; // Pastikan file Book.java ada

public class BookPage extends javax.swing.JPanel {

    private JTable table;
    private DefaultTableModel model;
    
    // Komponen Input yang saya tambahkan agar bisa input data
    private JTextField txtJudul;
    private JTextField txtPenulis;
    private JTextField txtTahun;

    public BookPage(MainFrame frame) {
        setLayout(null);

        JLabel title = new JLabel("Daftar Buku");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setBounds(300, 20, 200, 30);
        add(title);

        // --- Setup Tabel ---
        model = new DefaultTableModel(new Object[]{"Judul", "Penulis", "Tahun"}, 0);
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(50, 70, 600, 150); // Lebarkan dikit
        add(scrollPane);

        // --- Setup Input Field (Tambahan Baru) ---
        JLabel lblJudul = new JLabel("Judul:");
        lblJudul.setBounds(50, 240, 60, 25);
        add(lblJudul);
        
        txtJudul = new JTextField();
        txtJudul.setBounds(110, 240, 150, 25);
        add(txtJudul);
        
        JLabel lblPenulis = new JLabel("Penulis:");
        lblPenulis.setBounds(280, 240, 60, 25);
        add(lblPenulis);
        
        txtPenulis = new JTextField();
        txtPenulis.setBounds(340, 240, 150, 25);
        add(txtPenulis);
        
        JLabel lblTahun = new JLabel("Tahun:");
        lblTahun.setBounds(510, 240, 50, 25);
        add(lblTahun);
        
        txtTahun = new JTextField();
        txtTahun.setBounds(560, 240, 90, 25);
        add(txtTahun);

        // --- Tombol ---
        JButton btnAdd = new JButton("Tambah");
        JButton btnDelete = new JButton("Hapus");
        JButton btnBack = new JButton("Kembali");

        btnAdd.setBounds(150, 300, 100, 30);
        btnDelete.setBounds(270, 300, 100, 30);
        btnBack.setBounds(450, 300, 100, 30);

        add(btnAdd);
        add(btnDelete);
        add(btnBack);

        // --- Listener agar saat halaman ini muncul, tombol dicek status adminnya ---
        this.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                // Refresh data tabel
                refreshTable(frame.getBooks());
                // Validasi hak akses: Hanya admin yang tombolnya aktif
                boolean isAdmin = frame.isAdmin();
                btnAdd.setEnabled(isAdmin);
                btnDelete.setEnabled(isAdmin);
                txtJudul.setEnabled(isAdmin);
                txtPenulis.setEnabled(isAdmin);
                txtTahun.setEnabled(isAdmin);
            }
        });

        // 1. Logika Tombol Kembali
        btnBack.addActionListener(e -> {
            frame.showPage("home");
        });

        btnAdd.addActionListener(e -> {
            String judul = txtJudul.getText();
            String penulis = txtPenulis.getText();
            String tahun = txtTahun.getText();
            
            if (judul.isEmpty() || penulis.isEmpty() || tahun.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Semua kolom harus diisi!");
                return;
            }
            
            Book bukuBaru = new Book();
            bukuBaru.setJudul(judul);
            bukuBaru.setPenulis(penulis);
            bukuBaru.setTahun(Integer.parseInt(tahun));
            
         
            frame.getBooks().add(bukuBaru);
            
           
            refreshTable(frame.getBooks());
            txtJudul.setText("");
            txtPenulis.setText("");
            txtTahun.setText("");
        });

        
        btnDelete.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Pilih buku yang ingin dihapus dari tabel!");
            } else {
                
                frame.getBooks().remove(selectedRow);
              
                refreshTable(frame.getBooks());
            }
        });
    }

    private void refreshTable(ArrayList<Book> books) {
        model.setRowCount(0); // Hapus semua baris lama di tabel GUI
        for (Book b : books) {
            model.addRow(new Object[]{b.getJudul(), b.getPenulis(), b.getTahun()});
        }
    }
}