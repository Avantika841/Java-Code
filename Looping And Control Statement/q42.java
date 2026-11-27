/*Question 42: Write a Java program to check whether a given number is a Kaprekar number or not, and to display 
all Kaprekar numbers up to n.

A Kaprekar number is a non-negative integer, the representation of whose square can be split into two parts that add up 
to the original number itself.

For example:
? 9^2 = 81 ? split as 8 and 1 ? 8 + 1 = 9
? 45^2 = 2025 ? split as 20 and 25 ? 20 + 25 = 45

Input:
Number = 45

Output:
Kaprekar Number

Explanation:

45^2 = 2025
Split as 20 and 25
20 + 25 = 45
So it is a Kaprekar number.

Input:
n = 50

Output:
1 9 45

Explanation:
These numbers satisfy the Kaprekar condition up to 50.*/

import java.util.Scanner;
public class q42
{
	public static void main(String args [])
	{
		Scanner sc = new Scanner(System.in);
	
	
	      System.out.println("Enter Any  upto which you want kaprekar Number:");
		 int range = sc.nextInt();
		 for(int i = 1; i <= range ; i++)
		 {
			 int n = i;
		  if(n < 0)
		  {
			System.out.println("Invalid Number");
		  }
		else
		{
			int temp = n;
			int sqr = n * n;
			int digit = 0;
			
			while(temp != 0)//it gives me no of digit in my number. if i enter 45 it gives me 2 digits.
			{
				digit++;
				temp = temp /10;
			}
			
			int div = 1;
			for( int j = 1; j <= digit ; j++) 
			{
				div = div * 10;
			}
			
			int right = sqr % div;
			int left = sqr / div;
		
		if(left + right == n)
		{
			System.out.println(i +"  ");
		}
		}
	    }
	}
}