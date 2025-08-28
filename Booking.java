package BusReservationSystem_package;
import java.util.Date;
import java.util.ArrayList;
import java.util.Scanner;
import java.text.ParseException;
import java.text.SimpleDateFormat;
public class Booking {
	Scanner in = new Scanner(System.in);
	
	String pasengerName;
	int busNo;
	Date date;
	
	Booking()
	{
		System.out.print("Enter Pasenger Name : ");
		this.pasengerName= in.nextLine();
		System.out.print("Enter bus NO : ");
		this.busNo= in.nextInt();
		System.out.print("Enter Date (dd-MM-yyy) : ");
		String dateInput_String = in.next(); // we have to convert String dateInput into DATE object 
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyy");
	    try {
			date = dateFormat.parse(dateInput_String);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	   
	}
	
	public boolean isAvailable(ArrayList<Bus> buses, ArrayList<Booking> bookings)
	{
		int capacity=0;
		for( Bus bus : buses)
		{
			if(bus.getBusNo()==busNo)
			{
				capacity = bus.getCapacity();
			}
		}
		
		int booked=0;
		for(Booking b: bookings)
		{
			if(b.busNo==busNo && b.date.equals(date))
			{
				booked++;
			}
		}
		
		return capacity>booked ? true : false;
		
	}
	

}
