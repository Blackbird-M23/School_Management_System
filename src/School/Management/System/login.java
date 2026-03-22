package School.Management.System;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class login extends JFrame implements ActionListener {

    JButton loginbtn, signupbtn, forgetbtn;
    JTextField tfusername;
    JPasswordField pfpassword;

    login()
    {
        setSize(900,400);
        setLocation(200,170);
        setLayout(null);

        getContentPane().setBackground(Color.white);

        JPanel p1 = new JPanel();
        p1.setBackground(Color.ORANGE);
        p1.setBounds(0,0, 370, 400);
        p1.setLayout(null);
        add(p1);

        JPanel p2 = new JPanel();
        p2.setLayout(null);
        p2.setBackground(new Color(163, 229, 86));
        p2.setBounds(370, 0, 530, 400);
        add(p2);

        JLabel lusername = new JLabel("Username");
        lusername.setBounds(60,20,100,25);
        lusername.setFont(new Font("SAN SERIF", Font.PLAIN, 20));
        p2.add(lusername);

        tfusername = new JTextField();
        tfusername.setBounds(60, 55, 300, 30);
        tfusername.setBorder(BorderFactory.createEmptyBorder());
        p2.add(tfusername);

        JLabel lpassword = new JLabel("Password");
        lpassword.setBounds(60,95,100,25);
        lpassword.setFont(new Font("SAN SERIF", Font.PLAIN, 20));
        p2.add(lpassword);

        pfpassword = new JPasswordField();
        pfpassword.setBounds(60, 130, 300, 30);
        pfpassword.setBorder(BorderFactory.createEmptyBorder());
        p2.add(pfpassword);

        loginbtn = new JButton("Login");
        loginbtn.setBounds(60, 200, 100, 25);
        loginbtn.setBackground(new Color(91, 164, 58));
        loginbtn.setForeground(Color.white);
        loginbtn.setBorder(new LineBorder(new Color(32, 187, 15)));
        loginbtn.addActionListener(this);
        p2.add(loginbtn);

        signupbtn = new JButton("Signup");
        signupbtn.setBounds(210, 200, 100, 25);
        signupbtn.setBackground(new Color(17, 171, 125));
        signupbtn.setForeground(Color.white);
        signupbtn.setBorder(new LineBorder(new Color(5, 170, 185)));
        signupbtn.addActionListener(this);
        p2.add(signupbtn);

        JLabel forgetlabel = new JLabel("Can't remember password?");
        forgetlabel.setFont(new Font("Tahoma", Font.ITALIC, 12));
        forgetlabel.setBounds(60,300,170,25);
        forgetlabel.setForeground(new Color(229, 36, 71));
        p2.add(forgetlabel);

        forgetbtn = new JButton("Forgot password");
        forgetbtn.setBounds(235, 300, 120, 25);
        forgetbtn.setBackground(new Color(225, 46, 121));
        forgetbtn.setForeground(Color.white);
        forgetbtn.setBorder(new LineBorder(new Color(182, 5, 32)));
        forgetbtn.addActionListener(this);
        p2.add(forgetbtn);


        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/login.gif"));
        Image i2 = i1.getImage().getScaledInstance(370,300, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(20,35,360,300);
        p1.add(image);


        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == loginbtn) {
            try{
                connect c = new connect();
                String user = tfusername.getText();
                String password = pfpassword.getText();

                String q = "select * from account where username = '"+user+"' and pass = '"+password+"' ";
                ResultSet resultset = c.s.executeQuery(q);
                if(resultset.next())
                {
                    setVisible(false);
                    new loading();
//                    {
//                        @Override
//                        public void run() {
//
//                    }
//                    };
                }
                else{
                    if(user.isEmpty() || password.isEmpty())
                    {
                        JOptionPane.showMessageDialog(this,
                                "Please enter all fields",
                                "Try again",
                                JOptionPane.ERROR_MESSAGE
                        );
                        return;
                    }
                    else JOptionPane.showMessageDialog(null, "incorrect username or password");
                }

            }
            catch (Exception e1)
            {
                e1.printStackTrace();
            }
        }
        else if(e.getSource() == signupbtn)
        {
            setVisible(false);
            new signup();
        }
        else{
            setVisible(false);
            new forgetPassword();
        }
    }

    public static void main(String[] args) {
        new login();
    }
}
