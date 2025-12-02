package day1;

public class SwapIntegers {

	public static void main(String[] args) {
		
		int a,b;
		
		a=5;
		b=10;
		
		System.out.println("Before Swapping");
		System.out.println("a = "  +a);
		System.out.println("b = " +b);
		
		a=a+b;
		b=a-b;
		a=a-b;
		
		System.out.println("\n");
		System.out.println("After Swapping");
		
		System.out.println("a = "  +a);
		System.out.println("b = "  +b);
	}

}
