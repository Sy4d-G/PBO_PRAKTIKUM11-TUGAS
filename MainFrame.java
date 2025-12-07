package pertemuan11_guilanjutan;

import java.awt.CardLayout;
import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import Models.Book;

/**
 *
 * @author irzir
 */
public class MainFrame extends javax.swing.JFrame {
    
    
    private JPanel mainPanel;
    private CardLayout cardLayout;
    
    
    private ArrayList<Book> books = new ArrayList<>();
    private boolean isAdmin = false;

    public MainFrame() {
        setTitle("Sistem Perpustakaan");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 450);
        setLocationRelativeTo(null);
        
       
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

     
        LoginPage loginPage = new LoginPage(this);
        HomePage homePage = new HomePage(this);
        BookPage bookPage = new BookPage(this);

   
        mainPanel.add(loginPage, "login");
        mainPanel.add(homePage, "home");
        mainPanel.add(bookPage, "book");

    
        add(mainPanel);

      
        cardLayout.show(mainPanel, "login");
        
        setVisible(true);
    }


    public void showPage(String pageName) {
        cardLayout.show(mainPanel, pageName);
    }

    public ArrayList<Book> getBooks() {
        return books;
    }

    public boolean isAdmin() {
        return isAdmin;
    }

    public void setAdmin(boolean status) {
        this.isAdmin = status;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainFrame::new);
    }

}