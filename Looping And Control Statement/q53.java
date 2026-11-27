/*Question 53: Write a java program to display following series :
Input:
n = 10

Output:

1 4 9 16 25 36 49 64 81 100

Description:

This is a perfect square series.
Each term is square of natural numbers:
1^2, 2^2, 3^2, 4^2 … n^2*/

public class q53
{
	public static void main(String args[])
	{
		for(int i = 1 ;i <= 10; i++)
		{
			System.out.print(i*i+"  ");
		}
	}
}