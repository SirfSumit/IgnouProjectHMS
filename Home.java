package hospital.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Home extends JFrame {
    Home(){

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(5,160,1600,700);
        panel.setBackground(new Color(90,156,163));
        add(panel);

        JPanel panel1 = new JPanel();
        panel1.setLayout(null);
        panel1.setBounds(5,5,1600,150);
        panel1.setBackground(new Color(80,145,170));
        add(panel1);

        JButton btn1 = new JButton("PATIENT");
        btn1.setBounds(30,15,300,30);
        btn1.setBackground(new Color(246,215,118));
        panel1.add(btn1);
        btn1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JButton pbt1 = new JButton("Add Patient");
                pbt1.setBounds(32,48,120,28);
                pbt1.setBackground(new Color(246,241,110));
                panel1.add(pbt1);
                pbt1.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        new New_Patient();
                    }
                });

                JButton pbtn2 = new JButton("Discharge Patent");
                pbtn2.setBounds(180,48,120,28);
                pbtn2.setBackground(new Color(246,241,110));
                panel1.add(pbtn2);
                pbtn2.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        new patient_discharge();
                    }
                });

                JButton pbt3 = new JButton("Update");
                pbt3.setBounds(32,80,120,28);
                pbt3.setBackground(new Color(246,241,110));
                panel1.add(pbt3);
                pbt3.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) { new update(); }
                });

                JButton pbt4 = new JButton("info Patient");
                pbt4.setBounds(180,80,120,28);
                pbt4.setBackground(new Color(246,241,110));
                panel1.add(pbt4);
                pbt4.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) { new Patient_Info();
                    }
                });
            }
        });


        JButton btn2 = new JButton("Depar. & ROOM");
        btn2.setBounds(370,15,300,30);
        btn2.setBackground(new Color(246,215,118));
        panel1.add(btn2);
        btn2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                JButton rbt1 = new JButton("DEPARTMENT");
                rbt1.setBounds(372,48,120,28);
                rbt1.setBackground(new Color(246,241,110));
                panel1.add(rbt1);
                rbt1.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        new Department();
                    }
                });

                JButton rbt2 = new JButton("SEARCH ROOM");
                rbt2.setBounds(520,48,120,28);
                rbt2.setBackground(new Color(246,241,110));
                panel1.add(rbt2);
                rbt2.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        new Search_Room();
                    }
                });

                JButton rbt3 = new JButton("ROOM");
                rbt3.setBounds(372,80,120,28);
                rbt3.setBackground(new Color(246,241,110));
                panel1.add(rbt3);
                rbt3.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        new Room();

                    }
                });
            }
        });

        JButton btn3 = new JButton("HOS. & AMB.");
        btn3.setBounds(710,15,300,30);
        btn3.setBackground(new Color(245,215,118));
        panel1.add(btn3);
        btn3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                JButton hbt1 = new JButton("AMBULANCE");
                hbt1.setBounds(732,48,120,28);
                hbt1.setBackground(new Color(246,241,110));
                panel1.add(hbt1);
                hbt1.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) { new Ambulance();
                    }
                });

                JButton hbt2 = new JButton("EMPLOYEE INFO");
                hbt2.setBounds(880,48,120,28);
                hbt2.setBackground(new Color(246,241,110));
                panel1.add(hbt2);
                hbt2.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        new employee_info();
                    }
                });
            }
        });

        JButton lout = new JButton("LOG-OUT");
        lout.setBounds(1050,15,300,40);
        lout.setBackground(new Color(245,215,118));
        panel1.add(lout);
        lout.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //System.exit("512");
            }
        });

        setSize(1950,1090);
        getContentPane().setBackground(Color.pink);
        setLayout(null);
        setVisible(true);

    }

    public static void main(String[] args) {
        new Home();
    }
}
