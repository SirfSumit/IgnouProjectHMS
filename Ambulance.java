package hospital.management.system;

import net.proteanit.sql.DbUtils;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Ambulance extends JFrame {
    Ambulance(){
        JPanel panel = new JPanel();
        panel.setBounds(5,5,980,620);
        panel.setLayout(null);
        panel.setBackground(new Color(90,156,163));
        add(panel);

        JTable table = new JTable();
        table.setBounds(20,45,950,450);
        table.setBackground(new Color(109,164,170));
        table.setFont(new Font("Tahoma",Font.BOLD,12));
        panel.add(table);

        JLabel head,l1,l2,l3,l4;

        head = new JLabel("AMBULANCE ");
        head.setBounds(430,5,180,25);
        head.setFont(new Font("Tahoma",Font.BOLD,20));
        panel.add(head);

        l1 = new JLabel("NAME");
        l1.setBounds(110,26, 70,13);
        l1.setFont(new Font("Tahoma",Font.BOLD,12));
        panel.add(l1);

        l2 = new JLabel("PHONE NO.");
        l2.setBounds(370,26,70,13);
        l2.setFont(new Font("Tahoma",Font.BOLD,12));
        panel.add(l2);

        l3 = new JLabel("vehicle no.");
        l3.setBounds(580,26,70,13);
        l3.setFont(new Font("Tahoma",Font.BOLD,12));
        panel.add(l3);

        l4 = new JLabel("AREA");
        l4.setBounds(800,26,70,13);
        l4.setFont(new Font("Tahoma",Font.BOLD,12));
        panel.add(l4);

        JButton Back = new JButton("BACK ");
        Back.setBounds(360,420,120,20);
        Back.setForeground(Color.WHITE);
        Back.setBackground(Color.black);
        panel.add(Back);
        Back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        try {
            conn c = new conn();
            String q = "select * from ambulance";
            ResultSet resultSet = c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));
        } catch (Exception e) {
            e.printStackTrace();
        }


        setSize(1000,600);
        setLayout(null);
        setLocation(450,100);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Ambulance();
    }
}
