package BusReserv;
import java.util.*;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
public class Booking {
 String PassengerName;
 int BusNo;
 Date date;
 
 Booking(){
	 Scanner Scan=new Scanner(System.in);
	 System.out.println("Enter name of passenger:");
	  PassengerName =Scan.next();
	  System.out.println("Enter the Bus No:");
	  BusNo=Scan.nextInt();
	  System.out.println("Enter the date dd-mm-yy");
	  String dataInput=Scan.next();
	  SimpleDateFormat dateFormat=new SimpleDateFormat("dd-MM-yyyy");
	  try {
		date=dateFormat.parse(dataInput);
	} catch (ParseException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	  
 }
 public  boolean isAvailable() throws SQLException{
	 BusDao busdao = new BusDao();
	 BookingDao bookingdao = new BookingDao();
	 int capacity=busdao.getCapacity(BusNo);
	 
	 int booked=bookingdao.getBookedCount(BusNo,date);
	 
	 return booked<capacity?true:false;
 
}
}
 
 
 
 

