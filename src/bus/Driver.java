package bus;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.sql.SQLException;
import java.sql.Timestamp;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.table.TableColumnModel;

public class Driver extends Database_connection implements ActionListener {

    JLabel l;
    JLabel l1 = new JLabel("Your Current balance");
    JLabel l2;

    JButton[] b = new JButton[3];
    String name;

    public Driver(String name) {
        super();
        this.name = name;
        l = new JLabel("        Welcome Mr. " + name);
        l.setFont(new Font("Times New Roman", Font.ITALIC, 23));
        l.setBorder(BorderFactory.createBevelBorder(1, Color.GRAY, Color.YELLOW));
        l.setBounds(140, 50, 300, 30);

        l1.setFont(new Font("Times New Roman", Font.BOLD, 28));
        l1.setBounds(170, 190, 300, 30);
        try {
            ps = c.prepareStatement("select balance from drivers_log where user= ?");
            ps.setString(1, name);
            rs = ps.executeQuery();
            rs.next();
            l2 = new JLabel(rs.getString("balance"));
            l2.setFont(new Font("Times New Roman", Font.PLAIN, 28));
            l2.setBounds(240, 270, 300, 30);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        b[0] = new JButton("Show my trips");
        b[0].setBackground(Color.GREEN);
        b[0].setBounds(190, 480, 200, 50);
        b[1] = new JButton("Exit");
        b[1].setBackground(Color.RED);
        b[1].setBounds(120, 600, 150, 45);
        b[2] = new JButton("Back");
        b[2].setBounds(330, 600, 150, 45);
        for (int i = 0; i < 3; i++) {
            b[i].setFocusable(false);
            b[i].setFont(new Font("Times New Roman", Font.BOLD, 25));
            b[i].setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
            b[i].addActionListener(this);
            f.add(b[i]);
        }
        f.add(l);
        f.add(l1);
        f.add(l2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b[0]) {
            f.dispose();
            new show_trips();
        } else if (e.getSource() == b[1]) {
            f.dispose();
        } else if (e.getSource() == b[2]) {
            new Login("Driver");
            f.dispose();
        }
    }

    private class show_trips extends Database_connection implements ActionListener {

        JButton b[] = new JButton[2];
        String line[] = {"", "Hire", "From", "TO", "Distance", "Vehicle", "Date", "Type", "Flavor"};
        String data[][];
        JTable table;
        JScrollPane sp;
        JLabel l1 = new JLabel("Current Trips");
        JLabel l2 = new JLabel("Compeleted Trips");
        DefaultTableModel model = new DefaultTableModel(new String[]{"", "Hire", "From", "TO", "Distance", "Vehicle", "Date", "Type", "Flavor"}, 0);
        DefaultTableCellRenderer renderer = new DefaultTableCellRenderer();
        TableColumnModel cmodel;
        TableColumn column;
        JTable table1 = new JTable(model);
        JScrollPane sp1 = new JScrollPane(table1);
        Timestamp now = new Timestamp(System.currentTimeMillis());

        public show_trips() {
            f.add(l);
            renderer.setHorizontalAlignment(SwingConstants.CENTER);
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
                ps = c.prepareStatement("select count(*) from trips where driver=? and date>?");
                ps.setString(1, name);
                ps.setTimestamp(2, now);
                rs = ps.executeQuery();
                if (rs.next()) {
                    count = rs.getInt(1);
                }
                data = new String[count][9];
                table = new JTable(data, line);
                sp = new JScrollPane(table);
                sp.setBounds(20, 150, 550, 200);
                ps = c.prepareStatement("select * from trips where driver=? and date>? order by date DESC");
                ps.setString(1, name);
                ps.setTimestamp(2, now);
                rs = ps.executeQuery();
                for (int i = 0; rs.next(); i++) {
                    data[i][0] = "" + (i + 1);
                    data[i][1] = rs.getString("hire");
                    data[i][2] = rs.getString("source");
                    data[i][3] = rs.getString("destination");
                    data[i][4] = rs.getString("vehicle");
                    data[i][5] = rs.getString("distance");
                    data[i][6] = rs.getString("date");
                    data[i][7] = rs.getString("type");
                    data[i][8] = rs.getString("flavor");
                }
                l1.setFont(new Font("", Font.PLAIN, 22));
                l1.setBounds(230, 90, 200, 50);
                ps = c.prepareStatement("select * from trips where driver=? and date<? order by date DESC");
                ps.setString(1, name);
                ps.setTimestamp(2, now);
                rs = ps.executeQuery();
                for (int i = 1; rs.next(); i++) {
                    model.addRow(new Object[]{i, rs.getString("hire"), rs.getString("source"),
                        rs.getString("destination"), rs.getString("vehicle"), rs.getString("distance"), rs.getString("date"),
                        rs.getString("type"), rs.getString("flavor")});
                }
                cmodel = table1.getColumnModel();
                for (int i = 0; i < 9; i++) {
                    column = cmodel.getColumn(i);
                    column.setPreferredWidth(190);
                    column.setCellRenderer(renderer);
                }
                
                table1.setPreferredScrollableViewportSize(table1.getPreferredSize());
                                sp1.setBounds(20, 400, 550, 200);
                sp1.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
                
                l2.setFont(new Font("", Font.PLAIN, 22));
                l2.setBounds(215, 345, 200, 50);

                f.add(sp);
                f.add(sp1);
                f.add(l1);
                f.add(l2);
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == b[0]) {
                f.dispose();
            } else if (e.getSource() == b[1]) {
                f.dispose();
                new Driver(name);
            }
        }

    }
}
