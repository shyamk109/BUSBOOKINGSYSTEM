package busbookingsystem;

import java.util.Date;
import java.sql.*;
import oracle.jdbc.OraclePreparedStatement;

public class Bookingdao {
    public int bookedcount(int busno,Date date)throws SQLException
    {
         String query="select count(*) from booking where busno=? and traveldate=?";
        Connection con=DBconnection.getconnection();
        PreparedStatement pst=con.prepareStatement(query);
        java.sql.Date sqldate=new java.sql.Date(date.getTime());
        pst.setInt(1,busno);
        pst.setDate(2,sqldate);
        ResultSet rs=pst.executeQuery();
        rs.next();
        return rs.getInt(1);
    }
    public void addbooking(Booking booking)throws SQLException
    {
        String query="insert into booking(name,busno,traveldate) values(?,?,?)  RETURNING id INTO ?";
        Connection con=DBconnection.getconnection();
         OraclePreparedStatement pst = (OraclePreparedStatement) con.prepareStatement(query);
        //PreparedStatement pst=con.prepareStatement(query);
        java.sql.Date sqldate=new java.sql.Date(booking.date.getTime());
        pst.setString(1,booking.PassengerName);
        pst.setInt(2,booking.BusNo);
        pst.setDate(3,sqldate);
        pst.registerReturnParameter(4, java.sql.Types.INTEGER);
        pst.executeUpdate();
         try (ResultSet rs = pst.getReturnResultSet()) {
        if (rs.next()) {
            int generatedId = rs.getInt(1);
            System.out.println("Your booking is confirmed, booking id is " + generatedId);
        }
    }
    pst.close();
    con.close();
    }

    public void Cancelbooking(int num) throws SQLException
    {
        String query="delete from  booking where id=?";
        Connection con=DBconnection.getconnection();
        PreparedStatement pst=con.prepareStatement(query);
        pst.setInt(1,num);
        int deleted_row=pst.executeUpdate();
        if(deleted_row>0)
        {
            System.out.println("booking with id "+num+" cancelled successfully..");
        }
        else{
            System.out.println("no booking id found");
        }
    }
}
