/*Question 41: Write a Java program to find the largest and smallest digit of a given number.
Explanation:
Use a while loop to extract digits, compare each digit to track max and min.

Input:

Number = 583902

Output:

Largest Digit = 9
Smallest Digit = 0

Explanation:

The program extracts each digit using a while loop.
Each digit is compared to track maximum and minimum values.*/

import java.util.Scanner;

public class q41
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter a number for find max and min digit:");
		int num = sc.nextInt();
		
		int max = 0;
		int min = 9;
		
		while(num >0)
		{
			int rem = num % 10;
			
			if(rem > max)
			{
				max = rem;
			}
			if(rem < min)
			{
				min = rem;
			}
			
			num = num /10;
		}
		System.out.println("Maximum Number is : " +max);
		System.out.println("Minimum Number is : " +min);
		
		
	}
}

