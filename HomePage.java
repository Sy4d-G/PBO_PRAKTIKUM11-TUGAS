package pertemuan11_guilanjutan;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JLabel;

public class HomePage extends javax.swing.JPanel {

    public HomePage(MainFrame frame) {
        setLayout(null);

        JLabel title = new JLabel("Selamat Datang di Sistem Perpustakaan");
        title.setFont(new Font("Segoe UI", Font.BOLD, 16));
       
        title.setHorizontalAlignment(JLabel.CENTER);
        title.setBounds(100, 60, 500, 30); 
        add(title);

        JButton btnBooks = new JButton("Kelola Buku");
        btnBooks.setBounds(275, 130, 150, 40);
        add(btnBooks);

        JButton btnLogout = new JButton("Logout");
        btnLogout.setBounds(275, 190, 150, 40);
        add(btnLogout);

        
        btnBooks.addActionListener(e -> {
     
            frame.showPage("book"); 
        });

       
        btnLogout.addActionListener(e -> {
            frame.setAdmin(false); 
            frame.showPage("login");
        });
    }
}