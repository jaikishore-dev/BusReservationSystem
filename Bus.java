package BusReservationSystem_package;

public class Bus {
	
	private int busNo;
	private int capacity;
	private boolean ac; 
	Bus(int no,int cap,boolean ac)
	{
		this.busNo = no;
		this.capacity=cap;
		this.ac=ac;
	}
	
	public int getBusNo()
	{
		return busNo;
	}
	
	public int getCapacity() // getter method() or accessor method
	{
		return capacity;
	}
	public void setCapacity(int cap) // setter method() or mutator method
	{
		capacity = cap;
	}
	public boolean isAc()
	{
		return ac;
	}
	public void getAc(boolean ac)
	{
		this.ac = ac;
	}
	
	public void displayBusInfo()
	{
		System.out.println();
		System.out.println("Bus No       : "+busNo);
		System.out.println("Bus capacity : "+capacity);
		System.out.println("Bus Ac       : "+ac);
		System.out.println("----------------------------");
		
	}

}
