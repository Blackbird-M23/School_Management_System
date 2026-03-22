package School.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


public class showMarks extends JFrame implements ActionListener {

    JButton class1s, class2s, class3s, class4s, class5s, back, home, logout;
    showMarks(){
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

        JLabel jLabel = new JLabel("Marks");
        jLabel.setBounds(130,0,170, 70);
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
        p2.setBounds(0,80, 200, 600);
        add(p2);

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

        JLabel c1 = new JLabel("Class");
        c1.setBounds(270, 80, 60,20);
        add(c1);
        JLabel c2 = new JLabel("Roll");
        c2.setBounds(380, 80, 100,20);
        add(c2);
        JLabel c3 = new JLabel("Student_name");
        c3.setBounds(460, 80, 100,20);
        add(c3);
        JLabel c4 = new JLabel("term");
        c4.setBounds(570, 80, 100,20);
        add(c4);
        JLabel c5 = new JLabel("Bangla");
        c5.setBounds(670, 80, 50,20);
        add(c5);
        JLabel c6 = new JLabel("English");
        c6.setBounds(780, 80, 50,20);
        add(c6);
        JLabel c7 = new JLabel("Math");
        c7.setBounds(890, 80, 100,20);
        add(c7);
        JLabel c8 = new JLabel("Arts_crafts");
        c8.setBounds(980, 80, 100,20);
        add(c8);
        JLabel c9 = new JLabel("Science");
        c9.setBounds(1070, 80, 100,20);
        add(c9);
        JLabel c10 = new JLabel("Social_science");
        c10.setBounds(1160, 80, 100,20);
        add(c10);


        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        connect con = new connect();
        JTable table = new JTable();
        table.setBounds(260, 120, 1000, 600);
        add(table);
//        JScrollPane sp = new JScrollPane(table);
//        add(sp);
        if(e.getSource() == class1s)
        {
            try{
                String q = "select * from class1res";
                PreparedStatement ps = con.c.prepareStatement(q);
                ResultSet rs = ps.executeQuery();
                table.setModel(net.proteanit.sql.DbUtils.resultSetToTableModel(rs));
            }
            catch (Exception ex)
            {
                JOptionPane.showMessageDialog(rootPane, ex);
            }
        }
        else if(e.getSource() == class2s)
        {
            try{
                String q = "select * from class2res";
                PreparedStatement ps = con.c.prepareStatement(q);
                ResultSet rs = ps.executeQuery();
                table.setModel(net.proteanit.sql.DbUtils.resultSetToTableModel(rs));
            }
            catch (Exception ex)
            {
                JOptionPane.showMessageDialog(rootPane, ex);
            }
        }
        else if(e.getSource() == class3s)
        {
            try{
                String q = "select * from class3res";
                PreparedStatement ps = con.c.prepareStatement(q);
                ResultSet rs = ps.executeQuery();
                table.setModel(net.proteanit.sql.DbUtils.resultSetToTableModel(rs));
            }
            catch (Exception ex)
            {
                JOptionPane.showMessageDialog(rootPane, ex);
            }
        }
        else if(e.getSource() == class4s)
        {
            try{
                String q = "select * from class4res";
                PreparedStatement ps = con.c.prepareStatement(q);
                ResultSet rs = ps.executeQuery();
                table.setModel(net.proteanit.sql.DbUtils.resultSetToTableModel(rs));
            }
            catch (Exception ex)
            {
                JOptionPane.showMessageDialog(rootPane, ex);
            }
        }
        else if(e.getSource() == class5s)
        {
            try{
                String q = "select * from class5res";
                PreparedStatement ps = con.c.prepareStatement(q);
                ResultSet rs = ps.executeQuery();
                table.setModel(net.proteanit.sql.DbUtils.resultSetToTableModel(rs));
            }
            catch (Exception ex)
            {
                JOptionPane.showMessageDialog(rootPane, ex);
            }
        }
        else if(e.getSource() == back)
        {
            setVisible(false);
            new marks();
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
        new showMarks();
    }
}
