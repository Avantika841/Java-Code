//Question 18: Write a Java program to check whether a given array is empty or not.


import java.util.Scanner;

public class q18
{
	public static void main(String args [])
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter array size : ");
		int s = sc.nextInt();
		
		int arr[]= new int[s];
		
			if (arr.length == 0 )
			{
				System.out. println("Array is empty.");
			}
			else
			{
				System.out.println("Array is not empty.");
			}
			
	}
}