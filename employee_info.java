package hospital.management.system;

import net.proteanit.sql.DbUtils;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class employee_info extends JFrame {
    employee_info(){
        JPanel panel = new JPanel();
        panel.setBounds(5,5,980,480);
        panel.setLayout(null);
        panel.setBackground(new Color(90,156,163));
        add(panel);

        JTable table = new JTable();
        table.setBounds(10,34,950,450);
        table.setBackground(new Color(109,164,170));
        table.setFont(new Font("Tahoma",Font.BOLD,12));
        panel.add(table);


        JLabel l1,l2,l3,l4,l5,l6;
        l1 = new JLabel("NAME ");
        l1.setBounds(31,11,80,13);
        l1.setFont(new Font("Tahoma",Font.BOLD,12));
        panel.add(l1);

        l2 = new JLabel("AGE :");
        l2.setBounds(160,11,80,13);
        l2.setFont(new Font("Tahoma",Font.BOLD,12));
        panel.add(l2);

        l3 = new JLabel("PHONE NO.;");
        l3.setBounds(310,11,80,13);
        l3.setFont(new Font("Tahoma",Font.BOLD,12));
        panel.add(l3);

        l4 = new JLabel("SALARY:");
        l4.setBounds(500,11,80,13);
        l4.setFont(new Font("Tahoma",Font.BOLD,12));
        panel.add(l4);

        l5 = new JLabel("E-MAIL");
        l5.setBounds(620,11,80,13);
        l5.setFont(new Font("Tahoma",Font.BOLD,12));
        panel.add(l5);

        l6 = new JLabel("AADHAR NO.S");
        l6.setBounds(820,11,80,13);
        l6.setFont(new Font("Tahoma",Font.BOLD,12));
        panel.add(l6);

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
            String q = "select * from emp_info";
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
        new employee_info();
    }
}
