/*Question 57: Write a Java program to display the following series:
1 1 2 3 5 8 13 21 34
(Fibonacci series using loop — first 9 terms)

Input:

n = 9

Output:

1 1 2 3 5 8 13 21 34

Description:
Each number is the sum of previous two numbers.
Formula:
next = first + second*/

import java.util.Scanner;

public class q57
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter any number :");
		int num = sc.nextInt();
		
		int fno = 1;
		int sno = 1;
		
		for(int i = 1; i <= num ; i++)
		{
			System.out.print(fno + "  "); 1 
			
			int next = fno + sno; // n = 1+1;
			
			fno = sno ;
			sno = next; 
		}
		
		sc.close();
	}
}