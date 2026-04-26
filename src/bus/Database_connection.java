package bus;

import java.sql.*;
import javax.swing.*;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JOptionPane;

public abstract class Database_connection {

    Connection c;
    ResultSet rs;
    PreparedStatement ps;
    JFrame f = new JFrame();
    public Database_connection() {
       

        f.setTitle("Bus");
        f.setLayout(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
        f.setSize(600, 800);
        f.setResizable(false);
        f.setLocationRelativeTo(null);
       
        try {
            c = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/bus", "Fouad", "FOUADMAALOUL21");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
}
