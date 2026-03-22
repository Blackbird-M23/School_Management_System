package School.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.io.*;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.*;
//import com.itextpdf.text;
import javax.swing.SwingConstants;
import javax.swing.text.DefaultStyledDocument;
import javax.swing.text.StyledDocument;
import javax.swing.text.Style;
import javax.swing.text.StyleConstants;

import static java.nio.file.Files.exists;

public class fee extends JFrame implements ActionListener {

    JTextField classs, rolll, name, date, month, amount;
    JButton search, print, back, logout,  add, hPayment;
    String sName;
    fee()
    {
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JPanel p1 = new JPanel();
        p1.setLayout(null);
        p1.setBackground(new Color(255, 198, 12));
        p1.setBounds(0,0, 1600, 65);
        add(p1);

        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/money.png"));
        Image i2 = img.getImage().getScaledInstance(70,70, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(50, 0, 70, 70);
        p1.add(image);

        JLabel jLabel = new JLabel("Fee");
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
        p2.setBackground(new Color(255, 234, 234));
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
        p4.setBounds(0,500, 1300, 150);
        add(p4);

        back = new JButton("Back");
        back.setBounds(150, 60, 90, 30);
        back.setForeground(new Color(255, 176, 147));
        back.setBackground(new Color(255, 255, 255));
        back.setBorder(BorderFactory.createEmptyBorder());
        back.addActionListener(this);
        p4.add(back);

        add = new JButton("Save");
        add.setBounds(500, 60, 90, 30);
        add.setForeground(new Color(255, 239, 214));
        add.setBackground(new Color(255, 151, 74));
        add.setBorder(BorderFactory.createEmptyBorder());
        add.addActionListener(this);
        p4.add(add);

        JLabel classS = new JLabel("Class ");
        classS.setBounds(150,20,50,25);
        classS.setForeground(new Color(5, 74, 173));
        classS.setFont(new Font("Tahoma", Font.BOLD, 14));
        p2.add(classS);

        classs = new JTextField();
        classs.setBounds(200, 20, 50, 30);
        classs.setBorder(BorderFactory.createEmptyBorder());
        p2.add(classs);


        JLabel Roll = new JLabel("Roll ");
        Roll.setBounds(320,20,90,25);
        Roll.setForeground(new Color(32, 10, 236));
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

        JLabel studname = new JLabel("Student's name ");
        studname.setBounds(200,100,120,25);
        studname.setForeground(new Color(40, 190, 255));
        studname.setFont(new Font("Tahoma", Font.BOLD, 14));
        p2.add(studname);

        name = new JTextField();
        name.setBounds(390,100,300,25);
        name.setBorder(BorderFactory.createEmptyBorder());
        p2.add(name);

        JLabel dat = new JLabel("Date");
        dat.setBounds(200,140,120,25);
        dat.setForeground(new Color(40, 190, 255));
        dat.setFont(new Font("Tahoma", Font.BOLD, 14));
        p2.add(dat);

        date = new JTextField();
        date.setBounds(390,140,300,25);
        date.setBorder(BorderFactory.createEmptyBorder());
        p2.add(date);

        JLabel mnth = new JLabel("Month, paid for");
        mnth.setBounds(200,180,120,25);
        mnth.setForeground(new Color(40, 190, 255));
        mnth.setFont(new Font("Tahoma", Font.BOLD, 14));
        p2.add(mnth);

        month = new JTextField();
        month.setBounds(390,180,300,25);
        month.setBorder(BorderFactory.createEmptyBorder());
        p2.add(month);

        JLabel amnt = new JLabel("Amount");
        amnt.setBounds(200,220,120,25);
        amnt.setForeground(new Color(40, 190, 255));
        amnt.setFont(new Font("Tahoma", Font.BOLD, 14));
        p2.add(amnt);

        amount = new JTextField();
        amount.setBounds(390,220,300,25);
        amount.setBorder(BorderFactory.createEmptyBorder());
        p2.add(amount);

        setVisible(true);

//        JLabel prnt = new JLabel("Print");
//        prnt.setBounds(200,220,120,25);
//        prnt.setForeground(new Color(40, 190, 255));
//        prnt.setFont(new Font("Tahoma", Font.BOLD, 14));
//        p2.add(prnt);

        print = new JButton("Print");
        print.setBounds(650, 60, 90, 30);
        print.setForeground(new Color(255, 239, 214));
        print.setBackground(new Color(255, 151, 74));
        print.setBorder(BorderFactory.createEmptyBorder());
        print.addActionListener(this);
        p4.add(print);


        hPayment = new JButton("payment history");
        hPayment.setBounds(900, 60, 120, 30);
        hPayment.setForeground(new Color(255, 239, 214));
        hPayment.setBackground(new Color(255, 101, 74));
        hPayment.setBorder(BorderFactory.createEmptyBorder());
        hPayment.addActionListener(this);
        p4.add(hPayment);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == search)
        {
            Func f = new Func();
            ResultSet resultSet = null;

            String cls = classs.getText();
            String rol = rolll.getText();

            resultSet = f.find(rol, cls);

            try{
                if(resultSet.next())
                {
                    //name, birthc, age,bday, classs, roll, fathern, mothern, Phone, address, tfsearch, religion;
                    name.setText(resultSet.getString("student_name"));
                }
                else JOptionPane.showMessageDialog(null, "this roll doesn't exist in this class");
            }catch (Exception e1) {
                JOptionPane.showMessageDialog(null, e1.getMessage());
            }

        }
        else if(e.getSource() == print)
        {
            String claass=classs.getText();
            String rol=rolll.getText();
            sName=name.getText();
            String dte=date.getText();
            String mnth=month.getText();
            String amnt=amount.getText();
//            SimpleDateFormat dFormat=new SimpleDateFormat("dd-MM-yyyy");
//            Date date=new Date();
//            String todaydate=dFormat.format(date);

            //String createdBy=userEmail;
//            Bill bill=new Bill();
//            bill.setId(billid);
//            bill.setName(customername);
//            bill.setMobilenumber(customermobilenumber);
//            bill.setEmail(customeremail);
//            bill.setDate(todaydate);
//            bill.setTotal(total);
//            bill.setCreatedBy(createdBy);
//            BillDao.save(bill);

            String path="D:\\";
            com.itextpdf.text.Document doc= new com.itextpdf.text.Document();
            try{
                PdfWriter.getInstance(doc,new FileOutputStream(path+""+sName+".pdf"));
                doc.open();
                Paragraph cafeName=new Paragraph("                                                                     School Fee\n");
                doc.add(cafeName);
                Paragraph starLine=new Paragraph("            ************************************************************************************************************************************           \n\n\n");
                doc.add(starLine);
                Paragraph paragraph3=new Paragraph("\tClass :"+claass+"    Roll : "+rol+"\n Student Name : "+sName+"\n Month : "+mnth+"\n Total Paid : "+amnt+"\n Date : "+dte+"\n\n");
                doc.add(paragraph3);
                Paragraph line = new Paragraph("\n\n");
                doc.add(line);
                doc.add(starLine);
                PdfPTable tb1=new PdfPTable(6);
                tb1.addCell("Class");
                tb1.addCell("Roll");
                tb1.addCell("Name");
                tb1.addCell("Month");
                tb1.addCell("Amount");
                tb1.addCell("Date");

                    tb1.addCell(claass);
                    tb1.addCell(rol);
                    tb1.addCell(sName);
                    tb1.addCell(mnth);
                    tb1.addCell(amnt);
                    tb1.addCell(dte);

                doc.add(tb1);
                doc.add(starLine);
                Paragraph thanksmsg=new Paragraph("Thank you.");
                doc.add(thanksmsg);
                OpenPdf.openById(String.valueOf(sName));
            }
            catch (Exception ex)
            {
                JOptionPane.showMessageDialog(null,ex);

            }
            doc.close();
            setVisible(false);
            new fee().setVisible(true);
        }
        else if(e.getSource() == back)
        {
            setVisible(false);
            new dashBoard();
        }
        else if(e.getSource() == logout)
        {
            setVisible(false);
            new login();
        }
        else if(e.getSource() == hPayment)
        {
            setVisible(false);
            new fee_history();
        }
        else if(e.getSource() == add) {
            connect con = new connect();

            String claass=classs.getText();
            String rol=rolll.getText();
            sName=name.getText();
            String dte=date.getText();
            String mnth=month.getText();
            String amnt=amount.getText();

            if (sName.isEmpty() || claass.isEmpty() || rol.isEmpty() || dte.isEmpty() ||
                    mnth.isEmpty() || amnt.isEmpty() ) {
                JOptionPane.showMessageDialog(this,
                        "Please enter all fields",
                        "Try again",
                        JOptionPane.ERROR_MESSAGE
                );
            } else {
                try {
                    PreparedStatement ps = con.c.prepareStatement("insert into fee (class, roll, student_name, month_, amount, datee) values(?,?,?,?,?,?)");
                    ps.setString(1, claass);
                    ps.setString(2, rol);
                    ps.setString(3, sName);
                    ps.setString(4, mnth);
                    ps.setString(5, amnt);
                    ps.setString(6, dte);

                    ps.executeUpdate();
                    JOptionPane.showMessageDialog(null, "Fee added successfully");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this,
                            "Could not add",
                            "try again",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        }

    }

    public class OpenPdf{
        public static void openById(String id)
        {
            try{
                if(new File("D:\\"+id+".pdf").exists())
                {
                    Process p = Runtime.getRuntime().exec("rundll32 url.dll,FileProtocolHandler D:\\"+id+".pdf");
                }
                else JOptionPane.showMessageDialog(null, "File doesn't exists");
            }catch (Exception e)
            {
                JOptionPane.showMessageDialog(null, e);
            }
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
        new fee();
    }
}
