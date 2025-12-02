package day2;

public class PrintPattern2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int count =5;
		for(int i=count; i>=1; i--)
		{
			for(int j=1; j<=i;  j++)
			{
				System.out.print(j);
			}
			System.out.println();
		}
		
	}

}
