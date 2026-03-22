package School.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class marks extends JFrame implements ActionListener {

    JButton back, home, add, update , show, search, clear, logout;
    JTextField classs, rolll, name, bang, math, english, arts, science, social, tterrm;
    PreparedStatement pst;
    marks()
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

        JLabel jLabel = new JLabel("Marks");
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
        p2.setLayout(null);
        p2.setBackground(new Color(129, 121, 245));
        p2.setBounds(0,80, 1300, 400);
        add(p2);

//        JPanel p3 = new JPanel();
//        p3.setLayout(null);
//        p3.setBackground(new Color(255, 219, 55));
//        p3.setBounds(650,80, 650, 400);
//        add(p3);

        JPanel p4 = new JPanel();
        p4.setLayout(null);
        p4.setBackground(new Color(17, 180, 229));
        p4.setBounds(0,500, 1300, 250);
        add(p4);

        back = new JButton("Back");
        back.setBounds(800, 10, 90, 30);
        back.setForeground(new Color(255, 176, 147));
        back.setBackground(new Color(255, 255, 255));
        back.setBorder(BorderFactory.createEmptyBorder());
        back.addActionListener(this);
        p1.add(back);

        home = new JButton("Home");
        home.setBounds(910, 10, 90, 30);
        home.setForeground(new Color(255, 239, 214));
        home.setBackground(new Color(255, 151, 74));
        home.setBorder(BorderFactory.createEmptyBorder());
        home.addActionListener(this);
        p1.add(home);

        add = new JButton("Save");
        add.setBounds(500, 60, 90, 30);
        add.setForeground(new Color(255, 239, 214));
        add.setBackground(new Color(255, 151, 74));
        add.setBorder(BorderFactory.createEmptyBorder());
        add.addActionListener(this);
        p4.add(add);

        update = new JButton("Update");
        update.setBounds(610, 60, 90, 30);
        update.setForeground(new Color(255, 239, 214));
        update.setBackground(new Color(255, 151, 74));
        update.setBorder(BorderFactory.createEmptyBorder());
        update.addActionListener(this);
        p4.add(update);

        show = new JButton("Show Marks");
        show.setBounds(720, 60, 90, 30);
        show.setForeground(new Color(255, 239, 214));
        show.setBackground(new Color(255, 151, 74));
        show.setBorder(BorderFactory.createEmptyBorder());
        show.addActionListener(this);
        p4.add(show);

//        JLabel ladd = new JLabel("Add marks");
//        ladd.setBounds(305,30,170, 70);
//        ladd.setForeground(new Color(0, 0, 0));
//        ladd.setFont(new Font("serif", Font.BOLD, 20));
//        p2.add(ladd);

//        JLabel lshow = new JLabel("Show marks");
//        lshow.setBounds(305,30,170, 70);
//        lshow.setForeground(new Color(0, 0, 0));
//        lshow.setFont(new Font("serif", Font.BOLD, 20));
//        p3.add(lshow);


        JLabel classS = new JLabel("Class ");
        classS.setBounds(150,20,50,25);
        classS.setForeground(new Color(255, 205, 40));
        classS.setFont(new Font("Tahoma", Font.BOLD, 14));
        p2.add(classS);

        classs = new JTextField();
        classs.setBounds(200, 20, 50, 30);
        classs.setBorder(BorderFactory.createEmptyBorder());
        p2.add(classs);


        JLabel Roll = new JLabel("Roll ");
        Roll.setBounds(320,20,90,25);
        Roll.setForeground(new Color(255, 205, 40));
        Roll.setFont(new Font("Tahoma", Font.BOLD, 14));
        p2.add(Roll);

        rolll = new JTextField();
        rolll.setBounds(430, 20, 50, 30);
        rolll.setBorder(BorderFactory.createEmptyBorder());
        p2.add(rolll);

        search = new JButton("Search");
        search.setBounds(520, 20, 80, 30);
        search.setForeground(new Color(0, 63, 255));
        search.setBackground(new Color(20, 222, 243));
        search.addActionListener(this);
        search.setBorder(BorderFactory.createEmptyBorder());
        p2.add(search);

        clear = new JButton("Clear");
        clear.setBounds(630, 20, 80, 30);
        clear.setForeground(new Color(44, 98, 255));
        clear.setBackground(new Color(20, 222, 243));
        clear.addActionListener(this);
        clear.setBorder(BorderFactory.createEmptyBorder());
        p2.add(clear);


        JLabel studname = new JLabel("Student's name ");
        studname.setBounds(200,100,120,25);
        studname.setForeground(new Color(255, 205, 40));
        studname.setFont(new Font("Tahoma", Font.BOLD, 14));
        p2.add(studname);

        name = new JTextField();
        name.setBounds(390,100,300,25);
        name.setBorder(BorderFactory.createEmptyBorder());
        p2.add(name);

        JLabel terrm = new JLabel("Term");
        terrm.setBounds(730,100,80,25);
        terrm.setForeground(new Color(255, 205, 40));
        terrm.setFont(new Font("Tahoma", Font.BOLD, 14));
        p2.add(terrm);

        tterrm = new JTextField();
        tterrm.setBounds(830,100,100,25);
        tterrm.setBorder(BorderFactory.createEmptyBorder());
        p2.add(tterrm);

        JLabel bangla = new JLabel("Bangla");
        bangla.setBounds(200,140,120,25);
        bangla.setForeground(new Color(255, 205, 40));
        bangla.setFont(new Font("Tahoma", Font.BOLD, 14));
        p2.add(bangla);

        bang = new JTextField();
        bang.setBounds(390, 140, 300, 30);
        bang.setBorder(BorderFactory.createEmptyBorder());
        p2.add(bang);

        JLabel eng = new JLabel("English");
        eng.setBounds(200,180,100,25);
        eng.setForeground(new Color(255, 205, 40));
        eng.setFont(new Font("Tahoma", Font.BOLD, 14));
        p2.add(eng);

        english = new JTextField();
        english.setBounds(390, 180, 300, 30);
        english.setBorder(BorderFactory.createEmptyBorder());
        p2.add(english);

        JLabel m = new JLabel("Math");
        m.setBounds(200,220,100,25);
        m.setForeground(new Color(255, 205, 40));
        m.setFont(new Font("Tahoma", Font.BOLD, 14));
        p2.add(m);

        math = new JTextField();
        math.setBounds(390, 220, 300, 30);
        math.setBorder(BorderFactory.createEmptyBorder());
        p2.add(math);

        JLabel art = new JLabel("Arts");
        art.setBounds(200,260,100,25);
        art.setForeground(new Color(255, 205, 40));
        art.setFont(new Font("Tahoma", Font.BOLD, 14));
        p2.add(art);

        arts = new JTextField();
        arts.setBounds(390, 260, 300, 30);
        arts.setBorder(BorderFactory.createEmptyBorder());
        p2.add(arts);

        JLabel sc = new JLabel("Science (4-5)");
        sc.setBounds(200,300,120,25);
        sc.setForeground(new Color(255, 205, 40));
        sc.setFont(new Font("Tahoma", Font.BOLD, 14));
        p2.add(sc);

        science = new JTextField();
        science.setBounds(390, 300, 300, 30);
        science.setBorder(BorderFactory.createEmptyBorder());
        p2.add(science);


        JLabel soc = new JLabel("Social Science (4-5)");
        soc.setBounds(200,340,150,25);
        soc.setForeground(new Color(255, 205, 40));
        soc.setFont(new Font("Tahoma", Font.BOLD, 14));
        p2.add(soc);

        social = new JTextField();
        social.setBounds(390, 340, 300, 30);
        social.setBorder(BorderFactory.createEmptyBorder());
        p2.add(social);


        setVisible(true);
    }

//    public class func{
//        connect connect = new connect();
//        ResultSet rs1 = null;
//        PreparedStatement ps = null;
//
//        public ResultSet find(String s, int i)
//        {
//            try{
//                if(i == 1) ps = connect.c.prepareStatement("select * from class1 where roll = ?");
//                else if(i == 2)ps = connect.c.prepareStatement("select * from class2 where roll = ?");
//                else if(i == 3)ps = connect.c.prepareStatement("select * from class3 where roll = ?");
//                else if(i == 4)ps = connect.c.prepareStatement("select * from class4 where roll = ?");
//                else if(i == 5)ps = connect.c.prepareStatement("select * from class5 where roll = ?");
//                else if(i == 6)ps = connect.c.prepareStatement("select * from class1res where roll = ?");
//                else if(i == 7)ps = connect.c.prepareStatement("select * from class2res where roll = ?");
//                else if(i == 8)ps = connect.c.prepareStatement("select * from class3res where roll = ?");
//                else if(i == 9)ps = connect.c.prepareStatement("select * from class4res where roll = ?");
//                else if(i == 10)ps = connect.c.prepareStatement("select * from class5res where roll = ?");
//                rs1 = ps.executeQuery();
//            }
//            catch (Exception e)
//            {
//                JOptionPane.showMessageDialog(null, e.getMessage());
//            }
//            return rs1;
//        }
//    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == search)
        {
            Func f = new Func();
            ResultSet resultSet = null;
            String cls = classs.getText();
            String rol = rolll.getText();

            int i = Integer.parseInt(cls);
            i+=5;
            String par = Integer.toString(i);
            resultSet = f.find(rol, cls);

            try{
                if(resultSet.next())
                {
                   name.setText(resultSet.getString("student_name"));
                }
                else JOptionPane.showMessageDialog(null, "this roll doesn't exist in this class");
            }catch (Exception e1) {
                JOptionPane.showMessageDialog(null, e1.getMessage());
            }

            Func f2 = new Func();
            ResultSet resultSet1 = null;
            resultSet1 = f2.find(rol, par);
            try{
                if(resultSet1.next())
                {
                    bang.setText(resultSet1.getString("bangla"));
                    english.setText(resultSet1.getString("english"));
                    math.setText(resultSet1.getString("math"));
                    arts.setText(resultSet1.getString("arts_crafts"));
                    science.setText(resultSet1.getString("science"));
                    social.setText(resultSet1.getString("social_science"));
                    tterrm.setText(resultSet1.getString("term"));
                }
                else JOptionPane.showMessageDialog(null, "this roll doesn't have any result");
            }catch (Exception e1) {
                JOptionPane.showMessageDialog(null, e1.getMessage());
            }
        }
        else if(e.getSource() == add)
        {
            connect con = new connect();
            String sName = name.getText();
            String cls = classs.getText();
            String rol = rolll.getText();
            String bn = bang.getText();
            String en = english.getText();
            String ma = math.getText();
            String ar = arts.getText();
            String sc = science.getText();
            String so = social.getText();
            String sterm = tterrm.getText();

            if (sName.isEmpty() || bn.isEmpty() || en.isEmpty() || ma.isEmpty() ||
                    ar.isEmpty() || cls.isEmpty() || rol.isEmpty() ||
                    sc.isEmpty() || so.isEmpty() || sterm.isEmpty() ) {
                JOptionPane.showMessageDialog(this,
                        "Please enter all fields",
                        "Try again",
                        JOptionPane.ERROR_MESSAGE
                );
            } else if (cls.equals("1")) {
                try {
                    String q = "insert into class1res values('"+cls+"', '"+rol+"','" + sName + "', '"+sterm+"', '"+bn+"', '"+en+"', '"+ma+"', '"+ar+"',  '"+sc+"', '"+so+"')";
                    con.s.executeUpdate(q);
                    JOptionPane.showMessageDialog(null, "Result added successfully");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this,
                            "Could not add",
                            "try again",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            } else if (cls.equals("2")) {
                try {
                    String q = "insert into class2res values('"+cls+"', '"+rol+"','" + sName + "', '"+sterm+"', '"+bn+"', '"+en+"', '"+ma+"', '"+ar+"', '"+sc+"', '"+so+"')";
                    con.s.executeUpdate(q);
                    JOptionPane.showMessageDialog(null, "Result added successfully");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this,
                            "Could not add",
                            "try again",
                            JOptionPane.ERROR_MESSAGE
                    );
                }

            } else if (cls.equals("3")) {
                try {
                    String q = "insert into class3res values('"+cls+"', '"+rol+"','" + sName + "', '"+sterm+"', '"+bn+"', '"+en+"', '"+ma+"', '"+ar+"',  '"+sc+"', '"+so+"')";
                    con.s.executeUpdate(q);
                    JOptionPane.showMessageDialog(null, "Result added successfully");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this,
                            "Could not add",
                            "try again",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            } else if (cls.equals("4")) {
                try {
//                    PreparedStatement ps = con.c.prepareStatement("insert into class4res (class, roll, student_name, term, bangla, english, math, arts_crafts, science, social_studies) values(?,?,?,?,?,?,?,?,?,?)");
//                    ps.setString(1, cls);
//                    ps.setString(2, rol);
//                    ps.setString(3, sName);
//                    ps.setString(4, sterm);
//                    ps.setString(5, bn);
//                    ps.setString(6,en);
//                    ps.setString(7, ma);
//                    ps.setString(8, ar);
//                    ps.setString(9,sc);
//                    ps.setString(10,so);

                    //ps.executeUpdate();
                    String q = "insert into class4res values('"+cls+"', '"+rol+"','" + sName + "', '"+sterm+"', '"+bn+"', '"+en+"', '"+ma+"', '"+ar+"', '"+sc+"', '"+so+"')";
                    con.s.executeUpdate(q);
                    JOptionPane.showMessageDialog(null, "Result added successfully");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this,
                            "Could not add",
                            "try again",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            } else if (cls.equals("5")) {
                try {
                    String q = "insert into class5res values('"+cls+"', '"+rol+"','" + sName + "', '"+sterm+"', '"+bn+"', '"+en+"', '"+ma+"', '"+ar+"', '"+sc+"', '"+so+"')";
                    con.s.executeUpdate(q);
                    JOptionPane.showMessageDialog(null, "Result added successfully");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this,
                            "Could not add",
                            "try again",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            }

        }
        else if(e.getSource() == update)
        {
            String sName = name.getText();
            String cls = classs.getText();
            String rol = rolll.getText();
            String bn = bang.getText();
            String en = english.getText();
            String ma = math.getText();
            String ar = arts.getText();
            String sc = science.getText();
            String so = social.getText();
            String sterm = tterrm.getText();
            try{

                connect C = new connect();

                if(cls.equals("1")) {
                    PreparedStatement ps = C.c.prepareStatement("update class1res set class = ?, roll= ?, student_name = ?, term = ?, bangla = ?, english = ?, math = ?, arts_crafts = ?, science = ?,social_science = ? ");
                    ps.setString(1, cls);
                    ps.setString(2, rol);
                    ps.setString(3, sName);
                    ps.setString(4, sterm);
                    ps.setString(5, bn);
                    ps.setString(6,en);
                    ps.setString(7, ma);
                    ps.setString(8, ar);
                    ps.setString(9,sc);
                    ps.setString(10,so);

                    ps.executeUpdate();
                }
                else if(cls.equals("2")){
                    PreparedStatement ps = C.c.prepareStatement("update class2res set class = ?, roll= ?, student_name = ?, term = ?, bangla = ?, english = ?, math = ?, arts_crafts = ?, science = ?,social_science = ? ");
                    ps.setString(1, cls);
                    ps.setString(2, rol);
                    ps.setString(3, sName);
                    ps.setString(4, sterm);
                    ps.setString(5, bn);
                    ps.setString(6,en);
                    ps.setString(7, ma);
                    ps.setString(8, ar);
                    ps.setString(9,sc);
                    ps.setString(10,so);

                    ps.executeUpdate();
                }
                else if(cls.equals("3")) {
                    PreparedStatement ps = C.c.prepareStatement("update class3res set class = ?, roll= ?, student_name = ?, term = ?, bangla = ?, english = ?, math = ?, arts_crafts = ?, science = ?,social_science = ? ");
                    ps.setString(1, cls);
                    ps.setString(2, rol);
                    ps.setString(3, sName);
                    ps.setString(4, sterm);
                    ps.setString(5, bn);
                    ps.setString(6,en);
                    ps.setString(7, ma);
                    ps.setString(8, ar);
                    ps.setString(9,sc);
                    ps.setString(10,so);

                    ps.executeUpdate();
                }
                else if(cls.equals("4")) {
                    PreparedStatement ps = C.c.prepareStatement("update class4res set class = ?, roll= ?, student_name = ?, term = ?, bangla = ?, english = ?, math = ?, arts_crafts = ?, science = ?,social_science = ? ");
                    ps.setString(1, cls);
                    ps.setString(2, rol);
                    ps.setString(3, sName);
                    ps.setString(4, sterm);
                    ps.setString(5, bn);
                    ps.setString(6,en);
                    ps.setString(7, ma);
                    ps.setString(8, ar);
                    ps.setString(9,sc);
                    ps.setString(10,so);

                    ps.executeUpdate();
                }
                else if(cls.equals("5")) {
                    PreparedStatement ps = C.c.prepareStatement("update class5res set class = ?, roll= ?, student_name = ?, term = ?, bangla = ?, english = ?, math = ?, arts_crafts = ?, science = ?,social_science = ? ");
                    ps.setString(1, cls);
                    ps.setString(2, rol);
                    ps.setString(3, sName);
                    ps.setString(4, sterm);
                    ps.setString(5, bn);
                    ps.setString(6,en);
                    ps.setString(7, ma);
                    ps.setString(8, ar);
                    ps.setString(9,sc);
                    ps.setString(10,so);

                    ps.executeUpdate();
                }

                JOptionPane.showMessageDialog(null, "student result updated successfully");

            } catch (Exception exp) {
                exp.printStackTrace();
            }

        }
        else if(e.getSource() == show)
        {
            setVisible(false);
            new showMarks();
        }
        else if(e.getSource() == back)
        {
            setVisible(false);
            new addStudent();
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
        else if(e.getSource() == clear)
        {
            name.setText(null);
            classs.setText(null);
            rolll.setText(null);
            bang.setText(null);
            english.setText(null);
            math.setText(null);
            arts.setText(null);
            science.setText(null);
            social.setText(null);
            tterrm.setText(null);
        }
        else if(e.getSource() == show)
        {
            setVisible(false);
            new showMarks();
        }

    }

    public class Func{
        connect connect = new connect();
        ResultSet rs1 = null;
        PreparedStatement ps = null;

        public ResultSet find(String s, String i)
        {
            //JOptionPane.showMessageDialog(null, i);
            try{
                if(i.equals("1")) {
                    ps = connect.c.prepareStatement("select * from class1 where roll = ?");
                }
                else if(i.equals("2")){
                    ps = connect.c.prepareStatement("select * from class2 where roll = ?");
                }
                else if(i.equals("3")){
                    ps = connect.c.prepareStatement("select * from class3 where roll = ?");
                }
                else if(i.equals("4")){
                    ps = connect.c.prepareStatement("select * from class4 where roll = ?");
                }
                else if(i.equals("5")){
                    ps = connect.c.prepareStatement("select * from class5 where roll = ?");
                }
                else if(i.equals("6"))  ps = connect.c.prepareStatement("select * from class1res where roll = ?");
                else if(i.equals("7"))  ps = connect.c.prepareStatement("select * from class2res where roll = ?");
                    else if(i.equals("8")) ps = connect.c.prepareStatement("select * from class3res where roll = ?");
                        else if(i.equals("9"))   ps = connect.c.prepareStatement("select * from class4res where roll = ?");
                            else if(i.equals("10")) ps = connect.c.prepareStatement("select * from class5res where roll = ?");
                ps.setString(1,s);
                rs1 = ps.executeQuery();
            }
            catch (Exception e)
            {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
            return rs1;
        }
    }

    public static void main(String[] args) {
        new marks();
    }
}
