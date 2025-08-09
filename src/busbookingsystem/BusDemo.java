package busbookingsystem;

import java.sql.Date;
import java.sql.SQLException;
import java.util.Scanner;
import java.util.Arrays;
import java.util.ArrayList;
public class BusDemo {
    public static void main(String []args) throws SQLException
    {
        
     Busdao busdao=new Busdao();
     busdao.displayinfo();
       
        Scanner sc=new Scanner(System.in);
        int UserOpt=1;
        while(UserOpt==1)
        {
            System.out.println("\t\t\tEnter 1 to Book \n\t\t\tEnter 2 to cancel\n\t\t\tEnter 3 to exit");
            UserOpt=sc.nextInt();
            if(UserOpt==1)
            {
                Booking booking=new Booking();
                if(booking.IsAvailable())
                {
                    Bookingdao bookingdao=new Bookingdao();
                    bookingdao.addbooking(booking);
                    System.out.println("BOOKING IS CONFIRMED..");
                }
                else{
                    System.out.println("SORRY BUS IS FULL..");
                }
            }
            else if(UserOpt==2)
            {
                System.out.println("ENTER ID NO TO CANCEL");
                int num=sc.nextInt();
                Bookingdao bookingdao=new Bookingdao();
                bookingdao.Cancelbooking(num);
            }
            else if(UserOpt==3)
            {
                System.out.println("thanks for coming..bye");
            }
        }
    }
}
