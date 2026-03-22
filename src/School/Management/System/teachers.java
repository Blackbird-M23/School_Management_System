package School.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class teachers extends JFrame implements ActionListener {

    JButton back, add, update , delete, search, show;
    JTextField ID, name, bday, NID, phone, adrss, edu, fjoin, sub, religion, position;
    //JComboBox com;
    String gen, mtrainer;
    JRadioButton male, female, others, yes, no;
    teachers()
    {
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JPanel p1 = new JPanel();
        p1.setLayout(null);
        p1.setBackground(new Color(154, 144, 135));
        p1.setBounds(0,0, 1600, 65);
        add(p1);

        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/teacher.png"));
        Image i2 = img.getImage().getScaledInstance(70,70, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(50, 0, 70, 70);
        p1.add(image);

        JLabel jLabel = new JLabel("Teachers");
        jLabel.setBounds(130,0,200, 70);
        jLabel.setForeground(new Color(7, 63, 1));
        jLabel.setFont(new Font("monospaced", Font.BOLD, 35));
        p1.add(jLabel);

        JPanel p2 = new JPanel();
        p2.setLayout(null);
        p2.setBackground(new Color(255, 204, 53));
        p2.setBounds(0,560, 1400, 100);
        add(p2);

        JPanel p3 = new JPanel();
        p3.setLayout(null);
        p3.setBackground(new Color(255, 242, 188));
        p3.setBounds(0,75, 210, 475);
        add(p3);

        JPanel p4 = new JPanel();
        p4.setLayout(null);
        p4.setBackground(new Color(154, 155, 143));
        p4.setBounds(215,75, 1400, 475);
        add(p4);


        back = new JButton("Back");
        back.setBounds(10, 400, 90, 30);
        back.setForeground(new Color(255, 255, 255));
        back.setBackground(new Color(17, 180, 229));
        back.setBorder(BorderFactory.createEmptyBorder());
        back.addActionListener(this);
        p3.add(back);

        show = new JButton("show all teachers");
        show.setBounds(10, 200, 130, 30);
        show.setForeground(new Color(29, 89, 3));
        show.setBackground(new Color(163, 229, 86));
        show.setBorder(BorderFactory.createEmptyBorder());
        show.addActionListener(this);
        p3.add(show);

        search = new JButton("Search");
        search.setBounds(450, 20, 130, 30);
        search.setForeground(new Color(2, 1, 1));
        search.setBackground(new Color(86, 203, 229));
        search.setBorder(BorderFactory.createEmptyBorder());
        search.addActionListener(this);
        p4.add(search);

        add = new JButton("Add");
        add.setBounds(400, 10, 90, 30);
        add.setForeground(new Color(255, 255, 255));
        add.setBackground(new Color(16, 75, 2));
        add.setBorder(BorderFactory.createEmptyBorder());
        add.addActionListener(this);
        p2.add(add);

        update = new JButton("Update");
        update.setBounds(580, 10, 90, 30);
        update.setForeground(new Color(255, 255, 255));
        update.setBackground(new Color(255, 107, 0));
        update.setBorder(BorderFactory.createEmptyBorder());
        update.addActionListener(this);
        p2.add(update);

        delete = new JButton("Delete");
        delete.setBounds(760, 10, 90, 30);
        delete.setForeground(new Color(255, 255, 255));
        delete.setBackground(new Color(255, 65, 0));
        delete.setBorder(BorderFactory.createEmptyBorder());
        delete.addActionListener(this);
        p2.add(delete);

        JLabel id = new JLabel("ID ");
        id.setBounds(100,20,60,25);
        id.setForeground(new Color(0, 0, 0));
        id.setFont(new Font("Tahoma", Font.BOLD, 14));
        p4.add(id);

        ID = new JTextField();
        ID.setBounds(230,20,180,25);
        ID.setBorder(BorderFactory.createEmptyBorder());
        p4.add(ID);

        JLabel namee = new JLabel("Teacher's name ");
        namee.setBounds(100,60,150,25);
        namee.setForeground(new Color(0, 0, 0));
        namee.setFont(new Font("Tahoma", Font.BOLD, 14));
        p4.add(namee);

        name = new JTextField();
        name.setBounds(230,60,300,25);
        name.setBorder(BorderFactory.createEmptyBorder());
        p4.add(name);

        JLabel nid = new JLabel("NID");
        nid.setBounds(100,100,120,25);
        nid.setForeground(new Color(0, 0, 0));
        nid.setFont(new Font("Tahoma", Font.BOLD, 14));
        p4.add(nid);

        NID = new JTextField();
        NID.setBounds(230,100,300,25);
        NID.setBorder(BorderFactory.createEmptyBorder());
        p4.add(NID);

        JLabel bd = new JLabel("Birhtdate ");
        bd.setBounds(100,140,120,25);
        bd.setForeground(new Color(0, 0, 0));
        bd.setFont(new Font("Tahoma", Font.BOLD, 14));
        p4.add(bd);

        bday = new JTextField();
        bday.setBounds(230,140,300,25);
        bday.setBorder(BorderFactory.createEmptyBorder());
        p4.add(bday);

        JLabel gend = new JLabel("Gender");
        gend.setBounds(100,180,120,25);
        gend.setForeground(new Color(0, 0, 0));
        gend.setFont(new Font("Tahoma", Font.BOLD, 14));
        p4.add(gend);

//        String[] val = {"Male", "Female", "Others"};
//        com = new JComboBox(val);
//        com.setBounds(230,180,90,25);
//        gen = (String)com.getSelectedItem();
        male = new JRadioButton("Male");
        female = new JRadioButton("Female");
        others = new JRadioButton("Others");
        male.setBounds(230, 180, 65, 20);
        female.setBounds(295, 180, 75, 20);
        others.setBounds(375, 180, 65, 20);
        p4.add(male);
        p4.add(female);
        p4.add(others);
        ButtonGroup g = new ButtonGroup();
        g.add(male);
        g.add(female);
        g.add(others);
        //p4.add(com);

        JLabel ph = new JLabel("Phone no. ");
        ph.setBounds(100,220,120,25);
        ph.setForeground(new Color(0, 0, 0));
        ph.setFont(new Font("Tahoma", Font.BOLD, 14));
        p4.add(ph);

        phone = new JTextField();
        phone.setBounds(230,220,300,25);
        phone.setBorder(BorderFactory.createEmptyBorder());
        p4.add(phone);

        JLabel ad = new JLabel("Address");
        ad.setBounds(100,260,120,25);
        ad.setForeground(new Color(0, 0, 0));
        ad.setFont(new Font("Tahoma", Font.BOLD, 14));
        p4.add(ad);

        adrss = new JTextField();
        adrss.setBounds(230,260,300,25);
        adrss.setBorder(BorderFactory.createEmptyBorder());
        p4.add(adrss);

        JLabel edq = new JLabel("Educational Qualification");
        edq.setBounds(100,300,190,25);
        edq.setForeground(new Color(0, 0, 0));
        edq.setFont(new Font("Tahoma", Font.BOLD, 14));
        p4.add(edq);

        edu = new JTextField();
        edu.setBounds(300,300,300,25);
        edu.setBorder(BorderFactory.createEmptyBorder());
        p4.add(edu);

        JLabel jdate = new JLabel("Joining date");
        jdate.setBounds(100,340,120,25);
        jdate.setForeground(new Color(0, 0, 0));
        jdate.setFont(new Font("Tahoma", Font.BOLD, 14));
        p4.add(jdate);

        fjoin = new JTextField();
        fjoin.setBounds(230,340,300,25);
        fjoin.setBorder(BorderFactory.createEmptyBorder());
        p4.add(fjoin);

        JLabel subt = new JLabel("Sub. based training");
        subt.setBounds(100,380,160,25);
        subt.setForeground(new Color(0, 0, 0));
        subt.setFont(new Font("Tahoma", Font.BOLD, 14));
        p4.add(subt);

        sub = new JTextField();
        sub.setBounds(250,380,300,25);
        sub.setBorder(BorderFactory.createEmptyBorder());
        p4.add(sub);

        JLabel masterTrainer = new JLabel("Master trainer");
        masterTrainer.setBounds(100,420,120,25);
        masterTrainer.setForeground(new Color(0, 0, 0));
        masterTrainer.setFont(new Font("Tahoma", Font.BOLD, 14));
        p4.add(masterTrainer);

//        master = new JTextField();
//        master.setBounds(230,420,300,25);
//        master.setBorder(BorderFactory.createEmptyBorder());
//        p4.add(master);
        yes = new JRadioButton("Yes");
        no = new JRadioButton("No");
        yes.setBounds(230, 420, 60, 20);
        no.setBounds(295, 420, 60, 20);
        p4.add(yes);
        p4.add(no);
        ButtonGroup group = new ButtonGroup();
        group.add(yes);
        group.add(no);

        JLabel pos = new JLabel("Position");
        pos.setBounds(650,60,70,25);
        pos.setForeground(new Color(0, 0, 0));
        pos.setFont(new Font("Tahoma", Font.BOLD, 14));
        p4.add(pos);

        position = new JTextField();
        position.setBounds(730,60,120,25);
        position.setBorder(BorderFactory.createEmptyBorder());
        p4.add(position);

        JLabel relig = new JLabel("Religion");
        relig.setBounds(630,420,100,25);
        relig.setForeground(new Color(0, 0, 0));
        relig.setFont(new Font("Tahoma", Font.BOLD, 14));
        p4.add(relig);

        religion = new JTextField();
        religion.setBounds(700,420,100,25);
        religion.setBorder(BorderFactory.createEmptyBorder());
        p4.add(religion);


        setVisible(true);
    }

    public class func{
        connect connect = new connect();
        ResultSet rs1 = null;
        PreparedStatement ps = null;

        public ResultSet find(String s)
        {
            try{
                ps = connect.c.prepareStatement("select * from teacher where id = ?");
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
        if(e.getSource() == add)
        {
            connect con = new connect();
//ID, name, bday, NID, phone, adrss, edu, fjoin, master, sub;
            String sid = ID.getText();
            String sName = name.getText();
            String bd = bday.getText();
            String snid = NID.getText();
            String ph = phone.getText();
            String ad = adrss.getText();
            String ed = edu.getText();
            String join = fjoin.getText();
            //String smaster = master.getText();
            String ssub = sub.getText();
            String rel = religion.getText();
            String pos = position.getText();

            if (male.isSelected()) {
                gen = male.getText();
            } else if (female.isSelected()) {
                gen = female.getText();
            } else if (others.isSelected()) {
                gen = others.getText();
            }

            if(yes.isSelected()){
                mtrainer = yes.getText();
            } else if(no.isSelected())
            {
                mtrainer = no.getText();
            }

            if (sid.isEmpty() || sName.isEmpty() || pos.isEmpty() || bd.isEmpty() || snid.isEmpty() ||
                    gen.isEmpty() || ph.isEmpty() || ad.isEmpty() ||
                    ed.isEmpty() || join.isEmpty() || mtrainer.isEmpty() || ssub.isEmpty() || rel.isEmpty() ) {
                JOptionPane.showMessageDialog(this,
                        "Please enter all fields",
                        "Try again",
                        JOptionPane.ERROR_MESSAGE
                );
            }
            else {
                try {
                    PreparedStatement pst = con.c.prepareStatement("select NID from teacher where ID =?");
                    int intID = Integer.parseInt(snid);
                    pst.setInt(1, intID);
                    ResultSet rs = pst.executeQuery();

                    if (rs.next()) {
                        JOptionPane.showMessageDialog(null, "Another teacher already has the same ID no.");
                    } else {
                        String q = "insert into teacher values('"+sid+"','" + sName + "', '"+pos+"', '"+snid+"', '"+bd+"', '" + gen + "', '" + ph + "', '" + ad + "', '" + ed + "', '" + join + "', '" + ssub + "' , '" + mtrainer + "', '" + rel + "')";
                        con.s.executeUpdate(q);
                        JOptionPane.showMessageDialog(null, "Teacher added successfully");
                    }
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
            String sid = ID.getText();
            String sName = name.getText();
            String bd = bday.getText();
            String snid = NID.getText();
            String ph = phone.getText();
            String ad = adrss.getText();
            String ed = edu.getText();
            String join = fjoin.getText();
            //String smaster = master.getText();
            String ssub = sub.getText();
            String rel = religion.getText();
            String pos = position.getText();

            if (male.isSelected()) {
                gen = male.getText();
            } else if (female.isSelected()) {
                gen = female.getText();
            } else if (others.isSelected()) {
                gen = others.getText();
            }

            if(yes.isSelected()){
                mtrainer = yes.getText();
            }
            else if(no.isSelected())
            {
                mtrainer = no.getText();
            }

            try {
                connect C = new connect();

                PreparedStatement ps = C.c.prepareStatement("update teacher set teachers_name = ?, position = ?, nid = ?,  birth_date = ?, gender = ?, phone = ?, address = ?, edu_qualification = ?, join_date = ?, sub_training = ?, master_trainer = ?, religion = ? where id = ?");
                ps.setString(1, sName);
                ps.setString(2, pos);
                ps.setString(3, snid);
                ps.setString(4, bd);
                ps.setString(5,  gen);
                ps.setString(6,ph);
                ps.setString(7, ad);
                ps.setString(8, ed);
                ps.setString(9, join);
                ps.setString(10, ssub);
                ps.setString(11, mtrainer);
                ps.setString(12, rel);
                ps.setString(13, sid);

                ps.executeUpdate();
                JOptionPane.showMessageDialog(null, "Teacher's info updated successfully");

            } catch (Exception exp) {
                exp.printStackTrace();
            }

        }
        else if(e.getSource() == delete)
        {
            int a = JOptionPane.showConfirmDialog(this,"Do you want to delete this teacher?", "Select", JOptionPane.YES_NO_OPTION);
            if(a == 0) {
                try {
                    String sid = ID.getText();
                    connect C = new connect();
                    PreparedStatement ps = C.c.prepareStatement("delete from teacher where ID = ?");
                    ps.setString(1, sid);
                    ps.executeUpdate();
                    JOptionPane.showMessageDialog(null, "Teacher's info deleted successfully");

                } catch (Exception exp) {
                    exp.printStackTrace();
                }
            }
        }
        else if(e.getSource() == search)
        {
            Func f = new Func();
            ResultSet resultSet = null;

            String sid = ID.getText();
            String sName = "NAME";
            String bd = "bd";
            String snid = "nid";
            //String gen = "g";
            String ph = "phone";
            String ad = "adrss";
            String ed = "edu";
            String join = "fjoin";
            //String smaster = "master";
            String ssub = "sub";
            String rel = "religion";
            String pos = "position";

            resultSet = f.find(sid);

            try{
                if(resultSet.next())
                {
                    //name, birthc, age,bday, classs, roll, fathern, mothern, Phone, address, tfsearch, religion;
                    ID.setText(resultSet.getString("id"));
                    name.setText(resultSet.getString("teachers_name"));
                    bday.setText(resultSet.getString("birth_date"));
                    NID.setText(resultSet.getString("nid"));
                    phone.setText(resultSet.getString("phone"));
                    adrss.setText(resultSet.getString("address"));
                    edu.setText(resultSet.getString("edu_qualification"));
                    fjoin.setText(resultSet.getString("join_date"));
                    //master.setText(resultSet.getString("master_trainer"));
                    sub.setText(resultSet.getString("sub_training"));
                    religion.setText(resultSet.getString("religion"));
                    position.setText(resultSet.getString("position"));
                    gen = resultSet.getString("gender");
                    mtrainer = resultSet.getString("master_trainer");
                    if ("Male".equals(gen)) {
                        male.setSelected(true);
                    } else if ("Female".equals(gen)) {
                        female.setSelected(true);
                    } else if ("Others".equals(gen)) {
                        others.setSelected(true);
                    }

                    if("Yes".equals(mtrainer)){
                        yes.setSelected(true);
                    }
                    else if("No".equals(mtrainer)){
                        no.setSelected(true);
                    }

                }
                else JOptionPane.showMessageDialog(null, "this ID doesn't exist");
            }catch (Exception e1) {
                JOptionPane.showMessageDialog(null, e1.getMessage());
            }
        }
        else if(e.getSource() == back)
        {
            setVisible(false);
            new dashBoard();
        }
        else if(e.getSource() == show)
        {
            setVisible(false);
            new showTeachers();
        }

    }

    public class Func{
        connect connect = new connect();
        ResultSet rs1 = null;
        PreparedStatement ps = null;

        public ResultSet find(String s)
        {
            try{
                ps = connect.c.prepareStatement("select * from teacher where id = ?");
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
        new teachers();
    }

}
