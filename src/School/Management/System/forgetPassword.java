package School.Management.System;


import com.mysql.cj.protocol.Resultset;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class forgetPassword extends JFrame implements ActionListener {

    JTextField tfUser, tfId, tfPhone, tfPass;
    JButton bSearch, retrieve, backBtn;

    forgetPassword()
    {
        setBounds(250, 200, 850, 390);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/forgotpass.png"));
        Image i2 = img.getImage().getScaledInstance(200,200, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(565, 30, 200, 200);
        add(image);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(10, 0, 490, 400);
        panel.setBackground(new Color(239, 218, 218));
        add(panel);

        JLabel ID = new JLabel("ID no.");
        ID.setBounds(25,20,90,25);
        ID.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(ID);

        tfId = new JTextField();
        tfId.setBounds(120, 20, 150, 30);
        tfId.setBorder(BorderFactory.createEmptyBorder());
        panel.add(tfId);

        bSearch = new JButton("Search");
        bSearch.setBounds(300, 20, 90, 30);
        bSearch.setForeground(new Color(255, 255, 255));
        bSearch.setBackground(new Color(255, 187, 117));
        bSearch.setBorder(BorderFactory.createEmptyBorder());
        bSearch.addActionListener(this);
        panel.add(bSearch);

        JLabel userName = new JLabel("username");
        userName.setBounds(25,60,90,25);
        userName.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(userName);

        tfUser = new JTextField();
        tfUser.setBounds(120, 60, 150, 30);
        tfUser.setBorder(BorderFactory.createEmptyBorder());
        panel.add(tfUser);

        JLabel lSq = new JLabel("Sequrity Question :");
        lSq.setBounds(25,100,150,25);
        lSq.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 14));
        lSq.setForeground(new Color(5, 156, 229));
        panel.add(lSq);

        JLabel lPhone = new JLabel("phone no.");
        lPhone.setBounds(25,140,90,25);
        lPhone.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(lPhone);

        tfPhone = new JTextField();
        tfPhone.setBounds(120, 140, 150, 30);
        tfPhone.setBorder(BorderFactory.createEmptyBorder());
        panel.add(tfPhone);

        retrieve = new JButton("Retrieve");
        retrieve.setBounds(300, 140, 90, 30);
        retrieve.setForeground(new Color(208, 255, 143));
        retrieve.setBackground(new Color(0, 171, 74));
        retrieve.setBorder(BorderFactory.createEmptyBorder());
        retrieve.addActionListener(this);
        panel.add(retrieve);

        JLabel lPass = new JLabel("Password");
        lPass.setBounds(25,180,90,25);
        lPass.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(lPass);

        tfPass = new JTextField();
        tfPass.setBounds(120, 180, 150, 30);
        tfPass.setBorder(BorderFactory.createEmptyBorder());
        panel.add(tfPass);


        backBtn = new JButton("Back");
        backBtn.setBounds(200,260,100,25);
        backBtn.setBackground(Color.white);
        backBtn.setForeground(new Color(229, 17, 91));
        backBtn.setBorder(new LineBorder(new Color(77, 208, 225)));
        backBtn.addActionListener(this);
        panel.add(backBtn);


        setVisible(true);
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == bSearch)
        {
            try{
                //String
                String q = "select * from account where id = '"+tfId.getText()+"' ";
                connect c = new connect();

                ResultSet rs = c.s.executeQuery(q);

                while(rs.next())
                {
                    tfId.setText(rs.getString("id"));
                    tfUser.setText(rs.getString("username"));
                }
            }
            catch(Exception e1){
                e1.printStackTrace();
            }
        }
        else if(e.getSource() == retrieve)
        {
            try{
                //String
                String q = "select * from account where phone = '"+tfPhone.getText()+"' and id = '"+tfId.getText()+"' ";
                connect c = new connect();

                ResultSet rs = c.s.executeQuery(q);

                while(rs.next())
                {
                    tfPass.setText(rs.getString("pass"));   }
                }
            catch(Exception e1){
                e1.printStackTrace();
            }

        }
        else {
            setVisible(false);
            new login();
        }
    }

    public static void main(String[] args) {
        new forgetPassword();
    }
}
