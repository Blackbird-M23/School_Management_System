package School.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class updateStudent extends JFrame implements ActionListener {
    JButton addstud, updatestud, deletestud, marks, search, home,update,logout, showstudents;
    JTextField name, birthc, age,bday, classs, roll, fathern, mothern, Phone, address, religion;
    String gen;
    JComboBox c;


    updateStudent()
    {
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JPanel p1 = new JPanel();
        p1.setLayout(null);
        p1.setBackground(new Color(243, 159, 100));
        p1.setBounds(0,0, 1600, 65);
        add(p1);

        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/students.png"));
        Image i2 = img.getImage().getScaledInstance(70,70, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(50, 0, 70, 70);
        p1.add(image);

        logout = new JButton("Log out");
        logout.setBounds(1120, 30, 100, 30);
        logout.setForeground(new Color(28, 24, 24));
        logout.addActionListener(this);
        logout.setBorder(BorderFactory.createEmptyBorder());
        p1.add(logout);

        JLabel jLabel = new JLabel("Students");
        jLabel.setBounds(130,0,170, 70);
        jLabel.setForeground(new Color(26, 71, 246));
        jLabel.setFont(new Font("tahoma", Font.BOLD, 30));
        p1.add(jLabel);


        JPanel p2 = new JPanel();
        p2.setLayout(null);
        p2.setBackground(new Color(255, 216, 0));
        p2.setBounds(0,70, 270, 900);
        add(p2);

        addstud = new JButton("Add student ");
        addstud.setBounds(50, 100, 120, 30);
        addstud.setForeground(new Color(255, 255, 255));
        addstud.setBackground(new Color(255, 65, 0));
        addstud.setBorder(BorderFactory.createEmptyBorder());
        addstud.addActionListener(this);
        p2.add(addstud);

        updatestud = new JButton("Update student ");
        updatestud.setBounds(50, 160, 120, 30);
        updatestud.setForeground(new Color(255, 255, 255));
        updatestud.setBackground(new Color(255, 65, 0));
        updatestud.setBorder(BorderFactory.createEmptyBorder());
        updatestud.addActionListener(this);
        p2.add(updatestud);

        deletestud = new JButton("Delete student ");
        deletestud.setBounds(50, 220, 120, 30);
        deletestud.setForeground(new Color(255, 255, 255));
        deletestud.setBackground(new Color(255, 65, 0));
        deletestud.setBorder(BorderFactory.createEmptyBorder());
        deletestud.addActionListener(this);
        p2.add(deletestud);


        marks = new JButton("Marks");
        marks.setBounds(50, 280, 120, 30);
        marks.setForeground(new Color(255, 255, 255));
        marks.setBackground(new Color(255, 65, 0));
        marks.setBorder(BorderFactory.createEmptyBorder());
        marks.addActionListener(this);
        p2.add(marks);

        showstudents = new JButton("Show students");
        showstudents.setBounds(50, 340, 120, 30);
        showstudents.setForeground(new Color(255, 255, 255));
        showstudents.setBackground(new Color(255, 65, 0));
        showstudents.setBorder(BorderFactory.createEmptyBorder());
        showstudents.addActionListener(this);
        p2.add(showstudents);


        home = new JButton("Home");
        home.setBounds(50, 480, 90, 30);
        home.setForeground(new Color(59, 86, 255));
        home.setBackground(new Color(79, 223, 236));
        home.setBorder(BorderFactory.createEmptyBorder());
        home.addActionListener(this);
        p2.add(home);


        JPanel p3 = new JPanel();
        p3.setLayout(null);
        p3.setBackground(new Color(40, 37, 17));
        p3.setBounds(270,70, 1020, 900);
        add(p3);

        JLabel classS = new JLabel("Class ");
        classS.setBounds(150,20,50,25);
        classS.setForeground(new Color(255, 205, 40));
        classS.setFont(new Font("Tahoma", Font.BOLD, 14));
        p3.add(classS);

        classs = new JTextField();
        classs.setBounds(200, 20, 50, 30);
        classs.setBorder(BorderFactory.createEmptyBorder());
        p3.add(classs);


        JLabel Roll = new JLabel("Roll ");
        Roll.setBounds(320,20,90,25);
        Roll.setForeground(new Color(255, 205, 40));
        Roll.setFont(new Font("Tahoma", Font.BOLD, 14));
        p3.add(Roll);

        roll = new JTextField();
        roll.setBounds(430, 20, 50, 30);
        roll.setBorder(BorderFactory.createEmptyBorder());
        p3.add(roll);

        search = new JButton("Search");
        search.setBounds(520, 20, 80, 30);
        search.setForeground(new Color(0, 63, 255));
        search.setBackground(new Color(20, 222, 243));
        search.addActionListener(this);
        search.setBorder(BorderFactory.createEmptyBorder());
        p3.add(search);

        JLabel studname = new JLabel("Student's name ");
        studname.setBounds(200,100,120,25);
        studname.setForeground(new Color(255, 205, 40));
        studname.setFont(new Font("Tahoma", Font.BOLD, 14));
        p3.add(studname);

        name = new JTextField();
        name.setBounds(390,100,300,25);
        name.setBorder(BorderFactory.createEmptyBorder());
        p3.add(name);

        JLabel Bcert = new JLabel("Birth certificate ");
        Bcert.setBounds(200,140,120,25);
        Bcert.setForeground(new Color(255, 205, 40));
        Bcert.setFont(new Font("Tahoma", Font.BOLD, 14));
        p3.add(Bcert);

        birthc = new JTextField();
        birthc.setBounds(390, 140, 300, 30);
        birthc.setBorder(BorderFactory.createEmptyBorder());
        p3.add(birthc);

        JLabel bd = new JLabel("Birthdate ");
        bd.setBounds(200,180,100,25);
        bd.setForeground(new Color(255, 205, 40));
        bd.setFont(new Font("Tahoma", Font.BOLD, 14));
        p3.add(bd);

        bday = new JTextField();
        bday.setBounds(390, 180, 300, 30);
        bday.setBorder(BorderFactory.createEmptyBorder());
        p3.add(bday);

        JLabel agee = new JLabel("Age ");
        agee.setBounds(200,220,100,25);
        agee.setForeground(new Color(255, 205, 40));
        agee.setFont(new Font("Tahoma", Font.BOLD, 14));
        p3.add(agee);

        age = new JTextField();
        age.setBounds(390, 220, 300, 30);
        age.setBorder(BorderFactory.createEmptyBorder());
        p3.add(age);

        JLabel gender = new JLabel("Gender ");
        gender.setBounds(200,260,100,25);
        gender.setForeground(new Color(255, 205, 40));
        gender.setFont(new Font("Tahoma", Font.BOLD, 14));
        p3.add(gender);

//        gen = new JTextField();
//        gen.setBounds(390, 260, 100, 30);
//        gen.setBorder(BorderFactory.createEmptyBorder());
//        p3.add(gen);
        String[] val = {"Male", "Female", "Others"};
        c = new JComboBox(val);
        c.setBounds(390, 260, 100, 30);
        //gen = c.getSelectedItem().toString();
        p3.add(c);


        JLabel Fname = new JLabel("Father's name ");
        Fname.setBounds(200,300,120,25);
        Fname.setForeground(new Color(255, 205, 40));
        Fname.setFont(new Font("Tahoma", Font.BOLD, 14));
        p3.add(Fname);

        fathern = new JTextField();
        fathern.setBounds(390, 300, 300, 30);
        fathern.setBorder(BorderFactory.createEmptyBorder());
        p3.add(fathern);


        JLabel Mname = new JLabel("Mother's name ");
        Mname.setBounds(200,340,120,25);
        Mname.setForeground(new Color(255, 205, 40));
        Mname.setFont(new Font("Tahoma", Font.BOLD, 14));
        p3.add(Mname);

        mothern = new JTextField();
        mothern.setBounds(390, 340, 300, 30);
        mothern.setBorder(BorderFactory.createEmptyBorder());
        p3.add(mothern);

        JLabel phone = new JLabel("Phone no. ");
        phone.setBounds(200,380,90,25);
        phone.setForeground(new Color(255, 205, 40));
        phone.setFont(new Font("Tahoma", Font.BOLD, 14));
        p3.add(phone);

        Phone = new JTextField();
        Phone.setBounds(390, 380, 300, 30);
        Phone.setBorder(BorderFactory.createEmptyBorder());
        p3.add(Phone);

        JLabel addr = new JLabel("Address ");
        addr.setBounds(200,420,90,25);
        addr.setForeground(new Color(255, 205, 40));
        addr.setFont(new Font("Tahoma", Font.BOLD, 14));
        p3.add(addr);

        address = new JTextField();
        address.setBounds(390, 420, 300, 30);
        address.setBorder(BorderFactory.createEmptyBorder());
        p3.add(address);

        JLabel Religion = new JLabel("Religion ");
        Religion.setBounds(200,460,90,25);
        Religion.setForeground(new Color(255, 205, 40));
        Religion.setFont(new Font("Tahoma", Font.BOLD, 14));
        p3.add(Religion);

        religion = new JTextField();
        religion.setBounds(390, 460, 300, 30);
        religion.setBorder(BorderFactory.createEmptyBorder());
        p3.add(religion);

        update = new JButton("Update");
        update.setBounds(350, 510, 90, 30);
        update.setForeground(new Color(0, 0, 0));
        update.setBackground(new Color(255, 187, 162));
        update.setBorder(BorderFactory.createEmptyBorder());
        update.addActionListener(this);
        p3.add(update);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/update.png"));
        Image im2 = i1.getImage().getScaledInstance(200,200, Image.SCALE_DEFAULT);
        ImageIcon im3 = new ImageIcon(im2);
        JLabel imge = new JLabel(im3);
        imge.setBounds(760,150,200,200);
        p3.add(imge);




        setVisible(true);
    }

    public class func{
        connect connect = new connect();
        ResultSet rs1 = null;
        PreparedStatement ps = null;

        public ResultSet find(String s, int i)
        {
            try{
                if(i == 1) ps = connect.c.prepareStatement("select * from class1 where roll = ?");
                else if(i == 2)ps = connect.c.prepareStatement("select * from class2 where roll = ?");
                    else if(i == 3)ps = connect.c.prepareStatement("select * from class3 where roll = ?");
                        else if(i == 4)ps = connect.c.prepareStatement("select * from class4 where roll = ?");
                            else if(i == 5)ps = connect.c.prepareStatement("select * from class5 where roll = ?");
                rs1 = ps.executeQuery();
            }
            catch (Exception e)
            {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
            return rs1;
        }
    }


    @Override
    public void actionPerformed(ActionEvent e) {


        if(e.getSource() == search)
        {
            Func f = new Func();
            ResultSet resultSet = null;

            String sName = "name";
            String bCert = "bcert";
            String agee = "age";
            String bdate = "bday";
            String cls = classs.getText();
            String rolll = roll.getText();
            String gend = "g";
            String fn = "fathern";
            String mn = "mothern";
            String phonee = "Phone";
            String ad = "address";
            String rel = "religion";

            resultSet = f.find(rolll, cls);

            try{
                if(resultSet.next())
                {
                    //name, birthc, age,bday, classs, roll, fathern, mothern, Phone, address, tfsearch, religion;
                    name.setText(resultSet.getString("student_name"));
                    birthc.setText(resultSet.getString("birth_certificate"));
                    age.setText(resultSet.getString("age"));
                    bday.setText(resultSet.getString("birth_date"));
                    gend = resultSet.getString("gender");
                    classs.setText(resultSet.getString("class"));
                    fathern.setText(resultSet.getString("fathers_name"));
                    mothern.setText(resultSet.getString("mothers_name"));
                    Phone.setText(resultSet.getString("phone"));
                    address.setText(resultSet.getString("adress"));
                    religion.setText(resultSet.getString("religion"));

                    if(gend.equals("Male")) c.setSelectedIndex(0);
                    else if(gend.equals("Female")) c.setSelectedIndex(1);
                    else c.setSelectedIndex(2);
                }
                else JOptionPane.showMessageDialog(null, "this roll doesn't exist in this class");
            }catch (Exception e1) {
                JOptionPane.showMessageDialog(null, e1.getMessage());
            }


        }

        else if (e.getSource() == update) {
            String sName = name.getText();
            String bCert = birthc.getText();
            String agee = age.getText();
            String bdate = bday.getText();
            String cls = classs.getText();
            String gend = c.getSelectedItem().toString(); //gen.getText();
            String rolll = roll.getText();
            String fn = fathern.getText();
            String mn = mothern.getText();
            String phonee = Phone.getText();
            String ad = address.getText();
            String rel = religion.getText();
            try {
                connect C = new connect();

                if(cls.equals("1")) {
                    PreparedStatement ps = C.c.prepareStatement("update class1 set student_name = ?, birth_certificate = ?, birth_date = ?, age = ?, gender = ?, fathers_name = ?, mothers_name = ?, phone = ?, adress = ?, religion = ? where roll = ?");
                    ps.setString(1, sName);
                    ps.setString(2, bCert);
                    ps.setString(3, bdate);
                    ps.setString(4, agee);
                    ps.setString(5, gend);
                    ps.setString(6, fn);
                    ps.setString(7, mn);
                    ps.setString(8, phonee);
                    ps.setString(9, ad);
                    ps.setString(10,rel);
                    ps.setString(11, rolll);

                    ps.executeUpdate();
                }
                else if(cls.equals("2")){
                    PreparedStatement ps = C.c.prepareStatement("update class2 set student_name = ?, birth_certificate = ?, birth_date = ?, age = ?, gender = ?, fathers_name = ?, mothers_name = ?, phone = ?, adress = ?, religion = ? where roll = ?");
                    ps.setString(1, sName);
                    ps.setString(2, bCert);
                    ps.setString(3, bdate);
                    ps.setString(4, agee);
                    ps.setString(5, gend);
                    ps.setString(6, fn);
                    ps.setString(7, mn);
                    ps.setString(8, phonee);
                    ps.setString(9, ad);
                    ps.setString(10,rel);
                    ps.setString(11, rolll);

                    ps.executeUpdate();
                }
                else if(cls.equals("3")) {
                    PreparedStatement ps = C.c.prepareStatement("update class3 set student_name = ?, birth_certificate = ?, birth_date = ?, age = ?, gender = ?, fathers_name = ?, mothers_name = ?, phone = ?, adress = ?, religion = ? where roll = ?");
                    ps.setString(1, sName);
                    ps.setString(2, bCert);
                    ps.setString(3, bdate);
                    ps.setString(4, agee);
                    ps.setString(5, gend);
                    ps.setString(6, fn);
                    ps.setString(7, mn);
                    ps.setString(8, phonee);
                    ps.setString(9, ad);
                    ps.setString(10, rel);
                    ps.setString(11, rolll);

                    ps.executeUpdate();
                }
                else if(cls.equals("4")) {
                    PreparedStatement ps = C.c.prepareStatement("update class4 set student_name = ?, birth_certificate = ?, birth_date = ?, age = ?, gender = ?, fathers_name = ?, mothers_name = ?, phone = ?, adress = ?, religion = ? where roll = ?");
                    ps.setString(1, sName);
                    ps.setString(2, bCert);
                    ps.setString(3, bdate);
                    ps.setString(4, agee);
                    ps.setString(5, gend);
                    ps.setString(6, fn);
                    ps.setString(7, mn);
                    ps.setString(8, phonee);
                    ps.setString(9, ad);
                    ps.setString(10,rel);
                    ps.setString(11, rolll);

                    ps.executeUpdate();
                }
                else if(cls.equals("5")) {
                    PreparedStatement ps = C.c.prepareStatement("update class5 set student_name = ?, birth_certificate = ?, birth_date = ?, age = ?, gender = ?, fathers_name = ?, mothers_name = ?, phone = ?, adress = ?, religion = ? where roll = ?");
                    ps.setString(1, sName);
                    ps.setString(2, bCert);
                    ps.setString(3, bdate);
                    ps.setString(4, agee);
                    ps.setString(5, gend);
                    ps.setString(6, fn);
                    ps.setString(7, mn);
                    ps.setString(8, phonee);
                    ps.setString(9, ad);
                    ps.setString(10,rel);
                    ps.setString(11, rolll);

                    ps.executeUpdate();
                }

                JOptionPane.showMessageDialog(null, "student info updated successfully");

            } catch (Exception exp) {
                exp.printStackTrace();
            }
        }
        else if (e.getSource() == marks) {
            setVisible(false);
            new marks();
        } else if (e.getSource() == deletestud) {
            setVisible(false);
            new deleteStudent();
        } else if (e.getSource() == addstud) {
            setVisible(false);
            new addStudent();
        }
        else if(e.getSource() == showstudents)
        {
            setVisible(false);
            new show_students();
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

    public class Func{
        connect connect = new connect();
        ResultSet rs1 = null;
        PreparedStatement ps = null;

        public ResultSet find(String s, String i)
        {
            try{
                if(i.equals("1")) ps = connect.c.prepareStatement("select * from class1 where roll = ?");
                else if(i.equals("2"))ps = connect.c.prepareStatement("select * from class2 where roll = ?");
                else if(i.equals("3"))ps = connect.c.prepareStatement("select * from class3 where roll = ?");
                else if(i.equals("4"))ps = connect.c.prepareStatement("select * from class4 where roll = ?");
                else if(i.equals("5"))ps = connect.c.prepareStatement("select * from class5 where roll = ?");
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
        new updateStudent();
    }
}
