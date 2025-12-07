package pertemuan11_guilanjutan;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class LoginPage extends javax.swing.JPanel {

    public LoginPage(MainFrame frame) {
        setLayout(null);

        JLabel title = new JLabel("Login Sistem Perpustakaan");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setBounds(200, 60, 300, 30);
        add(title);

        JLabel lblUser = new JLabel("Username:");
        lblUser.setBounds(200, 120, 80, 25);
        add(lblUser);

        JTextField txtUser = new JTextField();
        txtUser.setBounds(280, 120, 150, 25);
        add(txtUser);

        JLabel lblPass = new JLabel("Password:");
        lblPass.setBounds(200, 160, 80, 25);
        add(lblPass);

        JPasswordField txtPass = new JPasswordField();
        txtPass.setBounds(280, 160, 150, 25);
        add(txtPass);

        JButton btnLogin = new JButton("Login");
        btnLogin.setBounds(280, 210, 100, 30);
        add(btnLogin);

        JLabel lblMsg = new JLabel("", SwingConstants.CENTER);
        lblMsg.setBounds(150, 260, 400, 25);
        lblMsg.setForeground(Color.RED);
        add(lblMsg);

        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String user = txtUser.getText();
                String pass = new String(txtPass.getPassword());

                if (user.equals("admin") && pass.equals("admin")) {
                    frame.setAdmin(true); 
                    lblMsg.setText("");
                    txtUser.setText("");
                    txtPass.setText("");
                    frame.showPage("home"); 
                } else if (user.equals("tamu") && pass.equals("tamu")) {
                    frame.setAdmin(false); 
                    lblMsg.setText("");
                    txtUser.setText("");
                    txtPass.setText("");
                    frame.showPage("home");
                } else {
                    lblMsg.setText("Username atau Password salah!");
                }
            }
        });
    }
}