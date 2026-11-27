//Question 13: Write a java program to display only non-zero values from an array.

import java.util.Scanner;

public class q13
{
	public static void main(String args [])
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter array size : ");
		int s = sc.nextInt();
		
		int arr[]= new int[s];
		
		
		System.out.println("Enter array Element : ");
		for(int i=0 ; i< (arr.length); i++)
		{
			arr[i]= sc.nextInt();
		}
		
		
		System.out.println("Array After Finding Non-zero value :");
		/* int count = 0;
		for(int i = 0 ; i < arr.length ; i++)
		{
			if(arr[i] == 0)
			{
				count++;
			}
		}
		
			// Shift non-zero values
		    int j = 0;
		for(int i = 0; i < arr.length; i++)
		{
			if(arr[i] != 0) 
			{
				arr[j] = arr[i];
				j++;
			}
		}
		
		for(j = 0 ; j < arr.length-count ; j++)
		{
			{
				
				System.out.println(arr[j]);
			}
		}*/
		
		for(int i = 0 ; i < arr.length ; i++)
		{
			if(arr[i] == 0)
			{
				continue;
			}
			System.out.print(arr[i] +"  ");
		}	
	    
	}
}