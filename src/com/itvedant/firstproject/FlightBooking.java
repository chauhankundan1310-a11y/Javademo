package com.itvedant.firstproject;

import java.util.Scanner;

public class FlightBooking {
	
	public static void main(String[] args) {
		String source;
		String destination;
		byte noOfPassengers;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Please enter the flight Booking Details: ");
		
		System.out.println("Enter the source, destination and number of passengers");
		
		source = sc.next();
		destination = sc.next();
		noOfPassengers = sc.nextByte();
		
		String []passengerNames = new String[noOfPassengers];
		
		byte []passangerAge = new byte[noOfPassengers];
		
		System.out.println("Enter the " + noOfPassengers + " passanger Names and Age");
		
		for (byte i = 0; i<passengerNames.length; i++) {
			passengerNames[i] = sc.next();
			passangerAge[i] = sc.nextByte();
		}
		sc.close();
		
		System.out.println("Following passengers are travelling from " + source + "to " + destination);
		
		for ( byte i = 0; i<noOfPassengers; i++) {
			System.out.println("passenger name: "+ passengerNames[i] + " , Age: " + passangerAge[i]);
		}
		
			}
}
