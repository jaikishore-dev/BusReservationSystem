package BusReservationSystem_package;
import java.util.Scanner;

import java.util.ArrayList;
public class BusDemo {
	public static void main(String[] args)
	{
		ArrayList<Bus> buses = new ArrayList<>();
		ArrayList<Booking> bookings = new ArrayList<>();
		
		buses.add(new Bus(1,2,true));
		buses.add(new Bus(2,3,false));
		buses.add(new Bus(3,4,true));
		
		for(Bus b: buses )
		{
			b.displayBusInfo();
		}
		
		Scanner in = new Scanner(System.in);
		int userOperation =1;
		while(userOperation==1) {
		   System.out.println("Enter 1 to Booking & 2 to Exit : ");
		   userOperation = in.nextInt();
		   if(userOperation==1)
		   {
			   
			   Booking booking = new Booking();
			   if(booking.isAvailable(buses,bookings))
			   {
				   bookings.add(booking);
				   System.out.println("Booking is confirmed !!");
			   }
			   else 
			   {
				   System.out.println("Sorry Booking is full , so try another bus or date");
			   }
			
		   }
		
		}
		
	}

}
