package day4;

public class IndexArrayElement {

	public static void main(String[] args) {
		
		 int[] numbers = {30, 10, 40, 50, 20};
	        int valueToFind = 20;

	        int index = -1;  // default if not found

	        for (int i = 0; i < numbers.length; i++) {
	            if (numbers[i] == valueToFind) {
	                index = i;
	                break;
	            }
	        }

	        if (index == -1) {
	            System.out.println(valueToFind + " is NOT found in the array.");
	        } else {
	            System.out.println(valueToFind + " is found at index " + index + ".");
	        }
	}

}
