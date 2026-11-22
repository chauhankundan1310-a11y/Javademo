package Basics;

import java.util.Scanner;

public class FlightFunction {
	static String source;
	static String destination;
	static String airlineName;
	static byte noOfPassengers;
	static double ticketPrice = 3499.50;
	static double bookingPrice , finalTicketPrice;
	static boolean bookingStatus = false;
	static String passengerCategory;
	static double discount = 0.0;
	
	static double calculateFinalTicketFare(double percent) {
//		discount = percent;
		double amountTopay = bookingPrice - bookingPrice*discount/100;
		return amountTopay;
	}
	
	static void setBookingDetails() {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter the airline name, source, Destination");
		airlineName = sc.next();
		source = sc.next();
		destination = sc.next();
		
		System.out.println("The tickets price is Rs. " + ticketPrice);
		System.out.println("Please enter no of passengers");
		noOfPassengers = sc.nextByte();
		System.out.println("please enter the passenger category as 'regular' or 'student' or 'armed forced'?");
		
		sc.nextLine();
		
		passengerCategory = sc.nextLine();
		if (noOfPassengers > 0 && noOfPassengers <=5) {
		bookingPrice = noOfPassengers * ticketPrice;
		switch(passengerCategory) {
		case "regular":
			discount = 5.0;
			break;
		
		case "Student":
			discount = 10.0;
			break;
			
		case "armed forced":
			discount = 20.0;
			break;
			
			default :
				System.err.println("please Provide valid Category");
		
		}
		bookingStatus = true;
		}else {
			System.err.println("Your booking cannot be processed, as number of passengers must be 1 to 5");
			bookingPrice = 0;
		}
		sc.close();
	}
	static void displayBookigInformation() {
		System.out.println("*****");
		System.out.println("Your Flight booking details as follows: ");
		System.out.println("Airline Name: " + airlineName);
		System.out.println("From: " + source);
		System.out.println("To: " + destination);
		System.out.println("No of Passengers: "+ noOfPassengers);
		System.out.println("After " + discount + "% discount, The Total booking amount is Rs." + finalTicketPrice);
	}
	
	public static void main(String[] args) {
		
		setBookingDetails();
		
		finalTicketPrice = calculateFinalTicketFare(5.0);
		if(bookingStatus) {
		System.out.println("You need to pay rupees Rs. " + finalTicketPrice);
		bookingStatus= true;
		System.out.println("Your booking is confirmed!");
		
		displayBookigInformation();
		}
		
		
	}

}
