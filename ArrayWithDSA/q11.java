//Question 11: Write a java program to give an array, find the second largest element.

import java.util.Scanner;

public class q11
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter size of array :");
		int s = sc.nextInt();
		
		
		int arr[] = new int[s];
		
		System.out.println("Enter an array Element ");
		for(int i= 0; i < arr.length ; i++)
		{
		  arr[i] = sc.nextInt();
		}
		
		int largest = arr[0];
		int secondLargest = arr[0];
		
		for(int i =0 ; i < arr.length ; i++)
		{
			if ( arr[i] > largest)
			{
				secondLargest = largest;
				largest = arr[i];
			}
			else 
				if (arr[i] > secondLargest && secondLargest < largest)
			{
				secondLargest = arr[i];
			}
		}
		System.out.println("Second Largest :" + secondLargest);
	}
}
		