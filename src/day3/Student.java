package day3;

public class Student {
	String name;
	int roll_no;
	
	Student(int roll_no, String name) {
		this.roll_no = roll_no;
		this.name= name;
	}
	
	public static void main(String[] args) {
				
		// create an object of student class
		Student s1 = new Student(1, "John");
		Student s2 = new Student(11, "Sam");
		
		// assign values
		/*
		 s1.name = "John";  
		 s1.roll_no = 2;
		 */
		
		System.out.println("Student Name: " + s1.name + " Roll_no: " + s1.roll_no);
		System.out.println("Student Name: " + s2.name + " Roll_no: " + s2.roll_no);
		
		
		//System.out.println("Roll Number:" + s1.roll_no);
		
	}

}
