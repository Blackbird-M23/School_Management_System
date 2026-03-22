package School.Management.System;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import net.proteanit.sql.*;

public class showTeachers extends JFrame implements ActionListener {
    JButton back, home, logout;
    JTable table;
    showTeachers()
    {
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JPanel p1 = new JPanel();
        p1.setLayout(null);
        p1.setBackground(new Color(154, 144, 135));
        p1.setBounds(0,0, 1600, 65);
        add(p1);

        logout = new JButton("Log out");
        logout.setBounds(1120, 30, 100, 30);
        logout.setForeground(new Color(28, 24, 24));
        logout.addActionListener(this);
        logout.setBorder(BorderFactory.createEmptyBorder());
        p1.add(logout);

        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/teacher.png"));
        Image i2 = img.getImage().getScaledInstance(70,70, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(50, 0, 70, 70);
        p1.add(image);

        JLabel jLabel = new JLabel("Teachers");
        jLabel.setBounds(130,0,200, 70);
        jLabel.setForeground(new Color(7, 63, 1));
        jLabel.setFont(new Font("monospaced", Font.BOLD, 35));
        p1.add(jLabel);

        JPanel p2 = new JPanel();
        p2.setLayout(null);
        p2.setBackground(new Color(255, 242, 188));
        p2.setBounds(0,560, 1400, 100);
        add(p2);

//        JPanel p4 = new JPanel();
//        p4.setLayout(null);
//        p4.setBackground(new Color(154, 155, 143));
//        p4.setBounds(215,75, 1400, 475);
//        add(p4);


        back = new JButton("Back");
        back.setBounds(480, 30, 90, 30);
        back.setForeground(new Color(255, 255, 255));
        back.setBackground(new Color(17, 180, 229));
        back.setBorder(BorderFactory.createEmptyBorder());
        back.addActionListener(this);
        p2.add(back);

        home = new JButton("Home");
        home.setBounds(600, 30, 90, 30);
        home.setForeground(new Color(255, 255, 255));
        home.setBackground(new Color(86, 119, 229));
        home.setBorder(BorderFactory.createEmptyBorder());
        home.addActionListener(this);
        p2.add(home);

        JLabel c1 = new JLabel("ID");
        c1.setBounds(17, 110, 30,20);
        add(c1);
        JLabel c2 = new JLabel("Teacher's name");
        c2.setBounds(110, 110, 100,20);
        add(c2);
        JLabel c3 = new JLabel("position");
        c3.setBounds(210, 110, 100,20);
        add(c3);
        JLabel c4 = new JLabel("NID");
        c4.setBounds(310, 110, 100,20);
        add(c4);
        JLabel c5 = new JLabel("Birth date");
        c5.setBounds(410, 110, 100,20);
        add(c5);
        JLabel c6 = new JLabel("Gender");
        c6.setBounds(510, 110, 100,20);
        add(c6);
        JLabel c7 = new JLabel("Phone");
        c7.setBounds(610, 110, 100,20);
        add(c7);
        JLabel c8 = new JLabel("Address");
        c8.setBounds(710, 110, 100,20);
        add(c8);
        JLabel c9 = new JLabel("Edu. Quali.");
        c9.setBounds(810, 110, 100,20);
        add(c9);
        JLabel c10 = new JLabel("Join date");
        c10.setBounds(910, 110, 100,20);
        add(c10);
        JLabel c11 = new JLabel("Subject Training");
        c11.setBounds(1010, 110, 100,20);
        add(c11);
        JLabel c12 = new JLabel("Master Trainer");
        c12.setBounds(1110, 110, 100,20);
        add(c12);
        JLabel c13 = new JLabel("Religion");
        c13.setBounds(1210, 110, 100,20);
        add(c13);


        table = new JTable();
        table.setBounds(10,130,1300,450);
        table.setForeground(Color.black);
        add(table);
//        JScrollPane sp = new JScrollPane(table);
//        add(sp);
        try{
            connect C = new connect();
            ResultSet rs = C.s.executeQuery("select * from teacher");
            table.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (Exception e) {
            e.printStackTrace();
        }

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == back)
        {
            setVisible(false);
            new teachers();
        }
        else if(e.getSource() == home)
        {
            setVisible(false);
            new dashBoard();
        }
        else if(e.getSource() == logout)
        {
            setVisible(false);
            new login();
        }
    }

    public static void main(String[] args) {
        new showTeachers();
    }
}
