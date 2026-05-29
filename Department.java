package hospital.management.system;

import net.proteanit.sql.DbUtils;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Department extends JFrame {

    Department (){

        JPanel panel = new JPanel();
        panel.setBounds(5,5,930,490);
        panel.setLayout(null);
        panel.setBackground(new Color(90,156,163));
        add(panel);

        JTable table = new JTable();
        table.setBounds(10,34,870,450);
        table.setBackground(new Color(109,164,170));
        table.setFont(new Font("Tahoma",Font.BOLD,12));
        panel.add(table);


        JLabel l1 = new JLabel("Department");
        l1.setBounds(145,11,105,20);
        l1.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(l1);

        JLabel l2 = new JLabel("PHONE NUMBER");
        l2.setBounds(431,11,105,20);
        l2.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(l2);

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
            String q = "select * from department";
            ResultSet resultSet = c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));
        } catch (Exception e) {
            e.printStackTrace();
        }

        setSize(750,500);
        setLayout(null);
        setLocation(350,250);
        setVisible(true);


    }

    static void main(String[] args) {
        new Department();
    }
}
