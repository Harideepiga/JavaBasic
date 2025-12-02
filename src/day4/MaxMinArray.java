package day4;

import java.util.Scanner;

public class MaxMinArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner input = new Scanner(System.in);
		
	        System.out.print("Enter number of elements: ");
	        int n = input.nextInt();

	        int[] numbers = new int[n];

	        System.out.println("Enter " + n + " numbers:");
	        for (int i = 0; i < n; i++) {
	            numbers[i] = input.nextInt();
	        }
	        // Assume first number is max and min
	        int max = numbers[0];
	        int min = numbers[0];
	        
	        for (int i = 1; i < n; i++) {
	            if (numbers[i] > max) {
	                max = numbers[i];
	            }
	            if (numbers[i] < min) {
	                min = numbers[i];
	            }
	        }
	        System.out.println("Maximum value = " + max);
	        System.out.println("Minimum value = " + min);

	        input.close();
	}

}
