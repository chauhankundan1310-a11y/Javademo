package com.itvedant.firstproject;

import java.util.Scanner;

public class SeatBooking {

	public static void main(String[] args) {
		
		String [][] seat = new String[6][2];
		
		System.out.println("Flight Seat Strcture (6 rows, 2 columns):");
		
		for(int i = 0; i < seat.length; i++) {
			
			for ( int j = 0; j < seat[i].length; j++) {
				
				System.out.print("[Empty]");
			}
			System.out.println();
			
		}
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Number of Passengers: ");
		
		int n = sc.nextInt();
		
		sc.nextLine();
		
		for (int k= 1; k <= n; k++) {
			System.out.println("Passenger" + k);
			
			System.out.print("Enter Name: ");
			String name = sc.next();
			
			System.out.print("Enter row (1-6): ");
			int row = sc.nextInt();
			
			System.out.print("Enter column (1-2): ");
			int col = sc.nextInt();
			sc.nextLine();
			
			row = row-1;
			col = col-1;
			
			if(seat[row][col] == null) {
				
				seat[row][col] = name;
				System.out.println("seat Booked");
			}else {
				System.out.println("Seat already booked");
				k--;
			}
			
		}
		
		System.out.println("Final Seat map: ");
		
		System.out.println("    c1         c2");
		
		for(int i = 0; i <seat.length; i++) {
			System.out.print("R" + (i+1) + "");
			for(int j = 0; j < seat[i].length; j++) {
				
				if(seat[i][j] == null) {
					System.out.print("[Empty]");
				}else {
					System.out.print("[" + seat[i][j] + "]");
					
				}
			}
			System.out.println();
		}
		
		

	}

}
