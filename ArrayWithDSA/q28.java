/*Question 28: Write a java program to find the union array of two unsorted arrays.

Array1 = [1, 2, 3]
Array2 = [2, 3, 4, 5]

Output:
Union Array = [1, 2, 3, 4, 5]

Explanation:
Combine both arrays and remove duplicate elements so that each value appears only once.*/

import java.util.Scanner;

public class q28
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		
		int a[] = new int[3];
		int b[] = new int[5];
		
		int c [] = new int [a.length + b.length];
		
		System.out.println("Enter First Array Element :");
		for(int i = 0; i < a.length;i++)
		{
			 a[i] = sc.nextInt(); 
		}
		
		System.out.println("Enter Second  Array Element :");
		for(int i = 0; i < b.length;i++)
		{
			 b[i] = sc.nextInt(); 
		}
		
		int idx = 0;
		
		for(int i= 0; i< c.length; i++)
		{
			if(i < a.length)
			{
				c[i] = a[i];
			}
			else
			{
				c[i] = b[idx];
				idx++;
			}
		}
		for(int i = 0 ; i <c.length ; i++)
		{
			for(int j = i+1 ; j < c.length; j++)
			{
				if(c[i] == c[j])
				{
					c[j] = -1;
				}
			}
		}
		System.out.println("Union of Two Array :");
		for(int i = 0 ; i < c.length ; i++)
		{
			if(c[i] != -1)
			{
				System.out.println(c[i] +"  ");
			}
		}
	}
}

