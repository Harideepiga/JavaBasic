package day4;

public class ArraySum {
	
public static void main(String[] args) {
	
	int n[] = { 10,20,40,15,5 };
	
	int sum = 0;
	
	
	for (int i = 0; i < n.length; i++)
	{
		//sum += numbers[i]; Alternate way 
		sum = sum+n[i]; //here we are finding the value of an array at a given index and then adding.
	} 
	
	System.out.println(" The sum of the array elements is :" + sum);
	
	
}
}
