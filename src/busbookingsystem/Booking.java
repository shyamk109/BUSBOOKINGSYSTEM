package busbookingsystem;

import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;
import java.util.Arrays;
import java.util.ArrayList;
public class Booking {
     String PassengerName;
    int BusNo;
    Date date;

    Booking()
    {
        Scanner sc=new Scanner(System.in);

        System.out.println("ENTER PASSENGER NAME: ");
        PassengerName=sc.next();

        System.out.println("ENTER BUSNO: ");
        BusNo=sc.nextInt();

        System.out.println("ENTER DATE :DD-MM-YYYY");
        String DateInput=sc.next();
        SimpleDateFormat dateFormat=new SimpleDateFormat("dd-MM-yyyy");

        try {
            date=dateFormat.parse(DateInput);
        } catch (ParseException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
    public boolean IsAvailable() throws SQLException
    {
        Busdao busdao=new Busdao();
        Bookingdao bookingdao=new Bookingdao();

        int capacity=busdao.getcapacity(BusNo);
        int booked=bookingdao.bookedcount(BusNo,date);
        
        return booked<capacity;
    }

    // public static void Cancel(ArrayList<Booking> bookings)
    // {
    //     Scanner sc=new Scanner(System.in);
    //     System.out.println("enter passenger name: ");
    //     String name=sc.next();

    //     System.out.println("enter busno :");
    //     int busno=sc.nextInt();

    //     System.out.println("enter date");
    //     String date=sc.next();

    //     Date dates=null;
    //     SimpleDateFormat dateFormat=new SimpleDateFormat("dd-MM-yyyy");
    //     try{
    //        dates=dateFormat.parse(date);
    //     }
    //     catch(ParseException e)
    //     {
    //         e.printStackTrace();
    //     }

    //     for(Booking b:bookings)
    //     {
    //         if(b.PassengerName.equals(name) && b.BusNo==busno && b.date.equals(dates))
    //         {
    //             bookings.remove(b);
    //             System.out.println("booking canceled");
    //         }
    //         else{
    //             System.out.println("no match found");
    //         }
    //     }
    // }


}
