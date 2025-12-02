package day1;

public class EvenNumbers {

	public static void main(String[] args) {
		
		int count = 10;
		System.out.println("Even Numbers from 1 to 10");
		
			for(int i=1; i<=count; i++)
			{
				System.out.println("The value of i:" + i + "  Mod is : " + i%2);
				
				//System.out.println(i%2);
				// Check if the number is even (remainder when divided by 2 is 0)
				if (i %2 == 0)
				{
					System.out.println(i);
				}
			}
	}

}
