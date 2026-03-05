package BUS_BOOKINGS;
import java.util.*;
public class Passenger_Details {
	 String name;
	 int BusNo;
	 int age;
	
	Passenger_Details()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Your Name");
		name=sc.nextLine();
		System.out.println("Enter Bus NUmber");
		BusNo=sc.nextInt();
		
		System.out.println("Enter Your age");
		age=sc.nextInt();
		
	}
	 public boolean isAvailable(ArrayList<Passenger_Details> pas,
             ArrayList<Bus_Details> bus)
		{
			int capacity = 0;
			for(Bus_Details b : bus)
			{
				if(b.BusNo == BusNo)
				{
				capacity = b.Capacity;
				}
			}
			
			int count = 0;
			
			
			for(Passenger_Details p : pas)
			{
				if(p.BusNo == BusNo)
				{
					count++;
				}
			}
			
			return count < capacity;
		}
	
}
