package bus;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.table.TableColumnModel;

public class Passenger extends Database_connection implements ActionListener {

    JLabel l;
    String name;
    JButton[] b = new JButton[6];
    JPanel p = new JPanel();

    public Passenger(String name) {
        super();
        this.name = name;
        l = new JLabel("         Welcome Mr. " + name);
        l.setFont(new Font("Times New Roman", Font.ITALIC, 23));
        l.setBorder(BorderFactory.createBevelBorder(1, Color.GRAY, Color.YELLOW));
        l.setBounds(140, 50, 300, 30);
        b[0] = new JButton("New order");
        b[1] = new JButton("Cancel trip");
        b[2] = new JButton("Review my trips");
        b[3] = new JButton("Recharge");
        b[4] = new JButton("Back");
        b[5] = new JButton("Exit");
        b[5].setBackground(Color.red);
        p.setLayout(new GridLayout(6, 1, 15, 35));
        p.setBounds(200, 120, 200, 600);
        for (int i = 0; i < 6; i++) {
            b[i].setFocusable(false);
            b[i].setFont(new Font("Times New Roman", Font.BOLD, 25));
            b[i].setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
            b[i].addActionListener(this);
            p.add(b[i]);
        }
        f.add(p);
        f.add(l);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b[0]) {
            f.dispose();
            new Order(name);
        } else if (e.getSource() == b[1]) {
            f.dispose();
            new Cancel(name);
        } else if (e.getSource() == b[2]) {
            f.dispose();
            new Review(name);
        } else if (e.getSource() == b[3]) {
            f.dispose();
            new Recharge(name, l);
        } else if (e.getSource() == b[4]) {
            f.dispose();
            new Login("Passenger");
        } else if (e.getSource() == b[5]) {
            f.dispose();
        }
    }

    private class Order extends Database_connection implements ActionListener {

        DefaultTableModel model = new DefaultTableModel(new String[]{"", "Trip", "Date", "Vehicle", "Price"}, 0);
        JTable table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);
        JTextField tf = new JTextField();
        JButton b[] = new JButton[5];
        JLabel L[] = new JLabel[4];
        JComboBox combo[] = new JComboBox[3];
        Timestamp now = new Timestamp(System.currentTimeMillis());
        String Arrow = "\u2192";
        Timestamp stamp = null;
//trip , date ,vehicle

        public Order(String name) {
            f.add(l);
            b[0] = new JButton(" Confirm Order");
            b[0].setBackground(Color.GREEN);
            b[0].setBounds(210, 620, 170, 45);
            b[1] = new JButton("Back");
            b[1].setBounds(330, 700, 150, 45);
            b[2] = new JButton("Exit");
            b[2].setBackground(Color.RED);
            b[2].setBounds(110, 700, 150, 45);

            b[3] = new JButton("Add");
            b[3].setBackground(Color.YELLOW);
            b[3].setBounds(20, 620, 150, 45);
            b[4] = new JButton("Remove");
            b[4].setBackground(Color.PINK);
            b[4].setBounds(420, 620, 150, 45);
            sp.setBounds(20, 100, 550, 300);;
            L[0] = new JLabel("Total Price");
            L[0].setBounds(335, 400, 110, 35);
            L[0].setFont(new Font("", Font.PLAIN, 18));
            tf.setBounds(440, 408, 130, 20);
            tf.setFont(new Font("", Font.PLAIN, 17));
            tf.setEditable(false);
            tf.setText("0.00");
            tf.setHorizontalAlignment(JTextField.CENTER);
            tf.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
            f.add(sp);
            f.add(tf);
            f.add(L[0]);

            L[1] = new JLabel("Destination");
            L[1].setBounds(75, 440, 110, 35);
            combo[0] = new JComboBox();
            combo[0].setBounds(60, 480, 140, 25);

            L[2] = new JLabel("Date");
            L[2].setBounds(270, 440, 110, 35);
            combo[1] = new JComboBox();
            combo[1].setBounds(230, 480, 140, 25);

            L[3] = new JLabel("Vehicle");
            L[3].setBounds(430, 440, 110, 35);
            combo[2] = new JComboBox();
            combo[2].setBounds(400, 480, 140, 25);

            try {
                int count = 0;
                ps = c.prepareStatement("Select count(*) from trips where date> ?");
                ps.setTimestamp(1, now);
                rs = ps.executeQuery();
                rs.next();
                count = rs.getInt(1);

                if (count > 0) {
                    ps = c.prepareStatement("Select distinct concat(source ,?, destination) as way from trips where date> ?");
                    ps.setString(1, " " + Arrow + " ");
                    ps.setTimestamp(2, now);
                    rs = ps.executeQuery();
                    while (rs.next()) {
                        combo[0].addItem(rs.getString("way"));
                    }
                    ps = c.prepareStatement("Select distinct date from trips where date> ? and concat(source ,?, destination) =?");
                    ps.setTimestamp(1, now);
                    ps.setString(2, " " + Arrow + " ");
                    ps.setString(3, (String) combo[0].getSelectedItem());
                    rs = ps.executeQuery();
                    while (rs.next()) {
                        combo[1].addItem(rs.getString("date"));
                    }
                    try {
                        SimpleDateFormat form = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                        Date date = form.parse((String) combo[1].getSelectedItem());
                        stamp = new Timestamp(date.getTime());
                    } catch (ParseException ex) {
                        JOptionPane.showMessageDialog(null, ex.getMessage());
                    }

                    ps = c.prepareStatement("Select distinct concat(vehicle,' ',model) as total from trips where date= ? and concat(source ,?, destination) =?");
                    ps.setTimestamp(1, stamp);
                    ps.setString(2, " " + Arrow + " ");
                    ps.setString(3, (String) combo[0].getSelectedItem());
                    rs = ps.executeQuery();
                    while (rs.next()) {
                        combo[2].addItem(rs.getString("total"));
                    }
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }

            for (int i = 0; i < 5; i++) {
                b[i].setFocusable(false);
                b[i].setFont(new Font("Times New Roman", Font.BOLD, 22));
                b[i].setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
                b[i].addActionListener(this);
                f.add(b[i]);
                if (i < 3) {
                    L[i + 1].setFont(new Font("", Font.BOLD, 18));
                    combo[i].addActionListener(this);
                    f.add(L[i + 1]);
                    f.add(combo[i]);
                }
            }

        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == b[0]) {
                confirm();
            } else if (e.getSource() == b[1]) {
                f.dispose();
                new Passenger(name);
            } else if (e.getSource() == b[2]) {
                f.dispose();
            } else if (e.getSource() == b[3]) {
                add();
            } else if (e.getSource() == b[4]) {
                remove();
            } else if (e.getSource() == combo[0]) {
                for (int i = 1; i < 3; i++) {
                    combo[i].removeActionListener(this);
                    combo[i].removeAllItems();
                }
                try {
                    ps = c.prepareStatement("Select distinct date from trips where date> ? and concat(source ,?, destination) =?");
                    ps.setTimestamp(1, now);
                    ps.setString(2, " " + Arrow + " ");
                    ps.setString(3, (String) combo[0].getSelectedItem());
                    rs = ps.executeQuery();
                    while (rs.next()) {
                        combo[1].addItem(rs.getString("date"));
                    }
                    try {
                        SimpleDateFormat form = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                        Date date = form.parse((String) combo[1].getSelectedItem());
                        stamp = new Timestamp(date.getTime());
                    } catch (ParseException ex) {
                        JOptionPane.showMessageDialog(null, ex.getMessage());
                    }

                    ps = c.prepareStatement("Select distinct concat(vehicle,' ',model) as total from trips where date= ? and concat(source ,?, destination) =?");
                    ps.setTimestamp(1, stamp);
                    ps.setString(2, " " + Arrow + " ");
                    ps.setString(3, (String) combo[0].getSelectedItem());
                    rs = ps.executeQuery();
                    while (rs.next()) {
                        combo[2].addItem(rs.getString("total"));
                    }
                    for (int i = 1; i < 3; i++) {
                        combo[i].addActionListener(this);
                    }
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            } else if (e.getSource() == combo[1]) {
                combo[2].removeAllItems();
                try {
                    try {
                        SimpleDateFormat form = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                        Date date = form.parse((String) combo[1].getSelectedItem());
                        stamp = new Timestamp(date.getTime());
                    } catch (ParseException ex) {
                        JOptionPane.showMessageDialog(null, ex.getMessage());
                    }

                    ps = c.prepareStatement("Select distinct concat(vehicle,' ',model) as total from trips where date= ? and concat(source ,?, destination) =?");
                    ps.setTimestamp(1, stamp);
                    ps.setString(2, " " + Arrow + " ");
                    ps.setString(3, (String) combo[0].getSelectedItem());
                    rs = ps.executeQuery();
                    while (rs.next()) {
                        combo[2].addItem(rs.getString("total"));
                    }
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        }

        void add() {
            if (combo[0].getSelectedItem() == null) {
                JOptionPane.showMessageDialog(null, "There is no Trips to add");
            } else {
                if (!rowExists((String) combo[0].getSelectedItem(), (String) combo[1].getSelectedItem(), (String) combo[2].getSelectedItem()))
            try {
                    double price = 0.0;
                    ps = c.prepareStatement("Select price from trips where concat(source ,?, destination) =? and date =? and concat(vehicle,' ',model)=?");
                    ps.setString(1, " " + Arrow + " ");
                    ps.setString(2, (String) combo[0].getSelectedItem());
                    ps.setTimestamp(3, stamp);
                    ps.setString(4, (String) combo[2].getSelectedItem());
                    rs = ps.executeQuery();
                    if (rs.next()) {
                        price = rs.getDouble("price");
                    }
                    tf.setText("" + (price + Double.parseDouble(tf.getText())));
                    model.addRow(new Object[]{model.getRowCount() + 1, combo[0].getSelectedItem(), combo[1].getSelectedItem(), combo[2].getSelectedItem(), "" + price});
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                } else {
                    JOptionPane.showMessageDialog(null, "You have already added this trip");
                }
            }
        }

        void remove() {
            double price = 0;
            int selectedRow = table.getSelectedRow();
            if (selectedRow != -1) {
                price = Double.parseDouble((String) model.getValueAt(selectedRow, 4));
                model.removeRow(selectedRow);
                tf.setText("" + (Double.parseDouble(tf.getText()) - price));
            } else {
                JOptionPane.showMessageDialog(null, "No row is selected");
            }
        }

        void confirm() {
            if (model.getRowCount() == 0) {
                JOptionPane.showMessageDialog(null, "Add a trip at least to confirm the order");
            } else {
                boolean check = true, check1 = true;
                for (int i = 0; i < model.getRowCount(); i++) {
                    int id = 0, seats = 0;
                    try {
                        Timestamp stamp = null;
                        try {
                            SimpleDateFormat form = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                            Date date = form.parse((String) model.getValueAt(i, 2));
                            stamp = new Timestamp(date.getTime());
                        } catch (ParseException ex) {
                            JOptionPane.showMessageDialog(null, ex.getMessage());
                        }
                        ps = c.prepareStatement("Select * from trips where concat(source,?,destination)=? and date =? and concat(vehicle,' ',model)=? ");
                        ps.setString(1, " " + Arrow + " ");
                        ps.setString(2, (String) model.getValueAt(i, 1));
                        ps.setTimestamp(3, stamp);
                        ps.setString(4, (String) model.getValueAt(i, 3));
                        rs = ps.executeQuery();
                        if (rs.next()) {
                            id = rs.getInt("id");
                            if (rs.getInt("seats") < 1) {
                                check1 = false;
                                JOptionPane.showMessageDialog(null, "Sprry,there is no remaining tickets for trip " + (i + 1));
                            }
                        }
                        ps = c.prepareStatement("Select * from tickets where passenger=? and trip_id=?");
                        ps.setString(1, name);
                        ps.setInt(2, id);
                        rs = ps.executeQuery();
                        if (rs.next()) {
                            check = false;
                            JOptionPane.showMessageDialog(null, "Sorry, You already have ticket of trip " + (i + 1));
                        }
                    } catch (SQLException e) {
                        JOptionPane.showMessageDialog(null, e.getMessage());
                    }
                }
                if (check && check1) {
                    for (int i = 0; i < model.getRowCount(); i++) {
                        int id = 0, seats = 0;
                        try {
                            Timestamp stamp = null;
                            try {
                                SimpleDateFormat form = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                                Date date = form.parse((String) model.getValueAt(i, 2));
                                stamp = new Timestamp(date.getTime());
                            } catch (ParseException ex) {
                                JOptionPane.showMessageDialog(null, ex.getMessage());
                            }
                            ps = c.prepareStatement("Select * from trips where concat(source,?,destination)=? and date =? and concat(vehicle,' ',model)=? ");
                            ps.setString(1, " " + Arrow + " ");
                            ps.setString(2, (String) model.getValueAt(i, 1));
                            ps.setTimestamp(3, stamp);
                            ps.setString(4, (String) model.getValueAt(i, 3));
                            rs = ps.executeQuery();
                            if (rs.next()) {
                                id = rs.getInt("id");
                                seats = rs.getInt("seats");
                            }
                            ps = c.prepareStatement("update trips set seats=? where id=?");
                            ps.setInt(1, seats - 1);
                            ps.setInt(2, id);
                            ps.execute();

                            ps = c.prepareStatement("insert into tickets(passenger,trip_id) values(?,?)");
                            ps.setString(1, name);
                            ps.setInt(2, id);
                            ps.execute();

                        } catch (SQLException ex) {
                            JOptionPane.showMessageDialog(null, ex.getMessage());
                        }
                    }
                    try {
                        double balance = 0;
                        ps = c.prepareStatement("select * from passengers_log where user=?");
                        ps.setString(1, name);
                        rs = ps.executeQuery();
                        rs.next();
                        balance = rs.getDouble("balance");

                        ps = c.prepareStatement("update passengers_log set balance=? where user=?");
                        ps.setDouble(1, balance - Double.parseDouble(tf.getText()));
                        ps.setString(2, name);
                        ps.execute();
                        JOptionPane.showMessageDialog(null, "Your Order has been confirmed successfully");
                        f.dispose();
                        new Order(name);
                    } catch (SQLException ex) {
                        Logger.getLogger(Passenger.class.getName()).log(Level.SEVERE, null, ex);
                    }
                }
            }
        }

        private boolean rowExists(String trip, String date, String vehicle) {
            for (int i = 0; i < model.getRowCount(); i++) {
                if (model.getValueAt(i, 1).equals(trip)
                        && model.getValueAt(i, 2).equals(date)
                        && model.getValueAt(i, 3).equals(vehicle)) {
                    return true;
                }
            }
            return false;
        }

    }

    private class Cancel extends Database_connection implements ActionListener {

        JButton[] b = new JButton[3];
        JComboBox[] combo = new JComboBox[5];
        JLabel L[] = new JLabel[6];
        Date currentDate = new Date();
        Timestamp now = new Timestamp(currentDate.getTime());

        public Cancel(String name) {
            f.add(l);
            // create objects
            b[0] = new JButton("Cancel Trip");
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
            L[3] = new JLabel("Type");
            L[3].setBounds(155, 300, 100, 40);
            L[4] = new JLabel("Flavor");
            L[4].setBounds(350, 300, 100, 40);
            L[5] = new JLabel();
            L[5].setBounds(195, 500, 200, 40);
            L[5].setFont(new Font("", Font.ITALIC, 24));
            f.add(L[5]);
            L[5].setVisible(false);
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
                ps = c.prepareStatement("SELECT * FROM tickets, trips where passenger=? and trip_id=id and date >?");
                ps.setString(1, name);
                ps.setTimestamp(2, now);
                rs = ps.executeQuery();
                while (rs.next()) {
                    combo[0].addItem(rs.getString("source"));
                }
                if (combo[0].getSelectedItem() != null) {
                    ps = c.prepareStatement("SELECT * FROM tickets, trips where passenger=? and trip_id=id and source=? and date > ?");
                    ps.setString(1, name);
                    ps.setString(2, (String) combo[0].getSelectedItem());
                    ps.setTimestamp(3, now);
                    rs = ps.executeQuery();
                    while (rs.next()) {
                        combo[1].addItem(rs.getString("destination"));
                    }
                    ps = c.prepareStatement("SELECT * FROM tickets, trips where passenger=? and trip_id=id and source=? and destination=? and date > ?");
                    ps.setString(1, name);
                    ps.setString(2, (String) combo[0].getSelectedItem());
                    ps.setString(3, (String) combo[1].getSelectedItem());
                    ps.setTimestamp(4, now);
                    rs = ps.executeQuery();
                    while (rs.next()) {
                        combo[2].addItem(rs.getString("date"));
                    }
                    SimpleDateFormat form = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    Date date = null;
                    try {
                        date = form.parse((String) combo[2].getSelectedItem());

                    } catch (ParseException ex) {
                        JOptionPane.showMessageDialog(null, ex.getMessage());
                    }
                    Timestamp stamp = new Timestamp(date.getTime());
                    ps = c.prepareStatement("SELECT * FROM tickets, trips where passenger=? and trip_id=id and source=? and destination=? and date=?");
                    ps.setString(1, name);
                    ps.setString(2, (String) combo[0].getSelectedItem());
                    ps.setString(3, (String) combo[1].getSelectedItem());
                    ps.setTimestamp(4, stamp);
                    rs = ps.executeQuery();
                    while (rs.next()) {
                        combo[3].addItem(rs.getString("type"));
                    }
                    ps = c.prepareStatement("SELECT * FROM tickets, trips where passenger=? and trip_id=id and source=? and destination=? and date=? and type=?");
                    ps.setString(1, name);
                    ps.setString(2, (String) combo[0].getSelectedItem());
                    ps.setString(3, (String) combo[1].getSelectedItem());
                    ps.setTimestamp(4, stamp);
                    ps.setString(5, (String) combo[3].getSelectedItem());
                    rs = ps.executeQuery();
                    while (rs.next()) {
                        combo[4].addItem(rs.getString("flavor"));
                        L[5].setText("Trip Prics : " + rs.getDouble("price"));
                        L[5].setVisible(true);
                    }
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
                new Passenger(name);
            } else if (e.getSource() == b[2]) {
                f.dispose();
            } else if (e.getSource() == combo[0]) {
                for (int i = 1; i < 5; i++) {
                    combo[i].removeActionListener(this);
                    combo[i].removeAllItems();
                }
                try {
                    ps = c.prepareStatement("SELECT count(*) FROM tickets, trips where passenger=? and trip_id=id and source=? and date > ?");
                    ps.setString(1, name);
                    ps.setString(2, (String) combo[0].getSelectedItem());
                    ps.setTimestamp(3, now);
                    rs = ps.executeQuery();
                    rs.next();

                    ps = c.prepareStatement("SELECT * FROM tickets, trips where passenger=? and trip_id=id and source=? and date >?");
                    ps.setString(1, name);
                    ps.setString(2, (String) combo[0].getSelectedItem());
                    ps.setTimestamp(3, now);
                    rs = ps.executeQuery();
                    while (rs.next()) {
                        combo[1].addItem(rs.getString("destination"));
                    }
                    ps = c.prepareStatement("SELECT * FROM tickets, trips where passenger=? and trip_id=id and source=? and destination=? and date>?");
                    ps.setString(1, name);
                    ps.setString(2, (String) combo[0].getSelectedItem());
                    ps.setString(3, (String) combo[1].getSelectedItem());
                    ps.setTimestamp(4, now);
                    rs = ps.executeQuery();
                    while (rs.next()) {
                        combo[2].addItem(rs.getString("date"));
                    }
                    SimpleDateFormat form = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    Date date = null;
                    try {
                        date = form.parse((String) combo[2].getSelectedItem());
                    } catch (ParseException ex) {
                        JOptionPane.showMessageDialog(null, ex.getMessage());
                    }
                    Timestamp stamp = new Timestamp(date.getTime());
                    ps = c.prepareStatement("SELECT * FROM tickets, trips where passenger=? and trip_id=id and source=? and destination=? and date=?");
                    ps.setString(1, name);
                    ps.setString(2, (String) combo[0].getSelectedItem());
                    ps.setString(3, (String) combo[1].getSelectedItem());
                    ps.setTimestamp(4, stamp);
                    rs = ps.executeQuery();
                    while (rs.next()) {
                        combo[3].addItem(rs.getString("type"));
                    }
                    ps = c.prepareStatement("SELECT * FROM tickets, trips where passenger=? and trip_id=id and source=? and destination=? and date=? and type=?");
                    ps.setString(1, name);
                    ps.setString(2, (String) combo[0].getSelectedItem());
                    ps.setString(3, (String) combo[1].getSelectedItem());
                    ps.setTimestamp(4, stamp);
                    ps.setString(5, (String) combo[3].getSelectedItem());
                    rs = ps.executeQuery();
                    while (rs.next()) {
                        combo[4].addItem(rs.getString("flavor"));
                        L[5].setText("Trip Prics : " + rs.getDouble("price"));
                        L[5].setVisible(true);
                    }
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
                for (int i = 1; i < 5; i++) {
                    combo[i].addActionListener(this);
                }
            } else if (e.getSource() == combo[1]) {
                for (int i = 2; i < 5; i++) {
                    combo[i].removeActionListener(this);
                    combo[i].removeAllItems();
                }
                try {
                    ps = c.prepareStatement("SELECT * FROM tickets, trips where passenger=? and trip_id=id and source=? and destination=? and date> ?");
                    ps.setString(1, name);
                    ps.setString(2, (String) combo[0].getSelectedItem());
                    ps.setString(3, (String) combo[1].getSelectedItem());
                    ps.setTimestamp(4, now);
                    rs = ps.executeQuery();
                    while (rs.next()) {
                        combo[2].addItem(rs.getString("date"));
                    }
                    SimpleDateFormat form = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    Date date = null;
                    try {
                        date = form.parse((String) combo[2].getSelectedItem());
                    } catch (ParseException ex) {
                        JOptionPane.showMessageDialog(null, ex.getMessage());
                    }
                    Timestamp stamp = new Timestamp(date.getTime());
                    ps = c.prepareStatement("SELECT * FROM tickets, trips where passenger=? and trip_id=id and source=? and destination=? and date=?");
                    ps.setString(1, name);
                    ps.setString(2, (String) combo[0].getSelectedItem());
                    ps.setString(3, (String) combo[1].getSelectedItem());
                    ps.setTimestamp(4, stamp);
                    rs = ps.executeQuery();
                    while (rs.next()) {
                        combo[3].addItem(rs.getString("type"));
                    }
                    ps = c.prepareStatement("SELECT * FROM tickets, trips where passenger=? and trip_id=id and source=? and destination=? and date=? and type=?");
                    ps.setString(1, name);
                    ps.setString(2, (String) combo[0].getSelectedItem());
                    ps.setString(3, (String) combo[1].getSelectedItem());
                    ps.setTimestamp(4, stamp);
                    ps.setString(5, (String) combo[3].getSelectedItem());
                    rs = ps.executeQuery();
                    while (rs.next()) {
                        combo[4].addItem(rs.getString("flavor"));
                        L[5].setText("Trip Prics : " + rs.getDouble("price"));
                        L[5].setVisible(true);
                    }
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
                for (int i = 2; i < 5; i++) {
                    combo[i].addActionListener(this);
                }
            } else if (e.getSource() == combo[2]) {
                for (int i = 3; i < 5; i++) {
                    combo[i].removeActionListener(this);
                    combo[i].removeAllItems();
                }
                try {
                    SimpleDateFormat form = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    Date date = null;
                    try {
                        date = form.parse((String) combo[2].getSelectedItem());
                    } catch (ParseException ex) {
                        JOptionPane.showMessageDialog(null, ex.getMessage());
                    }
                    Timestamp stamp = new Timestamp(date.getTime());
                    ps = c.prepareStatement("SELECT * FROM tickets, trips where passenger=? and trip_id=id and source=? and destination=? and date=?");
                    ps.setString(1, name);
                    ps.setString(2, (String) combo[0].getSelectedItem());
                    ps.setString(3, (String) combo[1].getSelectedItem());
                    ps.setTimestamp(4, stamp);
                    rs = ps.executeQuery();
                    while (rs.next()) {
                        combo[3].addItem(rs.getString("type"));
                    }
                    ps = c.prepareStatement("SELECT * FROM tickets, trips where passenger=? and trip_id=id and source=? and destination=? and date=? and type=?");
                    ps.setString(1, name);
                    ps.setString(2, (String) combo[0].getSelectedItem());
                    ps.setString(3, (String) combo[1].getSelectedItem());
                    ps.setTimestamp(4, stamp);
                    ps.setString(5, (String) combo[3].getSelectedItem());
                    rs = ps.executeQuery();
                    while (rs.next()) {
                        combo[4].addItem(rs.getString("flavor"));
                        L[5].setText("Trip Prics : " + rs.getDouble("price"));
                        L[5].setVisible(true);
                    }
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
                for (int i = 3; i < 5; i++) {
                    combo[i].addActionListener(this);
                }
            } else if (e.getSource() == combo[3]) {
                combo[4].removeAllItems();
                try {
                    SimpleDateFormat form = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    Date date = null;
                    try {
                        date = form.parse((String) combo[2].getSelectedItem());
                    } catch (ParseException ex) {
                        JOptionPane.showMessageDialog(null, ex.getMessage());
                    }
                    Timestamp stamp = new Timestamp(date.getTime());
                    ps = c.prepareStatement("SELECT * FROM tickets, trips where passenger=? and trip_id=id and source=? and destination=? and date=? and type=?");
                    ps.setString(1, name);
                    ps.setString(2, (String) combo[0].getSelectedItem());
                    ps.setString(3, (String) combo[1].getSelectedItem());
                    ps.setTimestamp(4, stamp);
                    ps.setString(5, (String) combo[3].getSelectedItem());
                    rs = ps.executeQuery();
                    while (rs.next()) {
                        combo[4].addItem(rs.getString("flavor"));
                        L[5].setText("Trip Prics : " + rs.getDouble("price"));
                        L[5].setVisible(true);
                    }
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        }

        void remove() {
            try {
                if (combo[0].getSelectedItem() == null) {
                    JOptionPane.showMessageDialog(null, "There is no tickets to canecl! ");
                } else {
                    SimpleDateFormat form = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    Date date = null;
                    try {
                        date = form.parse((String) combo[2].getSelectedItem());
                    } catch (ParseException ex) {
                        JOptionPane.showMessageDialog(null, ex.getMessage());
                    }
                    Timestamp stamp = new Timestamp(date.getTime());
                    ps = c.prepareStatement("SELECT * FROM tickets, trips where passenger=? and trip_id=id and source=? and destination=? and date=? and type=?");
                    ps.setString(1, name);
                    ps.setString(2, (String) combo[0].getSelectedItem());
                    ps.setString(3, (String) combo[1].getSelectedItem());
                    ps.setTimestamp(4, stamp);
                    ps.setString(5, (String) combo[3].getSelectedItem());
                    rs = ps.executeQuery();
                    if (rs.next()) {
                        int id = rs.getInt("id");
                        double price = rs.getDouble("price");
                        ps = c.prepareStatement("update trips set seats=? where id =? ");
                        ps.setInt(1, 1 + rs.getInt("seats"));
                        ps.setInt(2, id);
                        ps.execute();

                        ps = c.prepareStatement("delete from tickets  where trip_id =? ");
                        ps.setInt(1, id);
                        ps.execute();

                        ps = c.prepareStatement("select balance from passengers_log where user =?");
                        ps.setString(1, name);
                        rs = ps.executeQuery();
                        rs.next();
                        ps = c.prepareStatement("update passengers_log set balance =? where user =?");
                        ps.setDouble(1, price + rs.getDouble("balance"));
                        ps.setString(2, name);
                        ps.execute();

                    }
                    JOptionPane.showMessageDialog(null, "Trip cancelled Successfully");
                    f.dispose();
                    new Cancel(name);
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        }
    }

    private class Review extends Database_connection implements ActionListener {

        JButton b[] = new JButton[2];
        ArrayList<Integer> x = new ArrayList<>();
        JLabel l1 = new JLabel("Current Trips");
        JLabel l2 = new JLabel("Compeleted Trips");
        DefaultTableModel model = new DefaultTableModel(new String[]{"", "Source", "Destination", "Date", "Price", "Type", "Flavor"}, 0);
        JTable table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);
        DefaultTableModel model1 = new DefaultTableModel(new String[]{"", "Source", "Destination", "Date", "Price", "Type", "Flavor"}, 0);
        JTable table1 = new JTable(model1);
        JScrollPane sp1 = new JScrollPane(table1);
        Timestamp now = new Timestamp(System.currentTimeMillis());
        TableColumnModel cmodel = table.getColumnModel();
        DefaultTableCellRenderer rendrer = new DefaultTableCellRenderer();
        TableColumn column;

        public Review(String name) {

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
                ps = c.prepareStatement("Select trip_id from tickets where passenger=?");
                ps.setString(1, name);
                rs = ps.executeQuery();
                while (rs.next()) {
                    x.add(rs.getInt("trip_id"));
                }
                int j = 0, k = 0;
                for (int i = 0; i < x.size(); i++) {
                    ps = c.prepareStatement("Select * from trips where id=? order by date Desc");
                    ps.setInt(1, x.get(i));
                    rs = ps.executeQuery();
                    if (rs.next()) {
                        Timestamp stamp = rs.getTimestamp("date");
                        if (stamp.after(now)) {
                            model.addRow(new Object[]{++j, rs.getString("source"), rs.getString("destination"), rs.getString("date"),
                                rs.getString("price"), rs.getString("type"), rs.getString("flavor")});
                        } else {
                            model1.addRow(new Object[]{++k, rs.getString("source"), rs.getString("destination"), rs.getString("date"),
                                rs.getString("price"), rs.getString("type"), rs.getString("flavor")});
                        }
                    } else {
                        break;
                    }
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
            rendrer.setHorizontalAlignment(SwingConstants.CENTER);
            column = cmodel.getColumn(0);
            column.setPreferredWidth(15);
            column.setCellRenderer(rendrer);
            for (int i = 1; i < 7; i++) {
                column = cmodel.getColumn(i);
                column.setPreferredWidth(50);
                 column.setCellRenderer(rendrer);
            }
            column = cmodel.getColumn(3);
            column.setPreferredWidth(100);
             column.setCellRenderer(rendrer);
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
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == b[0]) {
                f.dispose();
            } else if (e.getSource() == b[1]) {
                f.dispose();
                new Passenger(name);
            }
        }

    }

    private class Recharge extends Database_connection implements ActionListener, KeyListener {

        JButton[] b = new JButton[4];
        JRadioButton rb[] = new JRadioButton[5];
        ButtonGroup[] g = new ButtonGroup[2];
        JTextField tf = new JTextField();
        JTextField tf1 = new JTextField();
        JLabel l;
        JLabel l1;
        JLabel l2 = new JLabel("Phone/Card Number");
        double balance = 0;
        String way = "";

        public Recharge(String name, JLabel l) {
            super();
            try {
                ps = c.prepareStatement("select balance from passengers_log where user= ?");
                ps.setString(1, name);
                rs = ps.executeQuery();
                if (rs.next()) {
                    balance = rs.getDouble("balance");
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }

            b[0] = new JButton("Exit");
            b[0].setBounds(140, 700, 140, 40);
            b[0].setBackground(Color.red);
            b[1] = new JButton("Back");
            b[1].setBounds(320, 700, 140, 40);
            b[2] = new JButton("Recharge Now");
            b[2].setBounds(215, 160, 170, 50);
            b[2].setBackground(Color.GREEN);
            b[3] = new JButton("Confirm");
            b[3].setBounds(215, 630, 170, 50);
            b[3].setBackground(Color.YELLOW);
            b[3].setVisible(false);
            b[3].addActionListener(this);

            this.l = new JLabel("Your balance: " + balance);
            this.l.setBounds(190, 95, 250, 50);
            this.l.setFont(new Font("Times New Roman", Font.BOLD, 25));
            for (int i = 0; i < 4; i++) {
                b[i].setFocusable(false);
                b[i].setFont(new Font("Times New Roman", Font.BOLD, 25));
                b[i].setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
                b[i].addActionListener(this);
                f.add(b[i]);
            }

            rb[0] = new JRadioButton("VISA");
            rb[0].setBounds(170, 250, 100, 30);
            rb[0].setFont(new Font("Times New Roman", Font.PLAIN, 25));
            rb[1] = new JRadioButton("CASH");
            rb[1].setBounds(350, 250, 100, 30);
            rb[1].setFont(new Font("Times New Roman", Font.PLAIN, 25));
            rb[2] = new JRadioButton("ORANGE");
            rb[2].setBounds(380, 290, 120, 30);
            rb[2].setFont(new Font("Times New Roman", Font.ITALIC, 18));
            rb[3] = new JRadioButton("ETISALAT");
            rb[3].setBounds(380, 330, 120, 30);
            rb[3].setFont(new Font("Times New Roman", Font.ITALIC, 18));
            rb[4] = new JRadioButton("VODAFONE");
            rb[4].setBounds(380, 370, 120, 30);
            rb[4].setFont(new Font("Times New Roman", Font.ITALIC, 18));
            g[0] = new ButtonGroup();
            g[0].add(rb[0]);
            g[0].add(rb[1]);
            g[1] = new ButtonGroup();
            g[1].add(rb[2]);
            g[1].add(rb[3]);
            g[1].add(rb[4]);

            tf.setBounds(125, 470, 350, 35);
            tf.setVisible(false);
            tf.setFont(new Font("Times New Roman", Font.BOLD, 20));
            tf.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
            tf.addKeyListener(this);
            tf1.setBounds(200, 570, 200, 35);
            tf1.setVisible(false);
            tf1.setFont(new Font("Times New Roman", Font.BOLD, 20));
            tf1.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
            tf1.addKeyListener(this);

            l1 = new JLabel("The amount");
            l1.setBounds(235, 525, 200, 35);
            l1.setVisible(false);
            l1.setFont(new Font("Times New Roman", Font.BOLD, 24));
            l2.setBounds(200, 435, 250, 35);
            l2.setVisible(false);
            l2.setFont(new Font("Times New Roman", Font.BOLD, 24));

            for (int i = 0; i < 5; i++) {
                rb[i].setVisible(false);
                rb[i].setFocusable(false);
                rb[i].setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
                rb[i].addActionListener(this);
                f.add(rb[i]);
            }
            f.add(this.l);
            f.add(l);
            f.add(tf);
            f.add(tf1);
            f.add(l1);
            f.add(l2);

        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == b[0]) {
                f.dispose();
            } else if (e.getSource() == b[1]) {
                f.dispose();
                new Passenger(name);
            } else if (e.getSource() == b[2]) {
                b[3].removeActionListener(this);
                for (int i = 0; i < 2; i++) {
                    rb[i].setVisible(true);
                }
                tf.setVisible(true);
                tf1.setVisible(true);
                b[3].setVisible(true);
                l1.setVisible(true);
                l2.setVisible(true);

            } else if (e.getSource() == b[3]) {
                confirm();

            } else if (e.getSource() == rb[0]) {
                for (int i = 2; i < 5; i++) {
                    rb[i].setVisible(false);
                    l2.setText("Your Card Number");
                    way = "VISA";
                }
            } else if (e.getSource() == rb[1]) {
                for (int i = 2; i < 5; i++) {
                    l2.setText("Your Phone Number");
                    rb[i].setVisible(true);
                    if (rb[2].isSelected()) {
                        way = "ORANGE";
                    } else if (rb[3].isSelected()) {
                        way = "ETISALAT";
                    } else if (rb[4].isSelected()) {
                        way = "VODAFONE";
                    } else {
                        way = "CASH";
                    }

                }
            } else if (e.getSource() == rb[2]) {
                way = "ORANGE";
            } else if (e.getSource() == rb[3]) {
                way = "ETISALAT";
            } else if (e.getSource() == rb[4]) {
                way = "VODAFONE";
            }
        }

        boolean check_way(String x) {
            if (way.equals("CASH")) {
                JOptionPane.showMessageDialog(null, "Select one of the options, Please");
                tf.setText("");
                tf1.setText("");
                return false;
            } else if (way.equals("ORANGE")) {
                if (x.length() != 11 || !x.substring(0, 3).equals("012") || !check_amount(x)) {
                    JOptionPane.showMessageDialog(null, "Please, enter valid phone number");
                    tf.setText("");
                    tf1.setText("");
                    return false;
                }
            } else if (way.equals("ETISALAT")) {
                if (x.length() != 11 || !x.substring(0, 3).equals("011") || !check_amount(x)) {
                    JOptionPane.showMessageDialog(null, "Please, enter valid phone number");
                    tf.setText("");
                    tf1.setText("");
                    return false;
                }
            } else if (way.equals("VODAFONE")) {
                if (x.length() != 11 || !x.substring(0, 3).equals("010") || !check_amount(x)) {
                    JOptionPane.showMessageDialog(null, "Please, enter valid phone number");
                    tf.setText("");
                    tf1.setText("");
                    return false;
                }
            } else if (way.equals("VISA")) {
                if (x.length() != 16 || !check_amount(x)) {
                    JOptionPane.showMessageDialog(null, "Please, enter valid VISA Card number");
                    tf.setText("");
                    tf1.setText("");
                    return false;
                }

            }

            return true;
        }

        boolean check_amount(String x) {
            for (int i = 0; i < x.length(); i++) {
                if (x.charAt(i) > '9' || x.charAt(i) < '0') {
                    tf1.setText("");
                    return false;
                }
            }
            return true;

        }

        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                confirm();
            }
        }

        void confirm() {
            if (check_way(tf.getText())) {
                if (check_amount(tf1.getText())) {
                    try {
                        ps = c.prepareStatement("update passengers_log set balance=? where user =? ");
                        ps.setDouble(1, balance + Double.parseDouble(tf1.getText()));
                        ps.setString(2, name);
                        ps.execute();
                        JOptionPane.showMessageDialog(null, "Successful process");
                        f.dispose();
                        new Passenger(name);

                    } catch (SQLException ex) {
                        JOptionPane.showMessageDialog(null, ex.getMessage());
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Enter valid amount, please");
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

}
