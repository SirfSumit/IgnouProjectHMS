package hospital.management.system;

import javax.swing.*;
import javax.xml.crypto.Data;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class New_Patient extends JFrame implements ActionListener {

    JComboBox comboBox;
    JTextField textFieldNumber, textName, textFieldDisease, textFieldDeposite;
    JRadioButton r1, r2;
    Choice c1;
    JLabel date;
    JButton b1 , b2;


    New_Patient(){

        JPanel panel = new JPanel();
        panel.setBounds(5,5,840,490);
        panel.setBackground(new Color(90,156,163));
        panel.setLayout(null);
        add(panel);

        JLabel lebaltitle = new JLabel("NEW PATIENT FORM");
        lebaltitle.setBounds(118,11,260,53);
        lebaltitle.setFont(new Font("Tahoma",Font.BOLD,20));
        panel.add(lebaltitle);

        JLabel lebalID = new JLabel("ID :");
        lebalID.setBounds(35,76,200,15);
        lebalID.setFont(new Font("Tahoma",Font.BOLD,15));
        lebalID.setForeground(Color.WHITE);
        panel.add(lebalID);

        comboBox = new JComboBox(new String[]{"Aadhar card","Voter ID","Pan card","Driving Lincence"});
        comboBox.setBounds(271,73,150,20);
        comboBox.setBackground(new Color(3,45,48));
        comboBox.setFont(new Font("Tahoma",Font.BOLD,15));
        panel.add(comboBox);

        JLabel lebalNo = new JLabel("NUMBER   :");
        lebalNo.setBounds(35,111,200,15);
        lebalNo.setForeground(Color.WHITE);
        lebalNo.setFont(new Font("Tahoma",Font.BOLD,15));
        panel.add(lebalNo);

        textFieldNumber = new JTextField();
        textFieldNumber.setBounds(271,111,180,20);
        panel.add(textFieldNumber);

        JLabel lebalName = new JLabel("NAME  :");
        lebalName.setBounds(35,151,200,15);
        lebalName.setFont(new Font("Tahoma",Font.BOLD,15));
        lebalName.setForeground(Color.WHITE);
        panel.add(lebalName);

        textName = new JTextField();
        textName.setBounds(271,151,180,20);
        panel.add(textName);

        JLabel lebalGender = new JLabel("GENDER  :");
        lebalGender.setBounds(35,191,200,15);
        lebalGender.setFont(new Font("Tahoma",Font.BOLD,15));
        lebalGender.setForeground(Color.WHITE);
        panel.add(lebalGender);

        r1 = new JRadioButton("Male");
        r1.setForeground(Color.WHITE);
        r1.setBackground(new Color(110,165,170));
        r1.setBounds(271,191,90,18);
        panel.add(r1);

        r2 = new JRadioButton("Female");
        r2.setForeground(Color.WHITE);
        r2.setBackground(new Color(110,165,170));
        r2.setBounds(381,191,90,18);
        panel.add(r2);

        JLabel lebalDisease = new JLabel("Disease  :");
        lebalDisease.setBounds(35,231,200,15);
        lebalDisease.setFont(new Font("Tahoma",Font.BOLD,15));
        lebalDisease.setForeground(Color.WHITE);
        panel.add(lebalDisease);

        textFieldDisease = new JTextField();
        textFieldDisease.setBounds(271,231,180,20);
        panel.add(textFieldDisease);

        JLabel depo = new JLabel("DEPOSITE  :");
        depo.setBounds(35,271,200,15);
        depo.setFont(new Font("Tahoma",Font.BOLD,15));
        depo.setForeground(Color.WHITE);
        panel.add(depo);

        textFieldDeposite = new JTextField();
        textFieldDeposite.setBounds(271,271,180,20);
        panel.add(textFieldDeposite);

        JLabel room = new JLabel("ROOM  :");
        room.setBounds(35,311,200,15);
        room.setFont(new Font("Tahoma",Font.BOLD,15));
        room.setForeground(Color.WHITE);
        panel.add(room);

        c1 = new Choice();
        try {
            conn c = new conn();
            ResultSet resultSet = c.statement.executeQuery("select * from ROOM");
            while (resultSet.next()){
                c1.add(resultSet.getString("ROOM_NO"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        c1.setBounds(272,311,200,15);
        c1.setFont(new Font("Tahoma",Font.BOLD,15));
        c1.setForeground(Color.WHITE);
        c1.setBackground(new Color(3,45,48));
        panel.add(c1);


        JLabel ldate = new JLabel("DATE & TIME  :");
        ldate.setBounds(35,351,200,15);
        ldate.setFont(new Font("Tahoma",Font.BOLD,15));
        ldate.setForeground(Color.WHITE);
        panel.add(ldate);

        Date date1 = new Date();
        date = new JLabel(""+date1);
        date.setBounds(271,351,270,15);
        date.setFont(new Font("Tahoma",Font.BOLD,15));
        date.setForeground(Color.WHITE);
        panel.add(date);

        b1 = new JButton("ADD");
        b1.setBounds(150,420,140,30);
        b1.setForeground(Color.WHITE);
        b1.setBackground(Color.BLACK);
        b1.addActionListener(this);
        panel.add(b1);

        b2 = new JButton("CANCLE");
        b2.setBounds(325,420,140,30);
        b2.setForeground(Color.WHITE);
        b2.setBackground(Color.BLACK);
        b2.addActionListener(this);
        panel.add(b2);

        setSize(850,500);
        setLayout(null);
        setLocation(300,250);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==b1){
            conn c = new conn();
            String radioBTN = null;
            if (r1.isSelected()){
                radioBTN = "Male";
            } else if (r2.isSelected()) {
                radioBTN = "Female";
            }
            String s1,s2,s3,s4,s5,s6,s7,s8 ;
            s1 = (String) comboBox.getSelectedItem();
            s2 = textFieldNumber.getText();
            s3 = textName.getText();
            s4 = radioBTN;
            s5 = textFieldDisease.getText();
            s6 = textFieldDeposite.getText();
            s7 = c1.getSelectedItem();
            s8 = date.getText();

            try{
                String q = "insert into patient_info values ('"+s1+"','"+s2+"','"+s3+"','"+s4+"','"+s5+"','"+s6+"','"+s7+"','"+s8+"')";
                String q1 = "update ROOM set AVAIBLE = 'Occupied' where ROOM_NO = "+s7;
                c.statement.executeUpdate(q);
                c.statement.executeUpdate(q1);

                JOptionPane.showMessageDialog(null,"ADDED SUCCESFULLY");

            }catch (Exception E){
                E.printStackTrace();
            }
        }else {
            setVisible(false);
        }

    }
    public static void main(String[] args) {
        new New_Patient();
    }
}
