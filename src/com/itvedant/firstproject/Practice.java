package com.itvedant.firstproject;

class student{
	int roll;
	
	String name;
	
	static String college = "ITV";
	
	static void change() {
		college = "It Vedant";
		
	}
	
	student(int r, String n){
		roll = r;
		name = n;
	}
	void display() {
		System.out.println(roll + " "+ name+" " + college);
	}
}


public class Practice {
	public static void main(String[] args) {
		
		student.change();
		
		student s1 = new student(10, "Kundan");
		student s2 = new student(11,"Tabiz");
		student s3 = new student(12,"shiva");
		
		s1.display();
		s2.display();
		s3.display();
		
//				
	}

}
