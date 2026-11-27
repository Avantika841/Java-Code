/* Question 26: Write a java program to count all pairs of elements in an array whose sum is equal 
to a given number.

Array = [1, 5, 7, -1, 5]
Sum = 6

Output:
Number of Pairs = 3   */

import java.util.Scanner;

public class q26
{
	public static void main(String args [])
	{
		Scanner sc = new Scanner (System.in);
		
		System.out.println("Enter Array size");
		 int s = sc.nextInt();
		 
		int a[] = new int[s];
		
		for(int i = 0 ; i< a.length; i++)
		{
			a[i] = sc.nextInt();
		}
		System.out.println("Enter Sum value :");
		 int sum = sc.nextInt();
		
		   int count = 0;
		for(int i = 0 ; i < a.length ; i++)
		{
			
			for(int j = i ; j < a.length-1 ; j++)
			{
				if( a[i] + a[j+1] == sum )
				{
					count++;
				}
			}
		}
		System.out.println("Number of pairs : "+count);	
	}
}