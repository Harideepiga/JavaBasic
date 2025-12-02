package day3;

import java.util.Scanner;

public class SumandAverage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		
		//accepting 3 numbers 
		
		System.out.println("Enter the first number: ");
		int num1 = scanner.nextInt();
		
		System.out.println("Enter the second number: ");
		int num2 = scanner.nextInt();
		
		System.out.println("Enter the three number: ");
		int num3 = scanner.nextInt();		
		 int sum = num1 + num2 + num3; 
		 double average = sum / 3.0;	 
		    System.out.println("\n--- Results ---");
	        System.out.println("Sum = " + sum);
	        System.out.println("Average = " + average);
	        
	        scanner.close();
		
	}

}
