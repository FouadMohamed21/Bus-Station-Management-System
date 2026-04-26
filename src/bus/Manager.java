package bus;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.sql.Timestamp;
import java.sql.SQLException;
import java.time.LocalDate;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Manager extends Database_connection implements ActionListener {

    JButton b[] = new JButton[11];
    JLabel l;
    JPanel p = new JPanel();
    String name;

    public Manager(String name) {
        super();
        this.name = name;
        l = new JLabel("        Welcome Mr. " + name);
        l.setFont(new Font("Times New Roman", Font.ITALIC, 23));
        l.setBorder(BorderFactory.createBevelBorder(1, Color.GRAY, Color.YELLOW));
        l.setBounds(140, 50, 300, 30);

        p.setLayout(new GridLayout(3, 3, 30, 100));
        p.setBounds(50, 150, 500, 400);

        b[0] = new JButton("Add driver");
        b[1] = new JButton("Remove driver");
        b[2] = new JButton("Show drivers");
        b[3] = new JButton("Add trip");
        b[4] = new JButton("Remove trip");
        b[5] = new JButton("Show trips");
        b[6] = new JButton("Add vehicle");
        b[7] = new JButton("Remove vehicle");
        b[8] = new JButton("Show vehicles");

        b[9] = new JButton("Exit");
        b[9].setBounds(100, 620, 180, 55);
        b[9].setBackground(Color.red);
        b[10] = new JButton("Back");
        b[10].setBounds(320, 620, 180, 55);
        for (int i = 0; i < 9; i++) {
            b[i].setFocusable(false);
            b[i].setFont(new Font("Times New Roman", Font.BOLD, 20));
            b[i].setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
            b[i].addActionListener(this);
            p.add(b[i]);
        }
        for (int i = 9; i < 11; i++) {
            b[i].setFocusable(false);
            b[i].setFont(new Font("Times New Roman", Font.BOLD, 25));
            b[i].setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
            b[i].addActionListener(this);
            f.add(b[i]);
        }
        f.add(p);
        f.add(l);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b[0]) {
            f.dispose();
            new add_driver();
        } else if (e.getSource() == b[1]) {
            f.dispose();
            new remove_driver();
        } else if (e.getSource() == b[2]) {
            f.dispose();
            String line1[] = {"user", "password", "balance"};
            String line2[] = {"", "Driver Name", "Password", "Balance"};
            new review("drivers_log", line1, line2, "order by user ASC");

        } else if (e.getSource() == b[3]) {
            f.dispose();
            new add_trip();
        } else if (e.getSource() == b[4]) {
            f.dispose();
            new remove_trip();
        } else if (e.getSource() == b[5]) {
            f.dispose();
//            String line1[] = {"source", "destination", "seats", "type", "driver", "hire", "vehicle", "price", "date"};
//            String line2[] = {"", "From", "TO", "Seats", "Type", "Driver", "Hire", "Vehicle", "Price", "Date"};
//            new review("trips", line1, line2, " order by date DESC");
            new review_trips();
        } else if (e.getSource() == b[6]) {
            f.dispose();
            new add_vehicle();
        } else if (e.getSource() == b[7]) {
            f.dispose();
            new remove_vehicle();
        } else if (e.getSource() == b[8]) {
            f.dispose();
            String line1[] = {"type", "model", "seats", "price"};
            String line2[] = {"", "Vehicle Type", "Model", "Seats", "Price for kilometer"};
            new review("vehicles", line1, line2, "order by type ASC");
        } else if (e.getSource() == b[9]) {
            f.dispose();
        } else if (e.getSource() == b[10]) {
            f.dispose();
            new Login("Manager");
        }

    }

    private class add_driver extends Database_connection implements ActionListener, KeyListener {

        JButton b[] = new JButton[3];
        JLabel l1 = new JLabel("User name");
        JLabel l2 = new JLabel("Password");
        JTextField tf1 = new JTextField();
        JTextField tf2 = new JTextField();

        public add_driver() {
            b[0] = new JButton("Add new driver");
            b[0].setBackground(Color.GREEN);
            b[0].setBounds(190, 470, 200, 45);
            b[1] = new JButton("Back");
            b[1].setBounds(330, 590, 150, 45);
            b[2] = new JButton("Exit");
            b[2].setBackground(Color.RED);
            b[2].setBounds(110, 590, 150, 45);
            for (int i = 0; i < 3; i++) {
                b[i].setFocusable(false);
                b[i].setFont(new Font("Times New Roman", Font.BOLD, 25));
                b[i].setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
                b[i].addActionListener(this);
                f.add(b[i]);
            }
            tf1.setBounds(210, 200, 300, 30);
            tf1.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
            tf1.setFont(new Font("Times New Roman", Font.ITALIC, 18));
            tf1.addKeyListener(this);
            tf2.addKeyListener(this);
            tf2.setBounds(210, 350, 300, 30);
            tf2.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
            tf2.setFont(new Font("Times New Roman", Font.ITALIC, 18));

            l1.setBounds(80, 194, 150, 40);
            l1.setFont(new Font("Times New Roman", Font.PLAIN, 23));
            l2.setBounds(80, 344, 150, 40);
            l2.setFont(new Font("Times New Roman", Font.PLAIN, 23));

            f.add(l);

            f.add(tf1);
            f.add(tf2);
            f.add(l1);
            f.add(l2);

        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == b[0]) {
                add();
            } else if (e.getSource() == b[1]) {
                new Manager(name);
                f.dispose();
            } else if (e.getSource() == b[2]) {
                f.dispose();
            }
        }

        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                add();
            }
        }

        @Override
        public void keyTyped(KeyEvent e) {
        }

        @Override
        public void keyReleased(KeyEvent e) {
        }

        void add() {
            String x = tf1.getText(), y = tf2.getText();
            if (x.equals("")) {
                JOptionPane.showMessageDialog(null, "Please, Enter user name");
            } else if (y.equals("")) {
                JOptionPane.showMessageDialog(null, "Please, Enter Password");
            } else {
                boolean check = false;
                try {
                    ps = c.prepareStatement("select user from drivers_log ");
                    rs = ps.executeQuery();
                    while (rs.next()) {
                        if (x.equals(rs.getString("user"))) {
                            tf1.setText("");
                            tf2.setText("");
                            check = true;
                            JOptionPane.showMessageDialog(null, "Driver exists alreday");
                        }
                    }
                    if (!check) {
                        ps = c.prepareStatement("insert into drivers_log(user,password,balance) values(?,?,0)");
                        ps.setString(1, x);
                        ps.setString(2, y);
                        ps.execute();
                        JOptionPane.showMessageDialog(null, "New driver added Successfully");
                        f.dispose();
                        new add_driver();
                    }

                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }

        }

    }

    private class remove_driver extends Database_connection implements ActionListener, KeyListener {

        JButton b[] = new JButton[3];
        JTextField tf = new JTextField();
        JLabel l1 = new JLabel("Driver user name");
        Timestamp now = new Timestamp(System.currentTimeMillis());

        public remove_driver() {
            b[0] = new JButton("Delete driver");
            b[0].setBackground(Color.PINK);
            b[0].setBounds(190, 400, 200, 45);
            b[1] = new JButton("Back");
            b[1].setBounds(330, 520, 150, 45);
            b[2] = new JButton("Exit");
            b[2].setBackground(Color.RED);
            b[2].setBounds(110, 520, 150, 45);

            tf.setBounds(140, 280, 300, 30);
            tf.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
            tf.setFont(new Font("Times New Roman", Font.ITALIC, 18));
            tf.addKeyListener(this);
            l1.setBounds(193, 180, 300, 40);
            l1.setFont(new Font("Times New Roman", Font.PLAIN, 28));

            for (int i = 0; i < 3; i++) {
                b[i].setFocusable(false);
                b[i].setFont(new Font("Times New Roman", Font.BOLD, 25));
                b[i].setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
                b[i].addActionListener(this);
                f.add(b[i]);
            }
            f.add(l);
            f.add(l1);
            f.add(tf);

        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == b[0]) {
                remove();
            } else if (e.getSource() == b[1]) {
                f.dispose();
                new Manager(name);
            } else if (e.getSource() == b[2]) {
                f.dispose();
            }
        }

        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                remove();
            }
        }

        void remove() {
            String x = tf.getText();
            if (x.equals("")) {
                JOptionPane.showMessageDialog(null, "Please, Enter driver user name");
            } else {
                boolean check = false;
                try {
                    ps = c.prepareStatement("Select user from drivers_log");
                    rs = ps.executeQuery();
                    while (rs.next()) {
                        if (x.equals(rs.getString("user"))) {
                            {
                                check = true;
                                boolean check1 = true;
                                ps = c.prepareStatement("select * from trips where driver=? and date> ?");
                                ps.setString(1, x);
                                ps.setTimestamp(2, now);
                                rs = ps.executeQuery();
                                if (rs.next()) {
                                    tf.setText("");
                                    JOptionPane.showMessageDialog(null, "Sorry, This driver has trips already");
                                    check1 = false;
                                }
                                if (check1) {
                                    ps = c.prepareStatement("delete from drivers_log where user=?");
                                    ps.setString(1, x);
                                    ps.execute();
                                    JOptionPane.showMessageDialog(null, "Driver: " + x + " has been deleted successfully");
                                    f.dispose();
                                    new remove_driver();
                                }
                                break;
                            }
                        }
                    }
                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(null, e.getMessage());
                }
                if (!check) {
                    tf.setText("");
                    JOptionPane.showMessageDialog(null, "Driver doesn't exist");
                }
            }
        }

        @Override
        public void keyTyped(KeyEvent e) {
        }

        @Override
        public void keyReleased(KeyEvent e) {
        }

    }

    private class add_trip extends Database_connection implements ActionListener {

        JButton[] b = new JButton[3];
        JTextField tf[] = new JTextField[5];
        JRadioButton rb[] = new JRadioButton[5];
        ButtonGroup group[] = new ButtonGroup[2];
        JComboBox[] combo = new JComboBox[3];
        JLabel L[] = new JLabel[10];
        Timestamp after_day = new Timestamp(System.currentTimeMillis() + 86400000L); //add trips
        Timestamp after_12;
        Timestamp before_12;

        public add_trip() {
            f.add(l);
            // create objects
            b[0] = new JButton("Add new trip");
            b[0].setBackground(Color.GREEN);
            b[0].setBounds(190, 570, 200, 50);
            b[1] = new JButton("Back");
            b[1].setBounds(330, 660, 150, 45);
            b[2] = new JButton("Exit");
            b[2].setBackground(Color.RED);
            b[2].setBounds(110, 660, 150, 45);
            //
            L[0] = new JLabel("Source");
            L[0].setBounds(100, 100, 100, 40);
            L[1] = new JLabel("Destination");
            L[1].setBounds(235, 100, 100, 40);
            L[2] = new JLabel("Distance");
            L[2].setBounds(400, 100, 100, 40);
            tf[0] = new JTextField();
            tf[0].setBounds(90, 150, 110, 25);
            tf[1] = new JTextField();
            tf[1].setBounds(235, 150, 110, 25);
            tf[2] = new JTextField();
            tf[2].setBounds(385, 150, 110, 25);
            //
            L[3] = new JLabel("Hire");
            L[3].setBounds(185, 200, 100, 40);
            L[4] = new JLabel("Date (Y-M-D h:m)");
            L[4].setBounds(300, 200, 200, 40);
            tf[3] = new JTextField();
            tf[3].setBounds(155, 250, 110, 25);
            tf[4] = new JTextField();
            tf[4].setBounds(325, 250, 110, 25);
            //

            int count = 0;
            try {
                ps = c.prepareStatement("Select count(*) from drivers_log ");
                rs = ps.executeQuery();
                if (rs.next()) {
                    count = rs.getInt(1);
                }
                String drivers[] = new String[count];
                ps = c.prepareStatement("Select user from drivers_log ");
                rs = ps.executeQuery();
                for (int i = 0; rs.next(); i++) {
                    drivers[i] = rs.getString("user");
                }
                L[5] = new JLabel("Driver");
                L[5].setBounds(110, 300, 100, 40);
                combo[0] = new JComboBox(drivers);
                combo[0].setBounds(90, 350, 100, 30);

                count = 0;
                ps = c.prepareStatement("Select count(Distinct type) from vehicles");
                rs = ps.executeQuery();
                if (rs.next()) {
                    count = rs.getInt(1);
                }
                String types[] = new String[count];
                ps = c.prepareStatement("SELECT DISTINCT type from vehicles ");
                rs = ps.executeQuery();
                for (int i = 0; rs.next(); i++) {
                    types[i] = rs.getString("type");
                }
                L[6] = new JLabel("Vehicle");
                L[6].setBounds(255, 300, 100, 40);
                combo[1] = new JComboBox(types);
                combo[1].setBounds(240, 350, 100, 30);

                count = 0;
                ps = c.prepareStatement("Select count(*) from vehicles where type= ?");
                ps.setString(1, (String) combo[1].getSelectedItem());
                rs = ps.executeQuery();
                if (rs.next()) {
                    count = rs.getInt(1);
                }
                String models[] = new String[count];
                ps = c.prepareStatement("SELECT model from vehicles where type= ?");
                ps.setString(1, (String) combo[1].getSelectedItem());
                rs = ps.executeQuery();
                for (int i = 0; rs.next(); i++) {
                    models[i] = rs.getString("model");
                }
                L[7] = new JLabel("Model");
                L[7].setBounds(405, 300, 100, 40);
                combo[2] = new JComboBox(models);
                combo[2].setBounds(390, 350, 100, 30);
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }

            //        
            L[8] = new JLabel("Type");
            L[8].setBounds(100, 410, 100, 40);
            L[8].setFont(new Font("", Font.BOLD, 22));
            rb[0] = new JRadioButton("One-way trip");
            rb[0].setBounds(180, 430, 150, 22);
            rb[1] = new JRadioButton("Round trip");
            rb[1].setBounds(350, 430, 150, 22);
            L[9] = new JLabel("Flavor");
            L[9].setBounds(100, 480, 100, 40);
            L[9].setFont(new Font("", Font.BOLD, 20));
            rb[2] = new JRadioButton("One-Stop");
            rb[2].setBounds(180, 500, 100, 22);
            rb[3] = new JRadioButton("Non-Stop");
            rb[3].setBounds(290, 500, 100, 22);
            rb[4] = new JRadioButton("Many Stops");
            rb[4].setBounds(400, 500, 150, 22);
            group[0] = new ButtonGroup();
            group[0].add(rb[0]);
            group[0].add(rb[1]);
            group[1] = new ButtonGroup();
            group[1].add(rb[2]);
            group[1].add(rb[3]);
            group[1].add(rb[4]);
            //Add to frame
            for (int i = 0; i < 3; i++) {
                b[i].setFocusable(false);
                b[i].setFont(new Font("Times New Roman", Font.BOLD, 25));
                b[i].setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
                b[i].addActionListener(this);
                f.add(b[i]);
                combo[i].addActionListener(this);
                f.add(combo[i]);
            }
            for (int i = 0; i < 5; i++) {
                rb[i].setFont(new Font("Times New Roman", Font.PLAIN, 20));
                rb[i].setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
                rb[i].addActionListener(this);

                rb[i].setFocusable(false);
                rb[i].setFont(new Font("Times New Roman", Font.ITALIC, 20));
                rb[i].setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
                rb[i].addActionListener(this);
                f.add(rb[i]);
                tf[i].setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
                tf[i].setFont(new Font("Times New Roman", Font.PLAIN, 16));
                f.add(tf[i]);
            }

            for (int i = 0; i < 10; i++) {
                L[i].setFont(new Font("Times New Roman", Font.BOLD, 20));
                f.add(L[i]);
            }

        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == b[0]) {
                add();
            } else if (e.getSource() == b[1]) {
                f.dispose();
                new Manager(name);
            } else if (e.getSource() == b[2]) {
                f.dispose();
            } else if (e.getSource() == combo[1]) {
                combo[2].removeAllItems();
                try {
                    ps = c.prepareStatement("SELECT model from vehicles where type= ?");
                    ps.setString(1, (String) combo[1].getSelectedItem());
                    rs = ps.executeQuery();
                    while (rs.next()) {
                        combo[2].addItem(rs.getString("model"));
                    }

                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }

            }

        }

        void add() {

            if (tf[0].getText().equals("")) {
                JOptionPane.showMessageDialog(null, "Please, Enter source for the trip");
            } else if (tf[1].getText().equals("")) {
                JOptionPane.showMessageDialog(null, "Please, Enter Destination for the trip");
            } else if (tf[2].getText().equals("") || !isDouble(tf[2].getText())) {
                tf[2].setText("");
                JOptionPane.showMessageDialog(null, "Please, Enter Valid hire for the trip");
            } else if (tf[3].getText().equals("") || !isDouble(tf[3].getText())) {
                tf[3].setText("");
                JOptionPane.showMessageDialog(null, "Please, Enter Valid distance for the trip");
            } else if (tf[4].getText().equals("")) {
                JOptionPane.showMessageDialog(null, "Please, Enter Date for the trip");
            } else if (!rb[0].isSelected() && !rb[1].isSelected()) {
                JOptionPane.showMessageDialog(null, "Please, Pick type of the trip");
            } else if (!rb[2].isSelected() && !rb[3].isSelected() && !rb[4].isSelected()) {
                JOptionPane.showMessageDialog(null, "Please, Pick flavor of the trip");
            } else {
                boolean check1 = true;
                Timestamp stamp = null;
                try {
                    String temp = tf[4].getText() + ":00";
                    SimpleDateFormat form = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    Date date = form.parse(temp);
                    stamp = new Timestamp(date.getTime());
                    if (stamp.before(after_day)) {
                        JOptionPane.showMessageDialog(null, "Please, Enter valid logic date");
                        check1 = false;
                    }
                } catch (ParseException ex) {
                    check1 = false;
                    JOptionPane.showMessageDialog(null, "Please, Enter valid form date ");
                }
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(stamp.getTime());
                calendar.add(Calendar.HOUR, -12);
                Timestamp stamp1 = new Timestamp(calendar.getTimeInMillis());
                calendar.add(Calendar.HOUR, 24);
                Timestamp stamp2 = new Timestamp(calendar.getTimeInMillis());
                boolean check2 = true;
                try {
                    ps = c.prepareStatement("Select * from trips where driver=? and date between ? and ?");
                    ps.setString(1, (String) combo[0].getSelectedItem());
                    ps.setTimestamp(2, stamp1);
                    ps.setTimestamp(3, stamp2);
                    rs = ps.executeQuery();
                    if (rs.next()) {
                        check2 = false;
                        JOptionPane.showMessageDialog(null, "Sorry, " + (String) combo[0].getSelectedItem() + " is busy on another trip at this time");
                    }
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());

                }
                boolean check3 = true;
                try {
                    ps = c.prepareStatement("Select * from trips where vehicle=? and model=? and date between ? and ?");
                    ps.setString(1, (String) combo[1].getSelectedItem());
                    ps.setString(2, (String) combo[2].getSelectedItem());
                    ps.setTimestamp(3, stamp1);
                    ps.setTimestamp(4, stamp2);
                    rs = ps.executeQuery();
                    if (rs.next()) {
                        check2 = false;
                        JOptionPane.showMessageDialog(null, "Sorry, " + (String) combo[1].getSelectedItem() + " " + (String) combo[2].getSelectedItem() + " is busy on another trip at this time");
                    }
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
                if (check1 && check2 && check3) {
                    try {
                        int seats = 0;
                        double price = 0;
                        String type = "", flavor = "";
                        if (rb[0].isSelected()) {
                            type = rb[0].getText();
                        } else {
                            type = rb[1].getText();
                        }

                        if (rb[2].isSelected()) {
                            flavor = rb[2].getText();
                        } else if (rb[3].isSelected()) {
                            flavor = rb[3].getText();
                        } else {
                            flavor = rb[4].getText();
                        }

                        ps = c.prepareStatement("Select * from vehicles where type=? and model=?");
                        ps.setString(1, (String) combo[1].getSelectedItem());
                        ps.setString(2, (String) combo[2].getSelectedItem());
                        rs = ps.executeQuery();
                        rs.next();
                        seats = rs.getInt("seats");
                        if (rb[0].isSelected()) {
                            price = Double.parseDouble(tf[2].getText()) * rs.getDouble("price");
                        } else {
                            price = 2 * 0.8 * Double.parseDouble(tf[2].getText()) * rs.getDouble("price");
                        }
                        ps = c.prepareStatement("Insert into trips(source,destination,distance,seats,date,type,flavor,vehicle,model,driver,hire,price)"
                                + " values(?,?,?,?,?,?,?,?,?,?,?,?)");
                        ps.setString(1, tf[0].getText());
                        ps.setString(2, tf[1].getText());
                        ps.setDouble(3, Double.parseDouble(tf[2].getText()));
                        ps.setDouble(4, seats);
                        ps.setTimestamp(5, stamp);
                        ps.setString(6, type);
                        ps.setString(7, flavor);
                        ps.setString(8, (String) combo[1].getSelectedItem());
                        ps.setString(9, (String) combo[2].getSelectedItem());
                        ps.setString(10, (String) combo[0].getSelectedItem());
                        ps.setDouble(11, Double.parseDouble(tf[3].getText()));
                        ps.setDouble(12, price);
                        ps.execute();
                        JOptionPane.showMessageDialog(null, "New trip has been added successfully");
                        ps = c.prepareStatement("select balance from drivers_log where user= ?");
                        ps.setString(1, (String) combo[0].getSelectedItem());
                        rs = ps.executeQuery();
                        rs.next();
                        double balance = rs.getDouble("balance");
                        ps = c.prepareStatement("update drivers_log set balance= ? where user= ?");
                        ps.setDouble(1, balance + Double.parseDouble(tf[3].getText()));
                        ps.setString(2, (String) combo[0].getSelectedItem());
                        ps.execute();
                        f.dispose();
                        new add_trip();
                    } catch (SQLException ex) {
                        JOptionPane.showMessageDialog(null, ex.getMessage());
                    }
                }
            }
        }

        boolean isDouble(String str) {
            try {
                Double.parseDouble(str);
                return true;
            } catch (NumberFormatException e) {
                return false;
            }
        }
    }

    private class remove_trip extends Database_connection implements ActionListener {

        JButton[] b = new JButton[3];
        JComboBox[] combo = new JComboBox[5];
        JLabel L[] = new JLabel[5];
        Date currentDate = new Date();
        Timestamp now = new Timestamp(currentDate.getTime());
        int id;

        public remove_trip() {
            f.add(l);
            // create objects
            b[0] = new JButton("Remove trip");
            b[0].setBackground(Color.PINK);
            b[0].setBounds(190, 570, 200, 50);
            b[1] = new JButton("Back");
            b[1].setBounds(330, 660, 150, 45);
            b[2] = new JButton("Exit");
            b[2].setBackground(Color.RED);
            b[2].setBounds(110, 660, 150, 45);
            //
            L[0] = new JLabel("Source");
            L[0].setBounds(100, 160, 110, 40);
            L[1] = new JLabel("Destination");
            L[1].setBounds(237, 160, 110, 40);
            L[2] = new JLabel("Date Time");
            L[2].setBounds(398, 160, 100, 40);
            L[3] = new JLabel("Vehicle");
            L[3].setBounds(145, 300, 100, 40);
            L[4] = new JLabel("Model");
            L[4].setBounds(350, 300, 100, 40);

            combo[0] = new JComboBox();
            combo[0].setBounds(65, 210, 140, 25);
            combo[1] = new JComboBox();
            combo[1].setBounds(225, 210, 140, 25);
            combo[2] = new JComboBox();
            combo[2].setBounds(385, 210, 140, 25);
            combo[3] = new JComboBox();
            combo[3].setBounds(120, 350, 140, 25);
            combo[4] = new JComboBox();
            combo[4].setBounds(320, 350, 140, 25);

            try {
                ps = c.prepareStatement("Select distinct source from trips where date> ?");
                ps.setTimestamp(1, now);
                rs = ps.executeQuery();
                while (rs.next()) {
                    combo[0].addItem(rs.getString("source"));
                }
                ps = c.prepareStatement("Select distinct destination from trips where source=? and date> ?");
                ps.setString(1, (String) combo[0].getSelectedItem());
                ps.setTimestamp(2, now);
                rs = ps.executeQuery();
                while (rs.next()) {
                    combo[1].addItem(rs.getString("destination"));
                }
                ps = c.prepareStatement("Select distinct date from trips where source=? and destination=? and date >?");
                ps.setString(1, (String) combo[0].getSelectedItem());
                ps.setString(2, (String) combo[1].getSelectedItem());
                ps.setTimestamp(3, now);
                rs = ps.executeQuery();
                while (rs.next()) {
                    combo[2].addItem(rs.getString("date"));
                }

                SimpleDateFormat form = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                Date date = null;
                Timestamp stamp = null;
                if (combo[0].getSelectedItem() != null) {
                    try {
                        date = form.parse((String) combo[2].getSelectedItem());
                    } catch (ParseException ex) {
                        JOptionPane.showMessageDialog(null, ex.getMessage());
                    }
                    stamp = new Timestamp(date.getTime());
                }
                ps = c.prepareStatement("SELECT DISTINCT vehicle FROM trips WHERE source=? AND destination=? and date=?");
                ps.setString(1, (String) combo[0].getSelectedItem());
                ps.setString(2, (String) combo[1].getSelectedItem());
                ps.setTimestamp(3, stamp);
                rs = ps.executeQuery();
                while (rs.next()) {
                    combo[3].addItem(rs.getString("vehicle"));
                }
                ps = c.prepareStatement("SELECT DISTINCT model FROM trips WHERE source=? AND destination=? and date=? and vehicle=?");
                ps.setString(1, (String) combo[0].getSelectedItem());
                ps.setString(2, (String) combo[1].getSelectedItem());
                ps.setTimestamp(3, stamp);
                ps.setString(4, (String) combo[3].getSelectedItem());
                rs = ps.executeQuery();
                while (rs.next()) {
                    combo[4].addItem(rs.getString("model"));
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }

            for (int i = 0; i < 5; i++) {
                if (i < 3) {
                    b[i].setFocusable(false);
                    b[i].setFont(new Font("Times New Roman", Font.BOLD, 25));
                    b[i].setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
                    b[i].addActionListener(this);
                    f.add(b[i]);
                }
                L[i].setFont(new Font("", Font.BOLD, 20));
                combo[i].addActionListener(this);
                f.add(L[i]);
                f.add(combo[i]);
            }

        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == b[0]) {
                remove();
            } else if (e.getSource() == b[1]) {
                f.dispose();
                new Manager(name);
            } else if (e.getSource() == b[2]) {
                f.dispose();
            } else if (e.getSource() == combo[0]) {
                for (int i = 1; i < 5; i++) {
                    combo[i].removeActionListener(this);
                    combo[i].removeAllItems();
                }

                try {
                    ps = c.prepareStatement("Select distinct destination from trips where source=? and date >?");
                    ps.setString(1, (String) combo[0].getSelectedItem());
                    ps.setTimestamp(2, now);
                    rs = ps.executeQuery();
                    while (rs.next()) {
                        combo[1].addItem(rs.getString("destination"));
                    }
                    ps = c.prepareStatement("Select distinct date from trips where source=? and destination=? and date>?");
                    ps.setString(1, (String) combo[0].getSelectedItem());
                    ps.setString(2, (String) combo[1].getSelectedItem());
                    ps.setTimestamp(3, now);
                    rs = ps.executeQuery();
                    while (rs.next()) {
                        combo[2].addItem(rs.getString("date"));
                    }
                    SimpleDateFormat form = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    Date date = null;
                    Timestamp stamp = null;
                    if (combo[0].getSelectedItem() != null) {
                        try {
                            date = form.parse(
                                    (String) combo[2].getSelectedItem());
                        } catch (ParseException ex) {
                            JOptionPane.showMessageDialog(null, ex.getMessage());
                        }
                        stamp = new Timestamp(date.getTime());
                    }
                    ps = c.prepareStatement("SELECT DISTINCT vehicle FROM trips WHERE source=? AND destination=? and date=?");
                    ps.setString(1, (String) combo[0].getSelectedItem());
                    ps.setString(2, (String) combo[1].getSelectedItem());
                    ps.setTimestamp(3, stamp);
                    rs = ps.executeQuery();
                    while (rs.next()) {
                        combo[3].addItem(rs.getString("vehicle"));
                    }
                    ps = c.prepareStatement("SELECT DISTINCT model FROM trips WHERE source=? AND destination=? and date=? and vehicle=?");
                    ps.setString(1, (String) combo[0].getSelectedItem());
                    ps.setString(2, (String) combo[1].getSelectedItem());
                    ps.setTimestamp(3, stamp);
                    ps.setString(4, (String) combo[3].getSelectedItem());
                    rs = ps.executeQuery();
                    while (rs.next()) {
                        combo[4].addItem(rs.getString("model"));
                    }
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
                for (int i = 1; i < 5; i++) {

                    combo[i].addActionListener(this);
                }

            } else if (e.getSource() == combo[1]) {
                try {
                    for (int i = 2; i < 5; i++) {
                        combo[i].removeActionListener(this);
                        combo[i].removeAllItems();
                    }

                    ps = c.prepareStatement("Select distinct date from trips where source=? and destination=?");
                    ps.setString(1, (String) combo[0].getSelectedItem());
                    ps.setString(2, (String) combo[1].getSelectedItem());
                    rs = ps.executeQuery();
                    while (rs.next()) {
                        combo[2].addItem(rs.getString("date"));
                    }
                    SimpleDateFormat form = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    Date date = null;
                    Timestamp stamp = null;
                    if (combo[0].getSelectedItem() != null) {
                        try {
                            date = form.parse((String) combo[2].getSelectedItem());
                        } catch (ParseException ex) {
                            JOptionPane.showMessageDialog(null, ex.getMessage());
                        }
                        stamp = new Timestamp(date.getTime());
                    }
                    ps = c.prepareStatement("SELECT DISTINCT vehicle FROM trips WHERE source=? AND destination=? and date=?");
                    ps.setString(1, (String) combo[0].getSelectedItem());
                    ps.setString(2, (String) combo[1].getSelectedItem());
                    ps.setTimestamp(3, stamp);
                    rs = ps.executeQuery();
                    while (rs.next()) {
                        combo[3].addItem(rs.getString("vehicle"));
                    }
                    ps = c.prepareStatement("SELECT DISTINCT model FROM trips WHERE source=? AND destination=? and date=? and vehicle=?");
                    ps.setString(1, (String) combo[0].getSelectedItem());
                    ps.setString(2, (String) combo[1].getSelectedItem());
                    ps.setTimestamp(3, stamp);
                    ps.setString(4, (String) combo[3].getSelectedItem());
                    rs = ps.executeQuery();
                    while (rs.next()) {
                        combo[4].addItem(rs.getString("model"));
                    }

                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
                for (int i = 2; i < 5; i++) {
                    combo[i].addActionListener(this);
                }
            } else if (e.getSource() == combo[2]) {
                try {
                    for (int i = 3; i < 5; i++) {
                        combo[i].removeActionListener(this);
                        combo[i].removeAllItems();
                    }

                    SimpleDateFormat form = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    Date date = null;
                    Timestamp stamp = null;
                    if (combo[0].getSelectedItem() != null) {
                        try {
                            date = form.parse((String) combo[2].getSelectedItem());
                        } catch (ParseException ex) {
                            JOptionPane.showMessageDialog(null, ex.getMessage());
                        }
                        stamp = new Timestamp(date.getTime());
                    }
                    ps = c.prepareStatement("SELECT DISTINCT vehicle FROM trips WHERE source=? AND destination=? and date=?");
                    ps.setString(1, (String) combo[0].getSelectedItem());
                    ps.setString(2, (String) combo[1].getSelectedItem());
                    ps.setTimestamp(3, stamp);
                    rs = ps.executeQuery();
                    while (rs.next()) {
                        combo[3].addItem(rs.getString("vehicle"));
                    }
                    ps = c.prepareStatement("SELECT DISTINCT model FROM trips WHERE source=? AND destination=? and date=? and vehicle=?");
                    ps.setString(1, (String) combo[0].getSelectedItem());
                    ps.setString(2, (String) combo[1].getSelectedItem());
                    ps.setTimestamp(3, stamp);
                    ps.setString(4, (String) combo[3].getSelectedItem());
                    rs = ps.executeQuery();
                    while (rs.next()) {
                        combo[4].addItem(rs.getString("model"));
                    }

                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
                for (int i = 2; i < 5; i++) {
                    combo[i].addActionListener(this);
                }
            } else if (e.getSource() == combo[3]) {
                try {
                    combo[4].removeAllItems();
                    SimpleDateFormat form = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    Date date = null;
                    try {
                        date = form.parse((String) combo[2].getSelectedItem());
                    } catch (ParseException ex) {
                        JOptionPane.showMessageDialog(null, ex.getMessage());
                    }
                    Timestamp stamp = new Timestamp(date.getTime());
                    ps = c.prepareStatement("SELECT DISTINCT model FROM trips WHERE source=? AND destination=? and date=? and vehicle=?");
                    ps.setString(1, (String) combo[0].getSelectedItem());
                    ps.setString(2, (String) combo[1].getSelectedItem());
                    ps.setTimestamp(3, stamp);
                    ps.setString(4, (String) combo[3].getSelectedItem());
                    rs = ps.executeQuery();
                    while (rs.next()) {
                        combo[4].addItem(rs.getString("model"));
                    }
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }

            }
        }

        void remove() {
            if (combo[0].getSelectedItem() == null) {
                JOptionPane.showMessageDialog(null, "There is no trip to remove!");
            } else {
                try {

                    SimpleDateFormat form = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    Date date = null;
                    Timestamp stamp = null;
                    if (combo[0].getSelectedItem() != null) {
                        try {
                            date = form.parse((String) combo[2].getSelectedItem());
                        } catch (ParseException ex) {
                            JOptionPane.showMessageDialog(null, ex.getMessage());
                        }
                        stamp = new Timestamp(date.getTime());
                    }
                    double hire = 0, balance = 0, price = 0;
                    String driver = null, passenger = null;
                    ps = c.prepareStatement("select * from trips where source=? and destination=? and vehicle=? and model=? and date=?");
                    ps.setString(1, (String) combo[0].getSelectedItem());
                    ps.setString(2, (String) combo[1].getSelectedItem());
                    ps.setString(3, (String) combo[3].getSelectedItem());
                    ps.setString(4, (String) combo[4].getSelectedItem());
                    ps.setTimestamp(5, stamp);
                    rs = ps.executeQuery();
                    if (rs.next()) {
                        driver = rs.getString("driver");
                        hire = rs.getDouble("hire");
                        price = rs.getDouble("price");
                        id = rs.getInt("id");
                    }
                    ps = c.prepareStatement("select passenger from tickets where trip_id=?");
                    ps.setInt(1, id);
                    rs = ps.executeQuery();
                    while (rs.next()) {
                        passenger = rs.getString("passenger"); //id , price 
                        ps = c.prepareStatement("delete from tickets where passenger=? and trip_id=?");
                        ps.setString(1, passenger);
                        ps.setInt(2, id);
                        ps.execute();

                        ps = c.prepareStatement("select balance from passengers_log where user=?");
                        ps.setString(1, passenger);
                        rs = ps.executeQuery();
                        rs.next();
                        balance = rs.getDouble("balance");

                        ps = c.prepareStatement("update passengers_log set balance=? where user=?");
                        ps.setDouble(1, balance + price);
                        ps.setString(2, passenger);
                        ps.execute();

                        ps = c.prepareStatement("select passenger from tickets where trip_id=?");
                        ps.setInt(1, id);
                        rs = ps.executeQuery();
                    }

                    ps = c.prepareStatement("select balance from drivers_log where user=?");
                    ps.setString(1, driver);
                    rs = ps.executeQuery();
                    if (rs.next()) {
                        balance = rs.getDouble("balance") - hire;
                    }
                    ps = c.prepareStatement("update drivers_log set balance=? where user=?");
                    ps.setDouble(1, balance);
                    ps.setString(2, driver);
                    ps.execute();

                    ps = c.prepareStatement("delete from trips where source=? and destination=? and vehicle=? and model=? and date=?");
                    ps.setString(1, (String) combo[0].getSelectedItem());
                    ps.setString(2, (String) combo[1].getSelectedItem());
                    ps.setString(3, (String) combo[3].getSelectedItem());
                    ps.setString(4, (String) combo[4].getSelectedItem());
                    ps.setTimestamp(5, stamp);
                    ps.execute();
                    f.dispose();
                    new remove_trip();
                    JOptionPane.showMessageDialog(null, "Trip has been deletes Successfully");

                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        }

    }

    private class add_vehicle extends Database_connection implements ActionListener, KeyListener {

        int seats = 0;
        String type = "";
        JRadioButton rb[] = new JRadioButton[7];
        JButton[] b = new JButton[3];
        JLabel l1 = new JLabel("Vehicle type");
        JLabel l2 = new JLabel("Vehicle model");
        JLabel l3 = new JLabel("Vehicle Seats");
        JLabel l4 = new JLabel("Pricer for kilometer");
        JTextField tf1 = new JTextField();
        JTextField tf2 = new JTextField();
        ButtonGroup group = new ButtonGroup();
        ButtonGroup group1 = new ButtonGroup();

        public add_vehicle() {
            f.add(l);
            b[0] = new JButton("Add Vehicle");
            b[0].setBackground(Color.GREEN);
            b[0].setBounds(190, 550, 200, 45);
            b[1] = new JButton("Back");
            b[1].setBounds(330, 630, 150, 45);
            b[2] = new JButton("Exit");
            b[2].setBackground(Color.RED);
            b[2].setBounds(110, 630, 150, 45);

            l1.setBounds(210, 130, 300, 40);
            l1.setFont(new Font("Times New Roman", Font.PLAIN, 28));
            l2.setBounds(200, 230, 300, 40);
            l2.setFont(new Font("Times New Roman", Font.PLAIN, 28));
            tf1.setBounds(185, 280, 200, 30);
            tf1.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
            tf1.setFont(new Font("Times New Roman", Font.ITALIC, 18));
            tf1.addKeyListener(this);

            l3.setBounds(200, 420, 300, 40);
            l3.setFont(new Font("Times New Roman", Font.PLAIN, 28));
            rb[0] = new JRadioButton("20");
            rb[0].setBounds(135, 470, 50, 20);
            rb[1] = new JRadioButton("30");
            rb[1].setBounds(215, 470, 50, 20);
            rb[2] = new JRadioButton("40");
            rb[2].setBounds(295, 470, 50, 20);
            rb[3] = new JRadioButton("50");
            rb[3].setBounds(375, 470, 50, 20);

            rb[4] = new JRadioButton("Bus");
            rb[4].setBounds(110, 188, 110, 20);
            rb[5] = new JRadioButton("Minibus");
            rb[5].setBounds(220, 188, 110, 20);
            rb[6] = new JRadioButton("Limousine");
            rb[6].setBounds(370, 188, 150, 20);

            l4.setBounds(185, 320, 300, 40);
            l4.setFont(new Font("Times New Roman", Font.PLAIN, 26));
            tf2.setBounds(185, 370, 200, 30);
            tf2.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
            tf2.setFont(new Font("Times New Roman", Font.ITALIC, 18));
            tf2.addKeyListener(this);

            for (int i = 0; i < 4; i++) {
                rb[i].setFocusable(false);
                rb[i].setFont(new Font("Times New Roman", Font.ITALIC, 25));
                rb[i].setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
                rb[i].addActionListener(this);
                rb[i].addKeyListener(this);
                group.add(rb[i]);
                f.add(rb[i]);
            }
            for (int i = 4; i < 7; i++) {
                rb[i].setFocusable(false);
                rb[i].setFont(new Font("Times New Roman", Font.ITALIC, 25));
                rb[i].setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
                rb[i].addActionListener(this);
                rb[i].addKeyListener(this);
                group1.add(rb[i]);
                f.add(rb[i]);
            }
            for (int i = 0; i < 3; i++) {
                b[i].setFocusable(false);
                b[i].setFont(new Font("Times New Roman", Font.BOLD, 25));
                b[i].setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
                b[i].addActionListener(this);
                f.add(b[i]);
            }

            f.add(l1);
            f.add(l2);
            f.add(l3);
            f.add(tf1);
            f.add(l4);
            f.add(tf2);
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == b[0]) {
                add();
            } else if (e.getSource() == b[1]) {
                new Manager(name);
                f.dispose();
            } else if (e.getSource() == b[2]) {
                f.dispose();
            } else if (e.getSource() == rb[0]) {
                seats = 20;
            } else if (e.getSource() == rb[1]) {
                seats = 30;
            } else if (e.getSource() == rb[2]) {
                seats = 40;
            } else if (e.getSource() == rb[3]) {
                seats = 50;
            } else if (e.getSource() == rb[4]) {
                type = "Bus";
            } else if (e.getSource() == rb[5]) {
                type = "Minibus";
            } else if (e.getSource() == rb[6]) {
                type = "Limousine";
            }
        }

        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                add();
            }
        }

        void add() {
            if (type.equals("")) {
                JOptionPane.showMessageDialog(null, "Please, Enter Vehicle type");
            } else if (tf1.getText().equals("")) {
                JOptionPane.showMessageDialog(null, "Please, Enter Vehicle model");
            } else if (tf2.getText().equals("")) {
                JOptionPane.showMessageDialog(null, "Please, Enter Kilometer's price");
            } else if (!rb[0].isSelected() && !rb[1].isSelected() && !rb[2].isSelected() && !rb[3].isSelected()) {
                JOptionPane.showMessageDialog(null, "Please, Pick Seats' number");
            } else {
                if (!check_model(tf1.getText())) {
                    tf1.setText("");
                    JOptionPane.showMessageDialog(null, "Please, Enter valid model");
                } else if (!check_price(tf2.getText())) {
                    tf2.setText("");
                    JOptionPane.showMessageDialog(null, "Please, Enter valid price");
                } else {
                    try {
                        ps = c.prepareStatement("Select * from vehicles where type=? and model =? ");
                        ps.setString(1, type);
                        ps.setInt(2, Integer.parseInt(tf1.getText()));
                        rs = ps.executeQuery();
                        if (!rs.next()) {
                            ps = c.prepareStatement("insert into vehicles(type,model,seats,price) values(?,?,?,?)");
                            ps.setString(1, type);
                            ps.setString(2, tf1.getText());
                            ps.setInt(3, seats);
                            ps.setDouble(4, Double.parseDouble(tf2.getText()));
                            ps.execute();
                            JOptionPane.showMessageDialog(null, "Vehicle has been added Successfully");
                            f.dispose();
                            new add_vehicle();
                        } else {
                            JOptionPane.showMessageDialog(null, "This vehicle exists already");
                        }

                    } catch (SQLException e) {
                        JOptionPane.showMessageDialog(null, e.getMessage());
                    }
                }
            }

        }

        boolean check_model(String x) {
            boolean check = true;
            if (x.length() == 4) {
                for (int i = 0; i < 4; i++) {
                    if (x.charAt(i) <= '9' && x.charAt(i) >= '0') {
                        continue;
                    } else {
                        return false;
                    }
                }
            } else {
                return false;
            }
            if (Integer.parseInt(x) >= 1990 && Integer.parseInt(x) <= LocalDate.now().getYear()) {
                return true;
            }
            return false;
        }

        boolean check_price(String x) {
            try {
                Double.parseDouble(x);
                return true;
            } catch (NumberFormatException e) {
                return false;
            }

        }

        @Override
        public void keyTyped(KeyEvent e) {
        }

        @Override
        public void keyReleased(KeyEvent e) {
        }
    }

    private class remove_vehicle extends Database_connection implements ActionListener {

        JButton[] b = new JButton[3];
        JComboBox[] combo = new JComboBox[2];
        JLabel L[] = new JLabel[2];
        Timestamp now = new Timestamp(System.currentTimeMillis());

        public remove_vehicle() {
            f.add(l);
            b[0] = new JButton("Remove trip");
            b[0].setBackground(Color.PINK);
            b[0].setBounds(190, 570, 200, 50);
            b[1] = new JButton("Back");
            b[1].setBounds(330, 660, 150, 45);
            b[2] = new JButton("Exit");
            b[2].setBackground(Color.RED);
            b[2].setBounds(110, 660, 150, 45);
            //
            L[0] = new JLabel("Type");
            L[0].setBounds(250, 140, 110, 40);
            L[1] = new JLabel("Model");
            L[1].setBounds(250, 280, 110, 40);

            combo[0] = new JComboBox();
            combo[0].setBounds(210, 190, 150, 25);
            combo[1] = new JComboBox();
            combo[1].setBounds(210, 330, 150, 25);
            try {
                ps = c.prepareStatement("Select distinct type from vehicles");
                rs = ps.executeQuery();
                while (rs.next()) {
                    combo[0].addItem(rs.getString("type"));
                }
                ps = c.prepareStatement("Select distinct model from vehicles where type=?");
                ps.setString(1, (String) combo[0].getSelectedItem());
                rs = ps.executeQuery();
                while (rs.next()) {
                    combo[1].addItem(rs.getString("model"));
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
            for (int i = 0; i < 2; i++) {
                b[i].setFocusable(false);
                b[i].setFont(new Font("Times New Roman", Font.BOLD, 25));
                b[i].setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
                b[i].addActionListener(this);
                f.add(b[i]);
                L[i].setFont(new Font("", Font.BOLD, 20));
                combo[i].addActionListener(this);
                f.add(L[i]);
                f.add(combo[i]);
            }
            b[2].setFocusable(false);
            b[2].setFont(new Font("Times New Roman", Font.BOLD, 25));
            b[2].setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
            b[2].addActionListener(this);
            f.add(b[2]);

        }

        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == b[0]) {
                remove();
            } else if (e.getSource() == b[1]) {
                f.dispose();
                new Manager(name);
            } else if (e.getSource() == b[2]) {
                f.dispose();
            } else if (e.getSource() == combo[0]) {
                combo[1].removeAllItems();
                try {
                    ps = c.prepareStatement("Select distinct model from vehicles where type=?");
                    ps.setString(1, (String) combo[0].getSelectedItem());
                    rs = ps.executeQuery();
                    while (rs.next()) {
                        combo[1].addItem(rs.getString("model"));
                    }
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }

            }
        }

        void remove() {
            boolean check = true;
            try {
                ps = c.prepareStatement("select * from trips where vehicle=? and model=? and date>?");
                ps.setString(1, (String) combo[0].getSelectedItem());
                ps.setString(2, (String) combo[1].getSelectedItem());
                ps.setTimestamp(3, now);
                rs = ps.executeQuery();
                if (rs.next()) {
                    JOptionPane.showMessageDialog(null, "Sorry, This Vehicle has trips already");
                    check = false;
                }

            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
            if (check) {
                try {
                    ps = c.prepareStatement("delete from vehicles where type=? and model=?");
                    ps.setString(1, (String) combo[0].getSelectedItem());
                    ps.setString(2, (String) combo[1].getSelectedItem());
                    ps.execute();
                    if (combo[0].getSelectedItem() == null || combo[1].getSelectedItem() == null) {
                        JOptionPane.showMessageDialog(null, "Please, pick Vehicle to remove");
                    } else {
                        JOptionPane.showMessageDialog(null, combo[0].getSelectedItem() + " " + combo[1].getSelectedItem() + " has been deleted successfully");
                    }
                    f.dispose();
                    new remove_vehicle();
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        }

    }

    private class review extends Database_connection implements ActionListener {

        String table_name;
        String line1[];//database
        String line2[];//table
        String data[][];
        JTable table;
        JScrollPane sp;
        JButton b[] = new JButton[2];

        public review(String table_name, String line1[], String line2[], String order) {
            this.table_name = table_name;
            this.line1 = line1;
            this.line2 = line2;
            f.add(l);
            b[0] = new JButton("Exit");
            b[0].setBackground(Color.RED);
            b[0].setBounds(120, 630, 150, 50);
            b[1] = new JButton("Back");
            b[1].setBounds(330, 630, 150, 50);
            for (int i = 0; i < 2; i++) {
                b[i].setFocusable(false);
                b[i].setFont(new Font("Times New Roman", Font.BOLD, 22));
                b[i].setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
                b[i].addActionListener(this);
                f.add(b[i]);
            }
            try {
                int count = 0;
                ps = c.prepareStatement("Select count(*) from " + table_name);
                rs = ps.executeQuery();
                if (rs.next()) {
                    count = rs.getInt(1);
                }
                data = new String[count][line2.length];
                ps = c.prepareStatement("Select * from " + table_name);
                rs = ps.executeQuery();
                for (int i = 0; rs.next(); i++) {
                    data[i][0] = "" + (i + 1);
                    for (int j = 0; j < line1.length; j++) {
                        data[i][j + 1] = rs.getString(line1[j]);
                    }
                }
                table = new JTable(data, line2);
                sp = new JScrollPane(table);
                sp.setBounds(20, 100, 550, 500);

            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
            f.add(sp);
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == b[0]) {
                f.dispose();
            } else if (e.getSource() == b[1]) {
                f.dispose();
                new Manager(name);
            }
        }
    }

    private class review_trips extends Database_connection implements ActionListener {

        JLabel l1 = new JLabel("Current Trips");
        JLabel l2 = new JLabel("Compeleted Trips");
        DefaultTableModel model = new DefaultTableModel(new String[]{"", "From", "TO", "Seats", "Type", "Driver", "Hire", "Vehicle", "Price", "Date"}, 0);
        JTable table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);
        DefaultTableModel model1 = new DefaultTableModel(new String[]{"", "From", "TO", "Seats", "Type", "Driver", "Hire", "Vehicle", "Price", "Date"}, 0);
        JTable table1 = new JTable(model1);
        JScrollPane sp1 = new JScrollPane(table1);
        Timestamp now = new Timestamp(System.currentTimeMillis());
        JButton b[] = new JButton[2];

        public review_trips() {
            f.add(l);
            b[0] = new JButton("Exit");
            b[0].setBackground(Color.RED);
            b[0].setBounds(120, 630, 150, 50);
            b[1] = new JButton("Back");
            b[1].setBounds(330, 630, 150, 50);
            for (int i = 0; i < 2; i++) {
                b[i].setFocusable(false);
                b[i].setFont(new Font("Times New Roman", Font.BOLD, 22));
                b[i].setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
                b[i].addActionListener(this);
                f.add(b[i]);
            }
            try {
                int j = 0, k = 0;
                ps = c.prepareStatement("Select * from trips order by date Desc");
                rs = ps.executeQuery();
                while (rs.next()) {
                    Timestamp stamp = rs.getTimestamp("date");
                    if (stamp.after(now)) {
                        model.addRow(new Object[]{++j, rs.getString("source"), rs.getString("destination"), rs.getInt("seats"), rs.getString("type"),
                            rs.getString("driver"), rs.getDouble("hire"), rs.getString("vehicle"), rs.getString("price"), rs.getString("date")});
                    } else {
                        model1.addRow(new Object[]{++k, rs.getString("source"), rs.getString("destination"), rs.getInt("seats"), rs.getString("type"),
                            rs.getString("driver"), rs.getDouble("hire"), rs.getString("vehicle"), rs.getString("price"), rs.getString("date")});
                    }
                }

                l1.setFont(new Font("", Font.PLAIN, 22));
                l1.setBounds(230, 90, 200, 50);
                sp.setBounds(20, 150, 550, 200);
                l2.setFont(new Font("", Font.PLAIN, 22));
                l2.setBounds(215, 345, 200, 50);
                sp1.setBounds(20, 400, 550, 200);
                f.add(sp);
                f.add(sp1);
                f.add(l1);
                f.add(l2);
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
            f.add(sp);
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == b[0]) {
                f.dispose();
            } else if (e.getSource() == b[1]) {
                f.dispose();
                new Manager(name);
            }
        }
    }

}
