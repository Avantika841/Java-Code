/*Question 28: Write a java program to Check Number Is Spy Number or Not.
Example : A number is said to be a Spy number if the sum of all the digits is equal to the product of all digits.

• 123:
	• Sum: 1 + 2 + 3 = 6
	• Product: 1 × 2 × 3 = 6

*/
import java.util.Scanner;
public class q28
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Number :");
		int num = sc.nextInt();
		
		int temp = num;
		int sum = 0;
		int p = 1;
		
		while(temp > 0)
		{
			int rem = temp % 10;
			sum =sum + rem;
			p = p * rem ;
			
			temp = temp /10; 
		}
		
		if(sum == p)
		{
			System.out.println("Spy Number.");
		}
		else
		{
			System.out.println("Not Spy Number.");
		}
		
		
	}
}