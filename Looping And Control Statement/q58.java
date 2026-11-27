/*Question 58: Write a Java program to display the following series:
2 6 12 20 30 42 56 72 90 110
(n(n+1) pattern multiplied by 2)*

Input:
n = 10

Output:
2 6 12 20 30 42 56 72 90 110

Description:
The pattern follows:  adding  4 6 8 10 12 14 16 18............
n * (n + 1)

Example:
1*2=2
2*3=6
3*4=12  */

import java.util.Scanner;

public class q58
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter any number :");
		int num = sc.nextInt();
		int p = 1;
		for(int i = 1 ; i <= num ; i++)
		{
			System.out.print(p*(p+1) +"  "); // 2 6 
			p ++;
		}
		
	}
}