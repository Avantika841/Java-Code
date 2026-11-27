/*Question 56: Write a Java program to display the following series
(Start at 7, differences increasing by 1 each time: +3, +5, +7...)

Input:

n = 8

Output:

7 10 15 22 31 42 55 70

Description:
Start from 7.
The differences are odd numbers increasing:
+3, +5, +7, +9, +11…*/

import java.util.Scanner;

public class q56
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter any number :");
		int num = sc.nextInt();
		int p =7;
		int j = 3;
		for(int i =1 ; i<= num; i++)
		{  
				System.out.print(p +"  "); //7 10 15 
				p = p + j;
				j = j+2; //j is first 3 then 5 7 9 11 13 14
				
			
		}
	}
}