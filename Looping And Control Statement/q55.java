/*Question 55: Write a java program to display following series :

Input:

n = 8 (for first 8 pairs)

Output:

5 3 10 6 15 9 20 12 25 15 30 18 35 21 40*/

import java.util.Scanner;

public class q55
{
	public static void main(String args [])
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Any Number :");
		
		int num = sc.nextInt();
		int p = 5;
		int q = 3;
	    for(int i = 1 ; i <= num ; i++)
		{
			if(i >= num)
			{
				System.out.print(p*i +"  ");
			}
			else
			{
		  	System.out.print(p*i +"  " +q*i  +"  ");
			}
		}
	}
}