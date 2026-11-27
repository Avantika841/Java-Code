/*Question 49: Task: For a number n, calculate:
? Sum of digits at even places (from right)
? Sum of digits at odd places (from right)
? Finally print the difference of these sums.
Example: n = 572631 ? even places sum = 7+6+1 = 14, odd places sum = 5+2+3 = 10 ? difference = 4.
Hint: Use a loop with position tracking.

Input:

n = 572631

Output:

Difference = 4

Explanation:

Even places sum = 7 + 6 + 1 = 14
Odd places sum = 5 + 2 + 3 = 10
Difference = 4.*/

import java.util.Scanner;

public class q49
{
	public static void main(String args [])
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter number : ");
		int num = sc.nextInt();
		
		int temp = num;
		int evenSum = 0;
		int oddSum = 0;
		int count = 0;
		
		while(temp != 0)
		{
			
			int rem = temp % 10 ;
			count ++;
			 
			 if( count % 2 == 0)
			 {
				 evenSum = evenSum + rem;
			 }
			 else
			 {
				 oddSum = oddSum + rem;
			 }
			 
			 temp = temp / 10;
			
		}
		
		System.out.println("Even Sum :" +evenSum);
		System.out.println("Odd Sum  :" + oddSum);
		System.out.println("Difference is :" + (evenSum - oddSum));
		
	}
}

