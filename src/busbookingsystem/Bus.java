package busbookingsystem;

import java.sql.Date;
import java.util.Scanner;
import java.util.Arrays;
import java.util.ArrayList;
public class Bus {
    private int BusNo;
    private int Capacity;

    Bus(int No,int Cap)
    {
        this.BusNo=No;
        this.Capacity=Cap;
    }
    //getter
    public int GetCapacity()
    {
        return Capacity;
    }
     //setter
    public void SetCapacity(int Cap)
    {
        Capacity=Cap;
    }

    //getter
    public int GetBusNo()
    {
        return BusNo;
    }
    //no setter for busno ,it cant be modified..


   public void DisplayInfo(){
   System.out.println("BUSNO: "+BusNo +"TOTAL CAPACITY "+Capacity);
    }
}
