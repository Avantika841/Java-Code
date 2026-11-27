//Question 9: Write a java program to copy one array to another array.

import java.util.Scanner;

public class q9
{
	public static void main (String args [])
	{
		Scanner sc = new Scanner (System.in);
		
		System.out.println("Enter Size of Array :");
		int n = sc.nextInt();
		
		 int arr1 [] = new int [n];
		 int arr2[] = new int[arr1.length];
		
		System.out.println("Enter Array Element :"); //we enter array element for first array.
		for(int i=0 ; i <arr1.length ; i++ )
		{
			arr1[i]= sc.nextInt();
		}
		
		System.out.println("Copied Array :");
		for(int i = 0 ; i <arr2.length; i++ )  //copy each element from first array into second.
		{
			arr2[i] = arr1[i];
			System.out.println(arr2[i]);
		}
	}
}
	
	    