//Question 10: Write a program in java to delete an element from an array.

import java.util.Scanner;

public class qc1
{
	public static void main(String args [])
	{
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter Array Size :");
		int s = sc.nextInt();
		
		int arr [] = new int [s];
		
		System.out.println("Enter Array Element");
		for(int i = 0 ; i <arr.length ; i++ )
		{
			arr[i] = sc.nextInt();
		}
		 System.out.println(" Enter the element you want to delete");
		 int idx = sc.nextInt();
		 int count=0;
		 for (int i =0 ; i < arr.length-1 ; i++)
		 {
		    if (arr[i]==idx)
		    {
				count++;	
			  for ( int j = i ; j < arr.length-1 ; j++)
			  {
				 arr[j] = arr[j+1];
			  }
			  
			  //i--;
			}
			 
		 }
		 
		  System.out.println("New Array :");
			 for (int i =0 ; i < arr.length-count ; i++ ) 
			 {
				 System.out.println(arr[i]);
			 }
	}
}
			 
			 
			 