package BusReserv;

public class Bus {
     private int busNo;
     private boolean  ac;
     private int capacity;//get and set methods
 
 Bus(int no,boolean ac,int cap){
	 this.busNo=no;
	 this.ac=ac;
	 this.capacity=cap;
 }
 
 public int getCapacity(){//get method---access method
	 return capacity;
 }
 public int getbusNo() {
	 return busNo;
 }
 public boolean isAc() {
	 return ac;
 }
 
 public void setAc(boolean ac) {
	 this.ac=ac;
 }
 public void setCapacity(int cap){//set method----mutator
	 capacity=cap;
 }
 
 public void displayBusInfo() {
	 System.out.println("Bus No : "+busNo+" Ac: "+ac+" Capacity: "+capacity);
 }
 
}
