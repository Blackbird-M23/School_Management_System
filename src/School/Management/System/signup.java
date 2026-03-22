package School.Management.System;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class signup extends JFrame implements ActionListener {

    JButton createBtn, backBtn;
    JTextField tfUsername, tfIDno, tfAddress, tfEmail, tfPhone;
    JPasswordField pfPass, pfConfirmPass;

    signup()
    {
        setBounds(230, 100, 900, 500);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JPanel p1 = new JPanel();
        p1.setBackground(new Color(113, 193, 233));
        p1.setBounds(0,0, 500, 780);
        p1.setLayout(null);
        add(p1);

        JLabel lusername = new JLabel("Username ");
        lusername.setBounds(50,20,90,25);
        lusername.setFont(new Font("Tahoma", Font.BOLD, 14));
        p1.add(lusername);

        tfUsername = new JTextField();
        tfUsername.setBounds(140, 20, 300, 30);
        tfUsername.setBorder(BorderFactory.createEmptyBorder());
        p1.add(tfUsername);

        JLabel lIDno = new JLabel("ID number ");
        lIDno.setBounds(50,60,90,25);
        lIDno.setFont(new Font("Tahoma", Font.BOLD, 14));
        p1.add(lIDno);

        tfIDno = new JTextField();
        tfIDno.setBounds(140, 60, 300, 30);
        tfIDno.setBorder(BorderFactory.createEmptyBorder());
        p1.add(tfIDno);

        JLabel lPhone = new JLabel("Phone No. ");
        lPhone.setBounds(50,100,90,25);
        lPhone.setFont(new Font("Tahoma", Font.BOLD, 14));
        p1.add(lPhone);

        tfPhone = new JTextField();
        tfPhone.setBounds(140, 100, 300, 30);
        tfPhone.setBorder(BorderFactory.createEmptyBorder());
        p1.add(tfPhone);

        JLabel lEmail = new JLabel("Email ");
        lEmail.setBounds(50,140,90,25);
        lEmail.setFont(new Font("Tahoma", Font.BOLD, 14));
        p1.add(lEmail);

        tfEmail = new JTextField();
        tfEmail.setBounds(140, 140, 300, 30);
        tfEmail.setBorder(BorderFactory.createEmptyBorder());
        p1.add(tfEmail);

        JLabel lAddress = new JLabel("Address ");
        lAddress.setBounds(50,180,90,25);
        lAddress.setFont(new Font("Tahoma", Font.BOLD, 14));
        p1.add(lAddress);

        tfAddress = new JTextField();
        tfAddress.setBounds(140, 180, 300, 30);
        tfAddress.setBorder(BorderFactory.createEmptyBorder());
        p1.add(tfAddress);

        JLabel lPass = new JLabel("Password ");
        lPass.setBounds(50,220,90,25);
        lPass.setFont(new Font("Tahoma", Font.BOLD, 14));
        p1.add(lPass);

        pfPass = new JPasswordField();
        pfPass.setBounds(140, 220, 300, 30);
        pfPass.setBorder(BorderFactory.createEmptyBorder());
        p1.add(pfPass);

        JLabel lConfirmPass = new JLabel("Confirm ");
        lConfirmPass.setBounds(50,255,90,25);
        lConfirmPass.setFont(new Font("Tahoma", Font.BOLD, 14));
        p1.add(lConfirmPass);
        JLabel lConfirmPass2 = new JLabel("Password ");
        lConfirmPass2.setBounds(50,270,90,25);
        lConfirmPass2.setFont(new Font("Tahoma", Font.BOLD, 14));
        p1.add(lConfirmPass2);

        pfConfirmPass = new JPasswordField();
        pfConfirmPass.setBounds(140, 260, 300, 30);
        pfConfirmPass.setBorder(BorderFactory.createEmptyBorder());
        p1.add(pfConfirmPass);

        createBtn = new JButton("Create");
        createBtn.setBounds(100,360,100,25);
        createBtn.setBackground(new Color(17, 180, 229));
        createBtn.setForeground(Color.white);
        createBtn.setBorder(new LineBorder(new Color(77, 208, 225)));
        createBtn.addActionListener(this);
        p1.add(createBtn);

        backBtn = new JButton("Back");
        backBtn.setBounds(240,360,100,25);
        backBtn.setBackground(Color.white);
        backBtn.setForeground(new Color(229, 17, 91));
        backBtn.setBorder(new LineBorder(new Color(77, 208, 225)));
        backBtn.addActionListener(this);
        p1.add(backBtn);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/signup.gif"));
        Image i2 = i1.getImage().getScaledInstance(300,267, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(550,80,300,267);
        add(image);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == createBtn){
            String username = tfUsername.getText();
            String ID = tfIDno.getText();
            String email = tfEmail.getText();
            String phone = tfPhone.getText();
            String address = tfAddress.getText();
            String password = pfPass.getText();
            String confirmPass = pfConfirmPass.getText();



            if(username.isEmpty() || ID.isEmpty() || email.isEmpty() || phone.isEmpty() || address.isEmpty() || password.isEmpty() || confirmPass.isEmpty() )
            {
                JOptionPane.showMessageDialog(this,
                        "Please enter all fields",
                        "Try again",
                        JOptionPane.ERROR_MESSAGE
                        );
                return;
            }
            if(!password.equals(confirmPass))
            {
                JOptionPane.showMessageDialog(this,
                        "Confirm Password does not match",
                        "Try again",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            String query = "insert into account values('"+username+"', '"+ID+"', '"+email+"', '"+phone+"', '"+address+"', '"+password+"', '"+confirmPass+"' )";

            try {
                connect c = new connect();
                c.s.executeUpdate(query);

                JOptionPane.showMessageDialog(null, "Account created successfully");

                setVisible(false);
                new login();

            }catch(Exception exception)
            {
                exception.printStackTrace();
            }

        }
        else if(e.getSource() == backBtn){
            setVisible(false);
            new login();
        }
    }

    public static void main(String[] args) {
        new signup();
    }
}
