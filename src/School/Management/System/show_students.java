package School.Management.System;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class show_students extends JFrame implements ActionListener {
    JButton class1s, class2s, class3s, class4s, class5s, back, logout, home;
    JTable table;
    JPanel p3;
    show_students()
    {
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JPanel p1 = new JPanel();
        p1.setLayout(null);
        p1.setBackground(new Color(125, 241, 131));
        p1.setBounds(0,0, 1600, 65);
        add(p1);

        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/exam.png"));
        Image i2 = img.getImage().getScaledInstance(70,70, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(50, 0, 70, 70);
        p1.add(image);

        JLabel jLabel = new JLabel("Show Students");
        jLabel.setBounds(130,0,260, 70);
        jLabel.setForeground(new Color(0, 0, 0));
        jLabel.setFont(new Font("serif", Font.BOLD, 40));
        p1.add(jLabel);

        home = new JButton("home");
        home.setBounds(1000, 30, 100, 30);
        home.setForeground(new Color(28, 24, 24));
        home.addActionListener(this);
        home.setBorder(BorderFactory.createEmptyBorder());
        p1.add(home);

        logout = new JButton("Log out");
        logout.setBounds(1120, 30, 100, 30);
        logout.setForeground(new Color(28, 24, 24));
        logout.addActionListener(this);
        logout.setBorder(BorderFactory.createEmptyBorder());
        p1.add(logout);

        JPanel p2 = new JPanel();
        p2.setLayout(null);
        p2.setBackground(new Color(173, 214, 255));
        p2.setBounds(0,80, 190, 600);
        add(p2);

        p3 = new JPanel();
        p3.setLayout(new BorderLayout());
        p3.setBackground(new Color(250, 219, 219));
        p3.setBounds(195,80, 1080, 200);
        add(p3);


        class1s = new JButton("Class 1");
        class1s.setBounds(45, 100, 120, 30);
        class1s.setForeground(new Color(28, 24, 24));
        class1s.addActionListener(this);
        class1s.setBorder(BorderFactory.createEmptyBorder());
        p2.add(class1s);

        class2s = new JButton("Class 2");
        class2s.setBounds(45, 160, 120, 30);
        class2s.setForeground(new Color(28, 24, 24));
        class2s.addActionListener(this);
        class2s.setBorder(BorderFactory.createEmptyBorder());
        p2.add(class2s);

        class3s = new JButton("Class 3");
        class3s.setBounds(45, 220, 120, 30);
        class3s.setForeground(new Color(28, 24, 24));
        class3s.addActionListener(this);
        class3s.setBorder(BorderFactory.createEmptyBorder());
        p2.add(class3s);

        class4s = new JButton("Class 4");
        class4s.setBounds(45, 280, 120, 30);
        class4s.setForeground(new Color(28, 24, 24));
        class4s.addActionListener(this);
        class4s.setBorder(BorderFactory.createEmptyBorder());
        p2.add(class4s);

        class5s = new JButton("Class 5");
        class5s.setBounds(45, 340, 120, 30);
        class5s.setForeground(new Color(28, 24, 24));
        class5s.addActionListener(this);
        class5s.setBorder(BorderFactory.createEmptyBorder());
        p2.add(class5s);

        back = new JButton("Back");
        back.setBounds(45, 460, 120, 30);
        back.setForeground(new Color(255, 255, 255));
        back.setBackground(Color.BLUE);
        back.addActionListener(this);
        back.setBorder(BorderFactory.createEmptyBorder());
        p2.add(back);

        table = new JTable();
        //table.setBounds(10,50,700,450);
        table.setForeground(Color.black);
        // Create a JScrollPane and add the JTable to it
        JScrollPane jScrollPane = new JScrollPane(table);
        // Create a JPanel and add the JScrollPane to it
        p3.add(jScrollPane, BorderLayout.CENTER);
        table.setDefaultEditor(Object.class, null);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        connect con = new connect();



        if(e.getSource() == class1s)
        {
            try{
                connect C = new connect();
                ResultSet rs = C.s.executeQuery("select * from class1");
                table.setModel(DbUtils.resultSetToTableModel(rs));
            } catch (Exception e1) {
                e1.printStackTrace();
            }
        }
        else if(e.getSource() == class2s)
        {
            try{
                connect C = new connect();
                ResultSet rs = C.s.executeQuery("select * from class2");
                table.setModel(DbUtils.resultSetToTableModel(rs));
            } catch (Exception e1) {
                e1.printStackTrace();
            }
        }
        else if(e.getSource() == class3s)
        {
            try{
                connect C = new connect();
                ResultSet rs = C.s.executeQuery("select * from class3");
                table.setModel(DbUtils.resultSetToTableModel(rs));
            } catch (Exception e1) {
                e1.printStackTrace();
            }
        }
        else if(e.getSource() == class4s)
        {
            try{
                connect C = new connect();
                ResultSet rs = C.s.executeQuery("select * from class4");
                table.setModel(DbUtils.resultSetToTableModel(rs));
            } catch (Exception e1) {
                e1.printStackTrace();
            }
        }
        else if(e.getSource() == class5s)
        {
            try{
                connect C = new connect();
                ResultSet rs = C.s.executeQuery("select * from class5");
                table.setModel(DbUtils.resultSetToTableModel(rs));
            } catch (Exception e1) {
                e1.printStackTrace();
            }
        }
        else if(e.getSource() == back){
            setVisible(false);
            new addStudent();
        }
        else if(e.getSource() == logout)
        {
            setVisible(false);
            new login();
        }
        else if(e.getSource() == home)
        {
            setVisible(false);
            new dashBoard();
        }
    }

    public static void main(String[] args) {
        new show_students();
    }
}
