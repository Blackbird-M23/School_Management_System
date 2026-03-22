package School.Management.System;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class fee_history extends JFrame implements ActionListener {

    JButton back, logout;
    JTable table;
    fee_history()
    {
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JPanel p1 = new JPanel();
        p1.setLayout(null);
        p1.setBackground(new Color(255, 198, 12));
        p1.setBounds(0,0, 1600, 65);
        add(p1);

        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/history.png"));
        Image i2 = img.getImage().getScaledInstance(70,70, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(50, 0, 70, 70);
        p1.add(image);

        JLabel jLabel = new JLabel("History");
        jLabel.setBounds(130,0,170, 70);
        jLabel.setForeground(new Color(0, 0, 0));
        jLabel.setFont(new Font("serif", Font.BOLD, 40));
        p1.add(jLabel);

        logout = new JButton("Log out");
        logout.setBounds(1120, 30, 100, 30);
        logout.setForeground(new Color(28, 24, 24));
        logout.addActionListener(this);
        logout.setBorder(BorderFactory.createEmptyBorder());
        p1.add(logout);

        JPanel p2 = new JPanel();
        p2.setLayout(new BorderLayout());
        p2.setBackground(new Color(255, 234, 234));
        p2.setBounds(0,80, 1300, 500);
        add(p2);

        JPanel p4 = new JPanel();
        p4.setLayout(null);
        p4.setBackground(new Color(17, 180, 229));
        p4.setBounds(0,600, 1300, 60);
        add(p4);

        back = new JButton("Back");
        back.setBounds(580, 10, 90, 30);
        back.setForeground(new Color(255, 176, 147));
        back.setBackground(new Color(255, 255, 255));
        back.setBorder(BorderFactory.createEmptyBorder());
        back.addActionListener(this);
        p4.add(back);

//        String[] columnNames = {"First Name", "Last Name", "Age"};
//        Object[][] data ={};
//
//        // Create a JTable with the data and column names
//        JTable jTable = new JTable(data, columnNames);
//        p2.add(jTable);

        table = new JTable();
        //table.setBounds(0,80,1300,450);
        table.setForeground(Color.black);

        // Create a JScrollPane and add the JTable to it
        JScrollPane jScrollPane = new JScrollPane(table);

        // Create a JPanel and add the JScrollPane to it

        p2.add(jScrollPane, BorderLayout.CENTER);
        table.setDefaultEditor(Object.class, null);

        try{
            connect C = new connect();
            ResultSet rs = C.s.executeQuery("select * from fee");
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
            new fee();
        }
        else if(e.getSource() == logout)
        {
            setVisible(false);
            new login();
        }
    }

    public static void main(String[] args) {
        new fee_history();
    }
}
