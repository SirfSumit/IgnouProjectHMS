package hospital.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {

    JTextField textField;
    JPasswordField jPasswordField;
    JButton b1,b2;

    Login(){

        JLabel namelabel = new JLabel("USERNAME");
        namelabel.setBounds(40,20,100,30);
        namelabel.setFont(new Font("Tahoma",Font.BOLD,16));
        add(namelabel);

        JLabel password = new JLabel("Password");
        password.setBounds(40,75,100,30);
        password.setFont(new Font("Tahoma",Font.BOLD,16));
        add(password);

        textField = new JTextField();
        textField.setBounds(150,20,150,30);
        textField.setFont(new Font("Tahoma",Font.PLAIN,14));
        textField.setBackground(new Color(255,125,125));
        add(textField);

        jPasswordField = new JPasswordField();
        jPasswordField.setBounds(150,75,150,30);
        jPasswordField.setFont(new Font("Tahoma",Font.PLAIN,14));
        jPasswordField.setBackground(new Color(255,125,125));
        add(jPasswordField);


        JLabel rno = new JLabel("ENO.:2252473682");
        rno.setBounds(330,140,150,30);
        rno.setFont(new Font("Tahoma",Font.BOLD,14));
        add(rno);

        b1 = new JButton("Log-In");
        b1.setBounds(40,140,120,30);
        b1.setFont(new Font("serif",Font.BOLD,15));
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.red);
        b1.addActionListener(this);
        add(b1);

        b2 = new JButton("Cancle");
        b2.setBounds(180,140,120,30);
        b2.setFont(new Font("serif",Font.BOLD,15));
        b2.setBackground(Color.BLACK);
        b2.setForeground(Color.red);
        b2.addActionListener(this);
        add(b2);


        getContentPane().setBackground(new Color(190,165,170));
        setSize(750,300);
        setLocation(400,270);
        setLayout(null);
        setVisible(true);
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1){
            try{
                conn c = new conn();
                String user = textField.getText();
                String Ps = jPasswordField.getText();

                String q = "select * from login where ID = '"+user+"' and Pswd = '"+Ps+"'";
                ResultSet  resultSet = c.statement.executeQuery(q);

                if (resultSet.next()){
                    new Home();
                }else {
                    JOptionPane.showMessageDialog(null,"Invalid");
                }

            }catch (Exception E){
                E.printStackTrace();
            }

        }else {
            System.exit(25);
        }

    }

    public static void main(String[] args) {
        new Login();
    }
}
