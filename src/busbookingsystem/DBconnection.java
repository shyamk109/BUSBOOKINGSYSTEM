package busbookingsystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBconnection {
   private static final String url= "jdbc:oracle:thin:@localhost:1521:XE";
   private static final String username="system";
   private static final String password="shyam123";

    public static Connection getconnection() throws SQLException
    {
        return DriverManager.getConnection(url, username, password);
    }
    
}
