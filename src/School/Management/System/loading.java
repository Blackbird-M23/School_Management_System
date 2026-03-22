package School.Management.System;

import javax.swing.*;
import java.awt.*;

public class loading extends JFrame implements Runnable{

    Thread t;
    JProgressBar Bar;

    public void run()
    {
        try{
            for(int i = 1; i <= 101; i++)
            {
                int max = Bar.getMaximum();
                int val = Bar.getValue();

                if(val < max) Bar.setValue(Bar.getValue() + 1);
                else {
                    setVisible(false);
                    new dashBoard();
                }
                Thread.sleep(67);
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    loading()
    {
        t = new Thread(this);

        setBounds(450,150,450,350);
        getContentPane().setBackground(Color.white);
        setLayout(null);

        JLabel Head = new JLabel("School Management System");
        Head.setBounds(31, 20, 420, 40);
        Head.setForeground(new Color(255, 138, 20));
        Head.setFont(new Font("Raleway", Font.BOLD, 29));
        add(Head);

        Bar = new JProgressBar();
        Bar.setBounds(64, 80, 300, 20);
        Bar.setStringPainted(true);
        add(Bar);

        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/loading__.gif"));
        Image i2 = img.getImage().getScaledInstance(280,280, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(75, 120, 280, 280);
        add(image);

        t.start();
        setVisible(true);
    }


    public static void main(String[] args) {
        new loading();
    }
}
