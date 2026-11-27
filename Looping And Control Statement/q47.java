/*Question 47: Write a Java program to check whether a given number is a Krishnamurthy Number and list all Krishnamurthy
 numbers up to n.
A Krishnamurthy number is a number whose sum of the factorials of its digits equals the number itself.
Example: 145 ? 1! + 4! + 5! = 145.
Explanation:
Use loops :
? Outer loop for numbers from 1 to n.
? Inner loop to extract digits and compute each digit’s factorial with another nested loop.
? Sum and compare with the original number.

Input:

Number = 145

Output:

Krishnamurthy Number

Explanation:

1! + 4! + 5! = 145
Since sum equals number, it is Krishnamurthy.*/

import java.util.Scanner;

public class q47
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Any Number : ");
		
		int num = sc.nextInt();
		
		int count = 0;
		
		for(int i=1;count<num;i++)
		{
		    int temp=i;
			int sum=0;
			
			while(temp != 0)
	        {
				
				int fact = 1;
		
				int rem = temp % 10 ;
				
				for( int j = 1 ; j <= rem ;j++)
				{
					fact = fact *j; 
					
				}
				sum  = sum + fact;
				temp = temp /10;
			}
			
		
		if(i==sum)
		{
			System.out.println(i);
			count++;
			
		}
		}
		
	}
}

