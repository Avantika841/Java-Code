/*Question 59: Write a Java program to display the following series:

(Perfect squares in reverse order)

n = 10

Output:
100 81 64 49 36 25 16 9 4 1

This is reverse square series:
10^2, 9^2, 8^2 … 1*/

import java.util.Scanner;

public class q59
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter any number :");
		int num = sc.nextInt();
		
		for(int i = num ; i >0 ; i--)
		{
			System.out.print(i * i +"  ");
		}
	}
}