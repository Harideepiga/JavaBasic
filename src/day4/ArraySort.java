package day4;

import java.util.Arrays;

public class ArraySort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
        int[] numbers = {1,19, 13, 22, 10};
        
        String[] names = {"ven", "Dee", "Parkor", "Thiya", "Kiran"};

        Arrays.sort(numbers);

        Arrays.sort(names);

        System.out.println("Sorted Numbers:");
        for (int num : numbers) {
            System.out.print(num + " ");
        }

        System.out.println("\n\nSorted Names:");
        for (String name : names) {
            System.out.print(name + " ");
        }
	}

}
