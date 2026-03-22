package School.Management.System;

import java.sql.*;
public class connect {
    Connection c;
    Statement s;
    connect()
    {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/schoolms", "root","Ezio121mason");
            s = c.createStatement();

        }catch(Exception e)
        {
            //System.exit(102);
            e.printStackTrace();
        }
    }
}
