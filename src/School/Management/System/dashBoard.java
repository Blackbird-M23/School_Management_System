package School.Management.System;

import com.mysql.cj.protocol.Resultset;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class dashBoard extends JFrame implements ActionListener {

    JButton stud, teacher , fee, routine, logout;
    int count = 0;
    dashBoard()
    {
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);


        JPanel p1 = new JPanel();
        p1.setLayout(null);
        p1.setBackground(new Color(255, 79, 79));
        p1.setBounds(0,0, 1600, 65);
        add(p1);

        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/dashboard.png"));
        Image i2 = img.getImage().getScaledInstance(70,70, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(50, 0, 70, 70);
        p1.add(image);

        JLabel jLabel = new JLabel("Dashboard");
        jLabel.setBounds(130,0,170, 70);
        jLabel.setForeground(new Color(15, 1, 16));
        jLabel.setFont(new Font("tahoma", Font.BOLD, 30));
        p1.add(jLabel);

        logout = new JButton("Log out");
        logout.setBounds(1120, 30, 100, 30);
        logout.setForeground(new Color(28, 24, 24));
        logout.addActionListener(this);
        logout.setBorder(BorderFactory.createEmptyBorder());
        p1.add(logout);

        JPanel p2 = new JPanel();
        p2.setLayout(null);
        p2.setBackground(new Color(255, 169, 0));
        p2.setBounds(0,65, 350, 900);
        add(p2);

        JPanel p3 = new JPanel();
        p3.setLayout(null);
        p3.setBackground(new Color(250, 123, 29));
        p3.setBounds(355,65, 350, 900);
        add(p3);

        JPanel p4 = new JPanel();
        p4.setLayout(null);
        p4.setBackground(new Color(255, 89, 0));
        p4.setBounds(710,65, 300, 900);
        add(p4);

        JPanel p5 = new JPanel();
        p5.setLayout(null);
        p5.setBackground(new Color(255, 59, 32));
        p5.setBounds(1015,65, 300, 900);
        add(p5);

        ImageIcon img2 = new ImageIcon(ClassLoader.getSystemResource("icon/students.png"));
        Image im2 = img2.getImage().getScaledInstance(110,110, Image.SCALE_DEFAULT);
        ImageIcon im3 = new ImageIcon(im2);
        stud = new JButton(im3);
        stud.setBounds(110, 160, 110, 110);
        stud.setBackground(new Color(255, 169, 0));
        stud.setBorder(BorderFactory.createEmptyBorder());
        stud.addActionListener(this);
        p2.add(stud);
        JLabel stud = new JLabel("Student");
        stud.setBounds(110,280,170, 70);
        stud.setForeground(new Color(3, 3, 3));
        stud.setFont(new Font("arial", Font.BOLD | Font.ITALIC, 30));
        p2.add(stud);


//        try {
//            connect c = new connect();
//            rs1 = c.s.executeQuery("SELECT COUNT(*) FROM class1");
//            count += rs1.getInt(1);
////             rs2 = c.s.executeQuery("SELECT COUNT(*) FROM class2");
////             rs3 = c.s.executeQuery("SELECT COUNT(*) FROM class3");
////            rs4 = c.s.executeQuery("SELECT COUNT(*) FROM class4");
////             rs5 = c.s.executeQuery("SELECT COUNT(*) FROM class5");
//            //  + rs2.getInt(1) + rs3.getInt(1) + rs4.getInt(1) + rs5.getInt(1);
//            JOptionPane.showMessageDialog(null, "There are " + count + " items in the database.");
//        }catch (Exception e)
//        {
//            e.printStackTrace();
   //     }

//        JLabel tot = new JLabel("Total : " + count);
//        tot.setBounds(110,400,170, 40);
//        tot.setForeground(new Color(3, 3, 3));
//        tot.setFont(new Font("arial", Font.BOLD | Font.ITALIC, 30));
//        p2.add(tot);


//
//
//        JLabel maleT = new JLabel("Male :");
//        maleT.setBounds(110,460,170, 40);
//        maleT.setForeground(new Color(3, 3, 3));
//        maleT.setFont(new Font("arial", Font.BOLD | Font.ITALIC, 30));
//        p2.add(maleT);
//
//        JLabel femaleT = new JLabel("Female :");
//        femaleT.setBounds(110,520,170, 40);
//        femaleT.setForeground(new Color(3, 3, 3));
//        femaleT.setFont(new Font("arial", Font.BOLD | Font.ITALIC, 30));
//        p2.add(femaleT);



        ImageIcon timg = new ImageIcon(ClassLoader.getSystemResource("icon/teacher.png"));
        Image timg2 = timg.getImage().getScaledInstance(110,110, Image.SCALE_DEFAULT);
        ImageIcon timg3 = new ImageIcon(timg2);
        teacher = new JButton(timg3);
        teacher.setBounds(110, 160, 110, 110);
        teacher.setBackground(new Color(250, 123, 29));
        teacher.setBorder(BorderFactory.createEmptyBorder());
        teacher.addActionListener(this);
        p3.add(teacher);
        JLabel teach = new JLabel("Teacher");
        teach.setBounds(110,280,170, 70);
        teach.setForeground(new Color(0, 0, 0));
        teach.setFont(new Font("arial", Font.BOLD | Font.ITALIC, 30));
        p3.add(teach);

        ImageIcon fimg2 = new ImageIcon(ClassLoader.getSystemResource("icon/accounting.png"));
        Image fim2 = fimg2.getImage().getScaledInstance(110,110, Image.SCALE_DEFAULT);
        ImageIcon fim3 = new ImageIcon(fim2);
        fee = new JButton(fim3);
        fee.setBounds(90, 160, 110, 110);
        fee.setBackground(new Color(255, 134, 66));
        fee.setBorder(BorderFactory.createEmptyBorder());
        fee.addActionListener(this);
        p4.add(fee);
        JLabel lf = new JLabel("Fee");
        lf.setBounds(130,280,170, 70);
        lf.setForeground(new Color(3, 3, 3));
        lf.setFont(new Font("arial", Font.BOLD | Font.ITALIC, 30));
        p4.add(lf);

        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/routine.png"));
        Image imageIcon2 = imageIcon.getImage().getScaledInstance(110,110, Image.SCALE_DEFAULT);
        ImageIcon imageIcon3 = new ImageIcon(imageIcon2);
        routine = new JButton(imageIcon3);
        routine.setBounds(90, 160, 110, 110);
        routine.setBackground(new Color(255, 123, 66));
        routine.setBorder(BorderFactory.createEmptyBorder());
        routine.addActionListener(this);
        p5.add(routine);
        JLabel lf2 = new JLabel("Class Routine");
        lf2.setBounds(60,280,170, 70);
        lf2.setForeground(new Color(3, 3, 3));
        lf2.setFont(new Font("arial", Font.BOLD | Font.ITALIC, 25));
        p5.add(lf2);


        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == stud)
        {
            setVisible(false);
            new addStudent();
        }
        else if(e.getSource() == teacher)
        {
            setVisible(false);
            new teachers();
        }
        else if(e.getSource() == fee)
        {
            setVisible(false);
            new fee();
        }
        else if(e.getSource() == routine)
        {
            //setVisible(false);
            new showRoutine();
        }
        else if(e.getSource() == logout)
        {
            setVisible(false);
            new login();
        }

    }

    public static void main(String[] args) {
        new dashBoard();
    }
}
