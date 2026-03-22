package School.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class addStudent extends JFrame implements ActionListener {

    JButton addstud, updatestud, deletestud, marks, clear, home, add,logout, showstudents;
    JTextField name, birthc, bday, age, classs, roll, fathern, mothern, Phone, address, tfsearch, religion;
    JComboBox c;
    String gen;
    PreparedStatement pst;

    addStudent() {
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JPanel p1 = new JPanel();
        p1.setLayout(null);
        p1.setBackground(new Color(243, 159, 100));
        p1.setBounds(0, 0, 1600, 65);
        add(p1);

        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/students.png"));
        Image i2 = img.getImage().getScaledInstance(70, 70, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(50, 0, 70, 70);
        p1.add(image);


        JLabel jLabel = new JLabel("Students");
        jLabel.setBounds(130, 0, 170, 70);
        jLabel.setForeground(new Color(26, 71, 246));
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
        p2.setBackground(new Color(255, 216, 0));
        p2.setBounds(0, 70, 270, 900);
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
        p3.setBounds(270, 70, 1020, 900);
        add(p3);

        clear = new JButton("Clear");
        clear.setBounds(740, 20, 100, 30);
        clear.setForeground(new Color(255, 55, 55));
        clear.setBackground(new Color(255, 183, 0));
        clear.setBorder(BorderFactory.createEmptyBorder());
        clear.addActionListener(this);
        p3.add(clear);

        JLabel studname = new JLabel("Student's name ");
        studname.setBounds(200, 20, 120, 25);
        studname.setForeground(new Color(255, 205, 40));
        studname.setFont(new Font("Tahoma", Font.BOLD, 14));
        p3.add(studname);

        name = new JTextField();
        name.setBounds(390, 20, 300, 25);
        name.setBorder(BorderFactory.createEmptyBorder());
        p3.add(name);

        JLabel Bcert = new JLabel("Birth certificate ");
        Bcert.setBounds(200, 60, 120, 25);
        Bcert.setForeground(new Color(255, 205, 40));
        Bcert.setFont(new Font("Tahoma", Font.BOLD, 14));
        p3.add(Bcert);

        birthc = new JTextField();
        birthc.setBounds(390, 60, 300, 30);
        birthc.setBorder(BorderFactory.createEmptyBorder());
        p3.add(birthc);

        JLabel bd = new JLabel("Birthdate ");
        bd.setBounds(200, 100, 100, 25);
        bd.setForeground(new Color(255, 205, 40));
        bd.setFont(new Font("Tahoma", Font.BOLD, 14));
        p3.add(bd);

        bday = new JTextField();
        bday.setBounds(390, 100, 300, 30);
        bday.setBorder(BorderFactory.createEmptyBorder());
        p3.add(bday);

        JLabel agee = new JLabel("Age ");
        agee.setBounds(200, 140, 100, 25);
        agee.setForeground(new Color(255, 205, 40));
        agee.setFont(new Font("Tahoma", Font.BOLD, 14));
        p3.add(agee);

        age = new JTextField();
        age.setBounds(390, 140, 300, 30);
        age.setBorder(BorderFactory.createEmptyBorder());
        p3.add(age);

        JLabel gender = new JLabel("Gender ");
        gender.setBounds(200, 180, 100, 25);
        gender.setForeground(new Color(255, 205, 40));
        gender.setFont(new Font("Tahoma", Font.BOLD, 14));
        p3.add(gender);


        String[] val = {"Male", "Female", "Others"};
        c = new JComboBox(val);
        c.setBounds(390, 180, 90, 25);
        gen = (String) c.getSelectedItem();
        p3.add(c);

        JLabel classS = new JLabel("Class ");
        classS.setBounds(200, 220, 90, 25);
        classS.setForeground(new Color(255, 205, 40));
        classS.setFont(new Font("Tahoma", Font.BOLD, 14));
        p3.add(classS);

        classs = new JTextField();
        classs.setBounds(390, 220, 300, 30);
        classs.setBorder(BorderFactory.createEmptyBorder());
        p3.add(classs);


        JLabel Roll = new JLabel("Roll ");
        Roll.setBounds(200, 260, 90, 25);
        Roll.setForeground(new Color(255, 205, 40));
        Roll.setFont(new Font("Tahoma", Font.BOLD, 14));
        p3.add(Roll);

        roll = new JTextField();
        roll.setBounds(390, 260, 300, 30);
        roll.setBorder(BorderFactory.createEmptyBorder());
        p3.add(roll);


        JLabel Fname = new JLabel("Father's name ");
        Fname.setBounds(200, 300, 120, 25);
        Fname.setForeground(new Color(255, 205, 40));
        Fname.setFont(new Font("Tahoma", Font.BOLD, 14));
        p3.add(Fname);

        fathern = new JTextField();
        fathern.setBounds(390, 300, 300, 30);
        fathern.setBorder(BorderFactory.createEmptyBorder());
        p3.add(fathern);


        JLabel Mname = new JLabel("Mother's name ");
        Mname.setBounds(200, 340, 120, 25);
        Mname.setForeground(new Color(255, 205, 40));
        Mname.setFont(new Font("Tahoma", Font.BOLD, 14));
        p3.add(Mname);

        mothern = new JTextField();
        mothern.setBounds(390, 340, 300, 30);
        mothern.setBorder(BorderFactory.createEmptyBorder());
        p3.add(mothern);

        JLabel phone = new JLabel("Phone no. ");
        phone.setBounds(200, 380, 90, 25);
        phone.setForeground(new Color(255, 205, 40));
        phone.setFont(new Font("Tahoma", Font.BOLD, 14));
        p3.add(phone);

        Phone = new JTextField();
        Phone.setBounds(390, 380, 300, 30);
        Phone.setBorder(BorderFactory.createEmptyBorder());
        p3.add(Phone);

        JLabel addr = new JLabel("Address ");
        addr.setBounds(200, 420, 90, 25);
        addr.setForeground(new Color(255, 205, 40));
        addr.setFont(new Font("Tahoma", Font.BOLD, 14));
        p3.add(addr);

        address = new JTextField();
        address.setBounds(390, 420, 300, 30);
        address.setBorder(BorderFactory.createEmptyBorder());
        p3.add(address);

        JLabel Religion = new JLabel("Religion ");
        Religion.setBounds(200, 460, 90, 25);
        Religion.setForeground(new Color(255, 205, 40));
        Religion.setFont(new Font("Tahoma", Font.BOLD, 14));
        p3.add(Religion);

        religion = new JTextField();
        religion.setBounds(390, 460, 300, 30);
        religion.setBorder(BorderFactory.createEmptyBorder());
        p3.add(religion);


        add = new JButton("ADD");
        add.setBounds(350, 510, 90, 30);
        add.setForeground(new Color(0, 0, 0));
        add.setBackground(new Color(255, 187, 162));
        add.setBorder(BorderFactory.createEmptyBorder());
        add.addActionListener(this);
        p3.add(add);


        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/add.png"));
        Image im2 = i1.getImage().getScaledInstance(250, 220, Image.SCALE_DEFAULT);
        ImageIcon im3 = new ImageIcon(im2);
        JLabel imge = new JLabel(im3);
        imge.setBounds(760, 150, 250, 220);
        p3.add(imge);


        setVisible(true);
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == add) {
            connect con = new connect();

            String sName = name.getText();
            String bCert = birthc.getText();
            String agee = age.getText();
            String bdate = bday.getText();
            String cls = classs.getText();
            String rolll = roll.getText();
            String fn = fathern.getText();
            String mn = mothern.getText();
            String phonee = Phone.getText();
            String ad = address.getText();
            String rel = religion.getText();

            if (sName.isEmpty() || bCert.isEmpty() || bdate.isEmpty() || agee.isEmpty() ||
                    gen.isEmpty() || cls.isEmpty() || rolll.isEmpty() ||
                    fn.isEmpty() || mn.isEmpty() || phonee.isEmpty() || ad.isEmpty() || rel.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please enter all fields",
                        "Try again",
                        JOptionPane.ERROR_MESSAGE
                );
            } else if (cls.equals("1")) {
                try {
                    pst = con.c.prepareStatement("select birth_certificate from class1 where roll =?");
                    int intRoll = Integer.parseInt(roll.getText());
                    pst.setInt(1, intRoll);
                    ResultSet rs = pst.executeQuery();

                    if (rs.next()) {
                        JOptionPane.showMessageDialog(null, "class1 has already the same roll no.");
                    } else {
                        String q = "insert into class1 values('" + sName + "', '" + bCert + "', '" + bdate + "', '" + agee + "', '" + gen + "', '" + cls + "', '" + rolll + "', '" + fn + "', '" + mn + "', '" + phonee + "', '" + ad + "', '" + rel + "' )";
                        con.s.executeUpdate(q);
                        JOptionPane.showMessageDialog(null, "Student added successfully");
                    }

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this,
                            "Could not add",
                            "try again",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            } else if (cls.equals("2")) {
                try {
                    pst = con.c.prepareStatement("select birth_certificate from class2 where roll =?");
                    int intRoll = Integer.parseInt(roll.getText());
                    pst.setInt(1, intRoll);
                    ResultSet rs = pst.executeQuery();

                    if (rs.next()) {
                        JOptionPane.showMessageDialog(null, "class2 has already the same roll no.");
                    } else {
                        String q = "insert into class2 values('" + sName + "', '" + bCert + "', '" + bdate + "', '" + agee + "', '" + gen + "', '" + cls + "', '" + rolll + "', '" + fn + "', '" + mn + "', '" + phonee + "', '" + ad + "', '" + rel + "' )";
                        con.s.executeUpdate(q);
                        JOptionPane.showMessageDialog(null, "Student added successfully");
                    }

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this,
                            "Could not add",
                            "try again",
                            JOptionPane.ERROR_MESSAGE
                    );
                }

            } else if (cls.equals("3")) {
                try {
                    pst = con.c.prepareStatement("select birth_certificate from class3 where roll =?");
                    int intRoll = Integer.parseInt(roll.getText());
                    pst.setInt(1, intRoll);
                    ResultSet rs = pst.executeQuery();

                    if (rs.next()) {
                        JOptionPane.showMessageDialog(null, "class3 has already the same roll no.");
                    } else {
                        String q = "insert into class3 values('" + sName + "', '" + bCert + "', '" + bdate + "', '" + agee + "', '" + gen + "', '" + cls + "', '" + rolll + "', '" + fn + "', '" + mn + "', '" + phonee + "', '" + ad + "', '" + rel + "' )";
                        con.s.executeUpdate(q);
                        JOptionPane.showMessageDialog(null, "Student added successfully");
                    }

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this,
                            "Could not add",
                            "try again",
                            JOptionPane.ERROR_MESSAGE
                    );
                }

            } else if (cls.equals("4")) {
                try {
                    pst = con.c.prepareStatement("select birth_certificate from class4 where roll =?");
                    int intRoll = Integer.parseInt(roll.getText());
                    pst.setInt(1, intRoll);
                    ResultSet rs = pst.executeQuery();

                    if (rs.next()) {
                        JOptionPane.showMessageDialog(null, "class4 has already the same roll no.");
                    } else {
                        String q = "insert into class4 values('" + sName + "', '" + bCert + "', '" + bdate + "', '" + agee + "', '" + gen + "', '" + cls + "', '" + rolll + "', '" + fn + "', '" + mn + "', '" + phonee + "', '" + ad + "', '" + rel + "' )";
                        con.s.executeUpdate(q);
                        JOptionPane.showMessageDialog(null, "Student added successfully");
                    }

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this,
                            "Could not add",
                            "try again",
                            JOptionPane.ERROR_MESSAGE
                    );
                }

            } else if (cls.equals("5")) {
                try {
                    pst = con.c.prepareStatement("select birth_certificate from class5 where roll =?");
                    int intRoll = Integer.parseInt(roll.getText());
                    pst.setInt(1, intRoll);
                    ResultSet rs = pst.executeQuery();

                    if (rs.next()) {
                        JOptionPane.showMessageDialog(null, "class5 has already the same roll no.");
                    } else {
                        String q = "insert into class5 values('" + sName + "', '" + bCert + "', '" + bdate + "', '" + agee + "', '" + gen + "', '" + cls + "', '" + rolll + "', '" + fn + "', '" + mn + "', '" + phonee + "', '" + ad + "', '" + rel + "' )";
                        con.s.executeUpdate(q);
                        JOptionPane.showMessageDialog(null, "Student added successfully");
                    }

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this,
                            "Could not add",
                            "try again",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        } else if (e.getSource() == updatestud) {
            setVisible(false);
            new updateStudent();
        } else if (e.getSource() == deletestud) {
            setVisible(false);
            new deleteStudent();
        } else if (e.getSource() == marks) {
            setVisible(false);
            new marks();
        } else if (e.getSource() == home){
            setVisible(false);
            new dashBoard();
        }
        else if(e.getSource() == logout)
        {
            setVisible(false);
            new login();
        }else if(e.getSource() == showstudents)
        {
            setVisible(false);
            new show_students();
        }
        else if (e.getSource() == clear)
        { // , , , , , , , , , tfsearch,
            name.setText(null);
            classs.setText(null);
            roll.setText(null);
            birthc.setText(null);
            bday.setText(null);
            age.setText(null);
            fathern.setText(null);
            mothern.setText(null);
            Phone.setText(null);
            address.setText(null);
            religion.setText(null);
        }
    }


//                    try {
//                        String q = "insert into class5 values('" + sName + "', '" + bCert + "', '" + agee + "', '" + gen + "', '" + cls + "', '" + rolll + "', '" + fn + "', '" + mn + "', '" + phonee + "', '" + ad + "', '" + rel + "' )";
//                        connect c = new connect();
//                        c.s.executeUpdate(q);
//
//                        JOptionPane.showMessageDialog(null, "Student added successfully");
//
//                    } catch (Exception ex) {
//                        JOptionPane.showMessageDialog(this,
//                                "Could not add",
//                                "try again",
//                                JOptionPane.ERROR_MESSAGE
//                        );
//

    public static void main(String[] args) {
        new addStudent();
    }
}
