package day3;

import java.util.Scanner;

public class ArithmeticObserve {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner scanner = new Scanner(System.in);

	        System.out.print("Enter an integer: ");
	        int intValue = scanner.nextInt();

	        System.out.print("Enter a double: ");
	        double doubleValue = scanner.nextDouble();

	        System.out.print("Enter a float: ");
	        float floatValue = scanner.nextFloat();

	        System.out.print("Enter a boolean (true/false): ");
	        boolean booleanValue = scanner.nextBoolean();

	        System.out.println("\n   Values Entered ");
	        System.out.println("Integer value: " + intValue);
	        System.out.println("Double value: " + doubleValue);
	        System.out.println("Float value: " + floatValue);
	        System.out.println("Boolean value: " + booleanValue);

	        double sum = intValue + doubleValue + floatValue;
	        System.out.println("\nSum of int + double + float: " + sum);

	        scanner.close();
	}

}
