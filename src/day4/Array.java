package day4;

public class Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// int a [] = new int [];  syntax
		
		int a[] = new int[10]; // create an array size of 10
		
		System.out.println(" ELements of the Array with default values");
		for(int i=0; i<10; i++)
		{
		
			System.out.println("a[" + i + "]= " + a[i]);
		}
		
		// storing values in to different elements of array
		
		System.out.println();
		
		for (int j=0; j<5; j++)
		{
			a[j]= j;
			//System.out.println(" array vals are:"+a[j]);
		}
		
		//outputting elements of an array
		
		System.out.println(" ELements of the Array with values");
		for(int i=0; i<10; i++)
		{
		
			System.out.println("a[" + i + "]= " + a[i]);
		}
		

	}
		
}
