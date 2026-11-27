/*Question 40: Write a Java program to print all automorphic numbers between 1 and n. 
An automorphic number’s square ends with the number itself (e.g., 5^2 = 25).

Explanation:
Use loop to check square and a while loop to match last digits.

Input:
n = 100

Output:

1 5 6 25 76

Explanation:

Example:
5^2 = 25 ? ends with 5
25^2 = 625 ? ends with 25
Such numbers are called Automorphic Numbers.*/

import java.util.Scanner;

public class q40
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number from upto that number we want automorphic numbers.");
		int num = sc.nextInt();
		
		for(int i = 0; i <= num ; i++)
		{
			 int sqr = i * i ;
			 int temp = i;
			 int count = 0;
			 
			 while(temp > 0)
			 {
				 if(temp % 10 == sqr % 10)
				 {
					 count++;
				 }
				 else
				 {
					 break;
				 }
				 
				 temp = temp /10;
				 sqr = sqr / 10;
			 }
			 
			 if(temp == 0)
			 {
				 System.out.println(i + "  ");
			 }
		}
		
		 
		 
	}
}

