package busbookingsystem;

import java.sql.*;

public class Busdao {
    public void displayinfo() throws SQLException
    {
        String query="select * from bus";
        Connection con=DBconnection.getconnection();
        Statement st=con.createStatement();
        ResultSet rs=st.executeQuery(query);
        while(rs.next())
        {
            System.out.println("BUS NO: "+rs.getInt(1));
            System.out.println("BUS CAPACITY: "+rs.getInt(2));
        }

    }
    public int getcapacity(int a)throws SQLException
    {
        String query="select capacity from bus where busno="+a;
        Connection con=DBconnection.getconnection();
        Statement st=con.createStatement();
        ResultSet rs=st.executeQuery(query);
        rs.next();
        return rs.getInt(1);

    }
}
