package day4;

public class RemoveElementFromArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  int[] numbers = {34, 59, 76, 63, 50};
	        int toRemove = 63;

	        System.out.println("Original array:");
	        for (int num : numbers) {
	            System.out.print(num + " ");
	        }

	        System.out.println("\n\nArray after removing " + toRemove + ":");
	        for (int num : numbers) {
	            if (num != toRemove) {
	                System.out.print(num + " ");
	            }
	        }
	}

}
