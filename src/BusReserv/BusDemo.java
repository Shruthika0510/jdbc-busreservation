package BusReserv;
import java.util.Scanner;
import java.sql.SQLException;
import java.util.ArrayList;
public class BusDemo {
public static void main(String[] args) {
	try {
	BusDao busdao =new BusDao();
	busdao.displayBusInfo();
	
	
	
	
	
	
	int useropt=1;
	Scanner Scan=new Scanner(System.in);
	
	
	while(useropt==1) {
			System.out.println("enter 1 to Book and 2 Exit");
			useropt=Scan.nextInt();	
			
			if(useropt==1) {
				System.out.println("********************Booking***********************");
				Booking booking=new Booking();
				try {
					if(booking.isAvailable()) {
						BookingDao bookingdao=new BookingDao();
						bookingdao.addBooking(booking);
						System.out.println("********************your Booking Process is Completed***********************");
						
					}
					else
						System.out.println("Sorry,Bus is full.Try another Bus or Date");
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			else {
				System.out.println("thanks for visiting,come again");
			}
		}
	
	}
	catch(Exception e) {
		
	}
	}
}



