package bus;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.sql.SQLException;

import javax.swing.*;

public class Login extends Database_connection implements ActionListener, KeyListener {

    static String x;
    JTextField tf = new JTextField();
    JPasswordField pf = new JPasswordField();
    JLabel l1 = new JLabel("User name");
    JLabel l2 = new JLabel("Password");
    JLabel l3 = new JLabel();
    JButton b = new JButton("Sign up");
    JButton b1 = new JButton("Log in");
    JButton b2 = new JButton("Back");
    JButton b3 = new JButton("Exit");

    JRadioButton rb[] = new JRadioButton[2];
    ButtonGroup g = new ButtonGroup();

    public Login(String x) {
        super();
        this.x = x;
        l3 = new JLabel("        Logging in As : " + x);
        l3.setBounds(120, 70, 350, 40);
        l3.setFont(new Font("Times New Roman", Font.ITALIC, 23));
        l3.setBorder(BorderFactory.createBevelBorder(1, Color.RED, Color.yellow));
        l1.setBounds(100, 220, 150, 30);
        l1.setFont(new Font("Times New Roman", Font.BOLD, 23));
        l2.setBounds(100, 320, 100, 30);
        l2.setFont(new Font("Times New Roman", Font.BOLD, 23));

        tf.setBounds(300, 220, 150, 25);
        tf.setFont(new Font("Times New Roman", Font.ITALIC, 18));
        tf.addKeyListener(this);
        tf.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        pf.setBounds(300, 320, 150, 25);
        pf.setFont(new Font("Times New Roman", Font.ITALIC, 22));
        pf.addKeyListener(this);
        pf.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));

        b.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        b1.setBounds(240, 450, 90, 35);
        b1.setFocusable(false);
        b1.setBackground(Color.GREEN);
        b1.setFont(new Font("Times New Roman", Font.BOLD, 20));
        b1.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        b2.setBounds(240, 530, 90, 35);
        b2.setFocusable(false);
        b2.setFont(new Font("Times New Roman", Font.BOLD, 22));
        b2.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        b3.setBounds(240, 610, 90, 35);
        b3.setFocusable(false);
        b3.setBackground(Color.RED);
        b3.setFont(new Font("Times New Roman", Font.BOLD, 22));
        b3.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        b.addActionListener(this);
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);

        f.add(l1);
        f.add(l2);
        f.add(l3);
        f.add(tf);
        f.add(pf);
        if (x.equals("Passenger")) {
            l3.setText("              Welcome Passenger ");
            b.setBounds(160, 450, 90, 35);
            b.setFocusable(false);
            b.setBackground(Color.YELLOW);
            b.setFont(new Font("Times New Roman", Font.BOLD, 20));
            b.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
            b1.setBounds(320, 450, 90, 35);
            f.add(b);
        }

        f.add(b1);
        f.add(b2);
        f.add(b3);

    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_ENTER) {
            log();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b) {
            sign();
        } else if (e.getSource() == b1) {
            log();
        } else if (e.getSource() == b2) {
            f.dispose();
            new Start();
        } else if (e.getSource() == b3) {
            f.dispose();
        }
    }

    public void sign() {
        String name = tf.getText();
        String pass = pf.getText();
        boolean check = false;
        try {
            ps = c.prepareStatement("Select user from passengers_log");
            rs = ps.executeQuery();
            while (rs.next()) {
                if (name.equals(rs.getString("user"))) {
                    check = true;
                    JOptionPane.showMessageDialog(null, "User already exists");
                    tf.setText("");
                    pf.setText("");
                    break;
                }
            }
            if (!check) {
                if (name.equals("")) {
                    JOptionPane.showMessageDialog(null, "Enter uasr name, Please");
                } else if (pass.equals("")) {
                    JOptionPane.showMessageDialog(null, "Enter password, Please");
                    
                } else {
                    ps = c.prepareStatement("insert into passengers_log(user,password) values(?,?)");
                    ps.setString(1, name);
                    ps.setString(2, pass);
                    ps.execute();
                    f.dispose();
                    new Passenger(name);
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }

    }

    public void log() {
        String name = tf.getText();
        String pass = pf.getText();
        boolean check = false;
        try {
            ps = c.prepareStatement("Select * from " + x + "s_log");
            rs = ps.executeQuery();
            while (rs.next()) {
                if (name.equals(rs.getString("User"))) {
                    check = true;
                    if (pass.equals(rs.getString("Password"))) {
                        f.dispose();
                        if (x.equals("Manager")) {
                            new Manager(tf.getText());
                        } else if (x.equals("Driver")) {
                            new Driver(tf.getText());
                        } else if (x.equals("Passenger")) {
                            new Passenger(tf.getText());
                        }

                    } else {
                        JOptionPane.showMessageDialog(null, "Wrong password ,Please try again.");
                        pf.setText("");
                    }
                }
            }
            if (!check) {
                JOptionPane.showMessageDialog(null, "User doesn't exist ,Please try again.");
                tf.setText("");
                pf.setText("");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyReleased(KeyEvent e) {

    }
}
