package bus;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class Start extends Database_connection implements ActionListener {

    JButton b[] = new JButton[4];
    JLabel l;

    public Start() {
        l = new JLabel("       Welcome to Bus station Aplication");
        l.setBounds(90, 60, 400, 40);
        l.setFont(new Font("Times New Roman", Font.ITALIC, 23));
        l.setBorder(BorderFactory.createBevelBorder(1, Color.RED, Color.yellow));

        b[0] = new JButton("Manager");
        b[0].setBounds(200, 150, 180, 60);
        b[1] = new JButton("Driver");
        b[1].setBounds(200, 300, 180, 60);
        b[2] = new JButton("Passenger");
        b[2].setBounds(200, 450, 180, 60);
        b[3] = new JButton("Exit");
        b[3].setBounds(200, 600, 180, 60);
        b[3].setBackground(Color.RED);
        for (JButton i : b) {
            i.setFocusable(false);
            i.setFont(new Font("Times New Roman", Font.BOLD, 24));
            i.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
            i.addActionListener(this);
            f.add(i);
        }
        f.add(l);
        
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        for (int i = 0; i < 3; i++) {
            if (e.getSource() == b[i]) {
                f.dispose();
                new Login(b[i].getText());
            } else if (e.getSource() == b[3]) {
                f.dispose();
            }
        }
    }

}
