//Question 10: Write a program in java to delete an element at desired position from an array.

import java.util.Scanner;

public class q10
{
	public static void main(String args [])
	{
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter Array Size :");
		int s = sc.nextInt();
		
		int arr [] = new int [s]; //declaring array.
		
		System.out.println("Enter Array Element");
		for(int i = 0 ; i <arr.length ; i++ )
		{
			arr[i] = sc.nextInt();
		}
		
		
		 System.out.println(" Enter the index position  of the  element where you want to delete");
		 int idx = sc.nextInt();
		 
		 for (int i =0 ; i < arr.length ; i++)
		 {
		    if (i==idx)  		       
		    {	          	
			  for ( int j = i ; j < arr.length-1 ; j++)
			  {
				 arr[j] = arr[j+1];
			  }
			}
		 }
		 
		  System.out.println("New Array :");
			for (int i =0 ; i < arr.length-1 ; i++ ) 
			 {
				 System.out.println(arr[i]);
			 }
	}
}
			 
			 
			 