/*																																										Question 50: Task: Identify the first digit in a number that does not repeat anywhere else, using only loops.
Example: n = 1213451 ? first non-repeating digit = 2.

Input:
n = 1213451

Output:
2

Explanation:
Digit 2 appears only once and is the first non-repeating digit*/

import java.util.Scanner;

public class q50
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Any Number");
		
		int num = sc.nextInt();
		int ori = num;
		int div =1;
		int temp = num;
		
		while(temp > 9) //1212145
		{
			temp = temp /10;    
			div = div * 10; // 1000000
			
			
		}
		while(div > 0)
		{
			int digit = num / div;// 1 2
			
			int count = 0 ;
			
			 temp = ori; // 1212145
			 
			while (temp > 0)
			{
				int lastDigit = temp % 10; 5
				
				if( lastDigit == digit)
				{
					count++;
				}
                temp = temp /10;	//121214			
			}
			if(count ==1)
			{
				System.out.println("Present" +digit);
				break;
			}
			
			num = num % div;
			div = div /10;
		}
		
	}
}