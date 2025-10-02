package BusReserv;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

public class BookingDao {
public int getBookedCount(int BusNo,Date date)throws SQLException{
	String query="Select count(passenger_name) from booking where bus_No=? and travel_date=?";
	Connection con=Dbconnection.getConnection();
	PreparedStatement pst = con.prepareStatement(query);
	java.sql.Date sqldate=new java.sql.Date(date.getTime());
	pst.setInt(1, BusNo);
	pst.setDate(2, sqldate);
	ResultSet rs=pst.executeQuery();
	rs.next();
	return rs.getInt(1);
}
public void addBooking(Booking booking)throws SQLException{
	String query="insert into booking values(?,?,?)";
	Connection con = Dbconnection.getConnection();
	java.sql.Date sqldate=new java.sql.Date(booking.date.getTime());
	PreparedStatement pst=con.prepareStatement(query);
	pst.setString(1,booking.PassengerName);
	pst.setInt(2, booking.BusNo);
	pst.setDate(3, sqldate);
	pst.executeUpdate();
	
	
}
}
