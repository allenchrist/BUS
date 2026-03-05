package BUS_BOOKINGS;
import java.util.*;
public class Main {
	public static void main(String[]args)
	{
		ArrayList<Bus_Details>bus=new ArrayList<Bus_Details>();
		
		bus.add(new Bus_Details(1,true,2));
		bus.add(new Bus_Details(2,true,45));
		bus.add(new Bus_Details(3,true,50));
		for(Bus_Details b:bus)
		{
			System.out.println(b.BusNo);
		}
		ArrayList<Passenger_Details>pas=new ArrayList<Passenger_Details>();
		int useropt=1;
		Scanner sc=new Scanner(System.in);
		while(useropt==1)
		{
			System.out.println("Enter option");
			useropt=sc.nextInt();
			if(useropt==1)
			{
				Passenger_Details p=new Passenger_Details();
				pas.add(p);
				if(p.isAvailable(pas, bus))
			    {
			        pas.add(p);
			        System.out.println("Booking Confirmed");
			    }
			    else
			    {
			        System.out.println("Bus Full. Booking Failed");
			    }
			}
			else
			{
				System.out.print("Exiting....");
			}
		}
	}
}
