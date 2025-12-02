package day3;

import java.util.Scanner;

public class PersonDetails {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  Scanner scanner = new Scanner(System.in);

	        System.out.print("Enter your name: ");
	        String name = scanner.nextLine();

	        System.out.print("Enter your age: ");
	        int age = scanner.nextInt();
	        scanner.nextLine(); // consume the leftover newline

	        System.out.print("Enter your gender (Male/Female/Other): ");
	        String gender = scanner.nextLine();

	        System.out.print("Enter your address: ");
	        String address = scanner.nextLine();

	        // Print each on a new line
	        System.out.println("\n--- Person Details ---");
	        System.out.println("Name : " + name);
	        System.out.println("Age : " + age);
	        System.out.println("Gender: " + gender);
	        System.out.println("Address: " + address);

	        scanner.close();
	    }
	}


